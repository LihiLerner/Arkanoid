//Lihi Lerner 207808155
package spriteAndCollidable;

import Game.GameLevel;
import Geometry.Point;
import Geometry.Rectangle;
import biuoop.DrawSurface;

import java.awt.Color;
import java.util.ArrayList;

/**
 * create a drawn block that ball can collide with it.
 */
public class Block implements Collidable, Sprite, HitNotifier {
    public static final double COMPARISION_THRESHOLD = 0.00001;

    //the shape of the block
    private Rectangle shape;
    //the color of the block
    private Color color;
    //the hit listeners of the game
    private java.util.List<HitListener> hitListeners;

    /**
     * @param shape the shape of  the block
     * @param color the color of the block
     * @Method constructor-give the function all the parameters, and it
     * creates a new block with these parameters.
     */
    public Block(Rectangle shape, Color color) {
        this.shape = shape;
        this.color = color;

    }

    /**
     * @Method return the shape (the rectangle) of the block
     */
    @Override
    public Rectangle getCollisionRectangle() {
        return shape;
    }

    /**
     * @param collisionPoint  the intersection point between the ball and the
     *                        block
     * @param currentVelocity the current velocity of the ball
     * @return the new velocity of the ball when it collides with the ball.
     * @Method check if the ball collide with the block. if no, it returns the
     * current velocity. else, it checks where was the intersection, which
     * edge of the block. if it collides with the up or downside it changes
     * the vertical direction, if it collides with the right or left side it
     * changes the horizontal direction.
     */
    @Override
    public Velocity hit(Ball hitter, Point collisionPoint,
                        Velocity currentVelocity) {
        double rightX = shape.getUpperLeft().getX() + shape.getWidth();
        double lowerY = shape.getUpperLeft().getY() + shape.getHeight();
        Point lowerRight = new Point(rightX, lowerY);
        Velocity newVelocity = currentVelocity;
        if (collisionPoint == null) {
            return currentVelocity;
        }
        if (hitter.isInBlock(this)) {
            newVelocity = new Velocity(-currentVelocity.getDx(),
                    -currentVelocity.getDy());
        } else {
            //if the collision was on the upper edge
            if (Math.abs(collisionPoint.getY()
                    - this.shape.getUpperLeft().getY())
                    <= COMPARISION_THRESHOLD) {
                newVelocity = new Velocity(currentVelocity.getDx(),
                        -currentVelocity.getDy());
            }
            //if the collision was on the lower edge
            if (Math.abs(collisionPoint.getY() - lowerRight.getY())
                    <= COMPARISION_THRESHOLD) {
                newVelocity = new Velocity(currentVelocity.getDx(),
                        -currentVelocity.getDy());
            }
            //if the collision was on the left edge
            if (Math.abs(collisionPoint.getX()
                    - this.shape.getUpperLeft().getX())
                    <= COMPARISION_THRESHOLD) {
                newVelocity = new Velocity(-currentVelocity.getDx(),
                        currentVelocity.getDy());
            }
            //if the collision was on the right edge
            if (Math.abs(collisionPoint.getX() - rightX)
                    <= COMPARISION_THRESHOLD) {
                newVelocity = new Velocity(-currentVelocity.getDx(),
                        currentVelocity.getDy());
            }
        }
        this.notifyHit(hitter);
        return newVelocity;
    }

    /**
     * @param surface the surface of the game
     * @Method draw the block
     */
    public void drawOn(DrawSurface surface) {
        surface.setColor(Color.black);
        surface.drawRectangle((int) this.shape.getUpperLeft().getX(),
                (int) this.shape.getUpperLeft().getY(), (int) shape.getWidth(),
                (int) shape.getHeight());
        surface.setColor(this.color);
        surface.fillRectangle((int) this.shape.getUpperLeft().getX(),
                (int) this.shape.getUpperLeft().getY(), (int) shape.getWidth(),
                (int) shape.getHeight());
    }

    /**
     * @Method
     */
    @Override
    public void timePassed() {

    }

    /**
     * @param game the current game that we play.
     * @Method add the block to the sprites of the game and to the collidables
     * of the game.
     */
    public void addToGame(GameLevel game) {
        game.addSprite(this);
        game.addCollidable(this);
    }

    /**
     * @param game the current game that we play.
     * @Method remove the block from the sprites of the game and from
     * the collidables of the game.
     */
    public void removeFromGame(GameLevel game) {
        game.removeCollidable(this);
        game.removeSprite(this);
    }

    /**
     * @param hitter the current ball that hit the block.
     * @Method create a copy of the listeners list and call of each of them to
     * the method hit event.
     */
    private void notifyHit(Ball hitter) {
        // Make a copy of the hitListeners before iterating over them.
        if (this.hitListeners != null) {
            java.util.List<HitListener> listeners = new ArrayList<HitListener>(
                    this.hitListeners);
            // Notify all listeners about a hit event:
            for (HitListener hl : listeners) {
                hl.hitEvent(this, hitter);
            }
        }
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
     * @param hl a hit listener.
     * @Method if the hit listeners is not null, then remove it from the list.
     */
    @Override
    public void removeHitListener(HitListener hl) {
        if (this.hitListeners != null) {
            this.hitListeners.remove(hl);
        }
    }

    /**
     * @Method returns the color of the ball.
     * @return return the color of the ball.
     */
    public Color getColor() {
        return color;
    }
}

