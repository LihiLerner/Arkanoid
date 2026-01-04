//Lihi Lerner 207808155
package spriteAndCollidable;

import Geometry.Point;
import Geometry.Rectangle;

import java.util.ArrayList;

/**
 * create e game environment- a list with all the objects can collide with.
 */
public class GameEnvironment {
    //magic numbers
    private static final int ZERO = 0;
    private static final int ONE = 1;
    //a list with all the collidable object that the ball can to colliide with
    private ArrayList<Collidable> objects;

    /**
     * @Method return the collidable list with all the objects that the ball
     * can collide with.
     */
    public GameEnvironment() {
        this.objects = new ArrayList<Collidable>();
    }

    /**
     * @param c the collidable that we want to add.
     * @Method add the given collidable to the environment.
     */
    public void addCollidable(Collidable c) {
        objects.add(c);
    }

    /**
     * @param trajectory the trajectory of the ball.
     * @Method Assume an object moving from line.start() to line.end().
     * If this object will not collide with any of the collidables
     * in this collection, return null. Else, return the information
     * about the closest collision that is going to occur.
     * @return collision info of the current collision.
     */
    public CollisionInfo getClosestCollision(Line trajectory) {
        ArrayList<CollisionInfo> collidableObjects =
                new ArrayList<CollisionInfo>();
        Point[] closestIntersectionsPoint = new Point[objects.size()];
        ArrayList<Collidable> objectsCopy = new ArrayList<Collidable>(this.objects);
        //save in an array for each rectangle the closest point
        for (int i = ZERO; i < objectsCopy.size(); i++) {
            Rectangle rect = objectsCopy.get(i).getCollisionRectangle();
            closestIntersectionsPoint[i] = trajectory
                    .closestIntersectionToStartOfLine(rect);
        }
        //define new list of collision info type with all the blocks that the
        //ball collide with it.
        for (int i = ZERO; i < objectsCopy.size(); i++) {
            if (closestIntersectionsPoint[i] != null) {
                CollisionInfo collisionInfo = new CollisionInfo();
                collisionInfo.setIntersectionPoint(
                        closestIntersectionsPoint[i]);
                collisionInfo.setCollisionObject(objectsCopy.get(i));
                collidableObjects.add(collisionInfo);
            }
        }
        if (!collidableObjects.isEmpty()) {
            //check the minimum distance from the start point of the line
            Point clolestPoint = collidableObjects.get(ZERO).
                    getIntersectionPoint();
            double minD = trajectory.start().distance(clolestPoint);
            int index = ZERO;
            for (int i = ZERO; i < collidableObjects.size() - ONE; i++) {
                if (minD >= trajectory.start().distance(collidableObjects.
                        get(i + ONE).getIntersectionPoint())) {
                    minD = trajectory.start().distance(collidableObjects.
                            get(i + ONE).getIntersectionPoint());
                    index = i;
                }
            }
            return collidableObjects.get(index);
        }
        return null;
    }

    /**
     * @param c the collidable that we want to remoove.
     * @Method remove the given collidable to the environment.
     */
    public void removeCollidable(Collidable c) {
        objects.remove(c);
    }

}

