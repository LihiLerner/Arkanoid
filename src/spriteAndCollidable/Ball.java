//Lihi Lerner 207808155
package spriteAndCollidable;

import Game.GameLevel;
import Geometry.Point;
import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;

/**
 * create a drawn ball that can move across the screen.
 */

public class Ball implements Sprite, HitNotifier {
    //magic numbers
    private static final int ZERO = 0;
    private static final int THREE = 3;
    private static final int THIRTY = 30;
    private static final int HUNDRED = 100;
    //size of the ball-radius
    private double r;
    //the color of the ball
    private Color color;
    //the start point of the ball
    private Point point;
    //the velocity of the ball
    private Velocity v;
    //the game environment of the ball
    private GameEnvironment gameEnvironment;
    //a list of the hitListeners of the ball
    private java.util.List<HitListener> hitListeners;

    /**
     * @param p     represent the center of the ball
     * @param r     the size of the ball (radius).
     * @param color the color of the ball.
     * @param velocity the velocity of the ball.
     * @Method constructor-give the function all the parameters, and it
     * creates a ball with these parameters.
     */
    public Ball(Point p, int r, Color color, Velocity velocity) {
        this.point = p;
        this.color = color;
        if (r <= ZERO || r > HUNDRED) {
            r = THREE;
        }
        this.r = r;
        this.v = velocity;
    }

    /**
     * @param x     represent the x value of the center of the ball
     * @param y     represent the y value of the center of the ball
     * @param r     the size of the ball (radius).
     * @param color the color of the ball.
     * @Method constructor-give the function all the parameters, and it
     * creates a ball with these parameters.
     */
    public Ball(int x, int y, int r, Color color) {
        this.point = new Point(x, y);
        this.color = color;
        if (r <= ZERO || r > HUNDRED) {
            r = THREE;
        }
        this.r = r;
    }

    /**
     * @return the x value of the location point
     * @Method return the x value of the location point
     */
    public int getX() {
        return (int) this.point.getX();
    }

    /**
     * @Method return the y value of the location point
     * @return the y value of the location point
     */
    public int getY() {
        return (int) this.point.getY();
    }

    /**
     * @Method return the size of the ball
     * @return the size of the ball
     */
    public int getSize() {
        return (int) this.r;
    }

    /**
     * @Method return the color of the ball
     * @return the color of the ball
     */
    public Color getColor() {
        return this.color;
    }

    /**
     * @param surface a draw surface
     * @Method draw the ball on the given drawSurface
     */
    public void drawOn(DrawSurface surface) {
        int height = surface.getHeight();
        int width = surface.getWidth();
        surface.setColor(this.color);
        if ((this.point.getX() > width || this.point.getX() <= ZERO)
                || (this.point.getY() >= height
                || this.point.getY() <= ZERO)) {
            this.point = new Point(THIRTY, THIRTY);
        }
        surface.setColor(Color.BLACK);
        surface.drawCircle((int) this.point.getX(),
                (int) this.point.getY(), (int) r);
        surface.setColor(this.color);
        surface.fillCircle((int) this.point.getX(),
                (int) this.point.getY(), (int) r);
    }


    /**
     * @param v the velocity of the ball
     * @Method define the velocity of the ball to a given velocity
     */
    public void setVelocity(Velocity v) {
        this.v = v;
    }

    /**
     * @param dx the horizontal value of the velocity of the ball
     * @param dy the vertical value of the velocity of the ball
     * @Method define new velocity with dx, dy values that given and
     * define the new velocity to the velocity of the ball
     */
    public void setVelocity(double dx, double dy) {
        this.v = new Velocity(dx, dy);
    }

    /**
     * @return the velocity of the ball
     * @Method return the velocity of the ball
     */
    public Velocity getVelocity() {
        return this.v;
    }

    /**
     * @param gameEnvironment the game environment of the ball
     * @Method define new game environment to the game environment of the ball
     */
    public void setGameEnvironment(GameEnvironment gameEnvironment) {
        this.gameEnvironment = gameEnvironment;
    }

    /**
     * @Method first, define the trajectory of the ball. second, check if the
     * ball suppose to collide with any object. if not, move the ball to the
     * end of the trajectory. if the function recognize collide its define new
     * velocity with the hit method and move the ball almost to the
     * intersection point.
     */
    public void moveOneStep() {
        //if velocity is not setting
        if (this.v == null) {
            this.v = new Velocity(-THREE, -THREE);
        }
        //compute the ball trajectory
        Point endTrajectory = new Point(this.point.getX() + this.v.getDx(),
                this.point.getY() + this.v.getDy());
        Line trajectory = new Line(this.point,
                endTrajectory);
        //check if the ball suppose to collide
        CollisionInfo collisionInfo = this.gameEnvironment.getClosestCollision(
                trajectory);
        //if the ball not suppose to collide with object
        if (collisionInfo == null) {
            this.point = endTrajectory;
        } else {
        //if the ball suppose to collide with object
            Point p1 = collisionInfo.getIntersectionPoint();
            this.v = collisionInfo.getCollisionObject()
                    .hit(this, p1, this.v);
            this.point = this.v.applyToPoint(this.point);
        }
    }

    /**
     * @Method call to the function move one step
     */
    @Override
    public void timePassed() {
        moveOneStep();
    }

    /**
     * @param game the current game,
     * @Method add the ball to the sprites of the game
     */
    public void addToGame(GameLevel game) {
        game.addSprite(this);
    }

    /**
     * @param game the current game,
     * @Method remove the ball to the sprites of the game
     */
    public void removeFromGame(GameLevel game) {
        game.removeSprite(this);
    }

    /**
     * @Method if the hit listeners is not null, then add it to the list, if it
     * is empty then crate new list.
     */
    @Override
    public void addHitListener(HitListener hl) {
        if (this.hitListeners == null) {
            this.hitListeners = new ArrayList<HitListener>();
        }
        this.hitListeners.add(hl);
    }

    /**
     * @Method if the hit listeners is not null, then remove it from the list.
     */
    @Override
    public void removeHitListener(HitListener hl) {
        if (this.hitListeners != null) {
            this.hitListeners.remove(hl);
        }
    }

    /**
     * @param block the block that was hit.
     * @Method check if the ball is in the block, if it is true its return true,
     * else it returns false.
     * @return true if the ball is in the block and false if it is not.
     */
    public boolean isInBlock(Collidable block) {
        double leftX = block.getCollisionRectangle().getUpperLeft().getX();
        double rightX = block.getCollisionRectangle().getUpperLeft().getX()
                + block.getCollisionRectangle().getWidth();
        double upperY = block.getCollisionRectangle().getUpperLeft().getY();
        double lowerY = block.getCollisionRectangle().getUpperLeft().getY()
                + block.getCollisionRectangle().getHeight();
        if ((this.point.getX() > leftX && this.point.getX() < rightX)
                && (this.point.getY() > upperY && this.point.getY() < lowerY)) {
            return true;
        }
        return false;
    }
}

