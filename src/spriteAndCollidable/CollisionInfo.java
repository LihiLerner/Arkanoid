//Lihi Lerner 207808155
package spriteAndCollidable;

import Geometry.Point;

/**
 * create an object with information about the intersection of the ball with
 * some collidable object.
 */
public class CollisionInfo {
    // the point at which the collision occurs.
    private Point intersectionPoint;
    //the specific collidable object that the ball collide with
    private Collidable collisionObject;

    /**
     * @Method return the point at which the collision occurs.
     * @return the point at which the collision occurs.
     */
    public Point collisionPoint() {
        return this.intersectionPoint;
    }

    /**
     * @Method return the specific collidable object that the ball collide
     * with.
     * @return the specific collidable object that the ball collide with.
     */
    public Collidable collisionObject() {
        return this.collisionObject;
    }

    /**
     * @Method return the collision object of the collision info.
     * @return the collision object of the collision info.
     */
    public Collidable getCollisionObject() {
        return collisionObject;
    }

    /**
     * @Method return the intersection point of the collision info.
     * @return the intersection point of the collision info.
     */
    public Point getIntersectionPoint() {
        return intersectionPoint;
    }

    /**
     * @param collisionObject the new collision object that we want to set.
     * @Method define the collision object of the collision object of the
     * collision info.
     */
    public void setCollisionObject(Collidable collisionObject) {
        this.collisionObject = collisionObject;
    }

    /**
     * @param intersectionPoint the new intersection point that we want to set.
     * @Method define the intersection point of the collision object of the
     * collision info.
     */
    public void setIntersectionPoint(Point intersectionPoint) {
        this.intersectionPoint = intersectionPoint;
    }
}
