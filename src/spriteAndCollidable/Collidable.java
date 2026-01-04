//Lihi Lerner 207808155
package spriteAndCollidable;

import Geometry.Point;
import Geometry.Rectangle;

/**
 * an interface that defines two methods that every collidable object have to
 * implement.
 */
public interface Collidable {
    /**
     * @Method return the "collision shape" of the object that the ball collide
     * with.
     * @return the "collision shape" of the object that the ball collide with.
     */
    Rectangle getCollisionRectangle();

    /**
     * @param collisionPoint  the collision point of the ball and the
     *                        collidable object.
     * @param currentVelocity the current velocity of the ball.
     * @param hitter the ball that hits the block.
     * @Method notify the object that we collided with it at collisionPoint
     * with a given velocity. The return is the new velocity expected after the
     * hit (based on the force the object inflicted on us).
     * @return the new velocity.
     */
    Velocity hit(Ball hitter, Point collisionPoint, Velocity currentVelocity);
}

