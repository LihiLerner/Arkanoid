//Lihi Lerner 207808155
package spriteAndCollidable;

import Game.GameLevel;
import Geometry.Point;
import Geometry.Rectangle;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

import java.awt.Color;

/**
 * definite new paddle that move on the screen with the arrow keys.
 */

public class Paddle implements Sprite, Collidable {
    //magic numbers
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int FOUR = 4;
    private static final int FIVE = 5;
    private static final int TEN = 10;
    private static final int THIRTY = 30;
    private static final int SIXTY = 60;
    private static final int THREE_HUNDRED = 300;
    private static final int MAX_LIMIT_OF_FRAME = 790;

    //the keyboard of the paddle
    private biuoop.KeyboardSensor keyboard;
    //a paddle is a block that can move
    private Block shape;
    private int speed;
    private Color color;

    /**
     * @param shape a block, the shape and color of the paddle.
     * @param speed the speed of the paddle.
     * @Method create new paddle
     */
    public Paddle(Block shape, int speed) {
        this.shape = shape;
        this.keyboard = null;
        this.speed = speed;
        this.color = shape.getColor();
    }

    /**
     * @Method move left the paddle
     */
    public void moveLeft() {
        if (this.shape.getCollisionRectangle().getUpperLeft().getX()
                > TEN) {
            this.shape.getCollisionRectangle().getUpperLeft()
                    .setX(this.shape.getCollisionRectangle().
                            getUpperLeft().getX() - this.speed);
        }
    }

    /**
     * @Method move right the paddle
     */
    public void moveRight() {
        if (this.shape.getCollisionRectangle().getUpperLeft().getX()
                < MAX_LIMIT_OF_FRAME
                - shape.getCollisionRectangle().getWidth()) {
            this.shape.getCollisionRectangle().getUpperLeft()
                    .setX(this.shape.getCollisionRectangle().getUpperLeft()
                            .getX() + this.speed);
        }
    }

    /**
     * @Method if the user pressed the left key, call the method that move the
     * paddle to the left. if the user pressed the right key, call the method
     * that move the paddle to the right.
     */
    public void timePassed() {
        if (this.keyboard.isPressed(KeyboardSensor.LEFT_KEY)) {
            moveLeft();
        } else if (this.keyboard.isPressed(KeyboardSensor.RIGHT_KEY)) {
            moveRight();
        }
    }

    /**
     * @param d the surface of the game
     * @Method draw the paddle on the surface
     */
    public void drawOn(DrawSurface d) {
        d.setColor(Color.black);
        d.drawRectangle((int) this.shape.getCollisionRectangle().getUpperLeft()
                        .getX(),
                (int) this.shape.getCollisionRectangle().getUpperLeft().getY(),
                (int) shape.getCollisionRectangle().getWidth(),
                (int) shape.getCollisionRectangle().getHeight());
        d.setColor(this.color);
        d.fillRectangle((int) this.shape.getCollisionRectangle().
                        getUpperLeft().getX(),
                (int) this.shape.getCollisionRectangle().getUpperLeft().
                        getY(), (int) shape.getCollisionRectangle().getWidth(),
                (int) shape.getCollisionRectangle().getHeight());
    }

    /**
     * @Method return the rectangle shape of the paddle.
     * @return the rectangle shape of the paddle.
     */
    public Rectangle getCollisionRectangle() {
        return this.shape.getCollisionRectangle();
    }

    /**
     * @param collisionPoint  the collision point between the ball and the
     *                        paddle.
     * @param currentVelocity the current velocity of the ball.
     * @param hitter the ball that hit the block.
     * @Method divide the paddle to 5 parts, define for each part if the ball
     * collide it, the new velocity depends on angle and speed.
     * @return the new velocity of the ball after it hit the paddle.
     */
    public Velocity hit(Ball hitter, Point collisionPoint,
                        Velocity currentVelocity) {
        Velocity newV = currentVelocity;
        //if the ball collide with the left-most region of the paddle
        if (collisionPoint.getX() >= this.shape.getCollisionRectangle()
                .getUpperLeft().getX()
                && collisionPoint.getX() <= (this.shape.getCollisionRectangle()
                .getUpperLeft().getX() + shape.getCollisionRectangle().
                getWidth() / FIVE)) {
            newV = Velocity.fromAngleAndSpeed(THREE_HUNDRED, FIVE);
        }
        //if the ball collide with the  second left region of the paddle
        if (collisionPoint.getX() >= this.shape.getCollisionRectangle()
                .getUpperLeft().getX() + shape.getCollisionRectangle().
                getWidth() / FIVE
                && collisionPoint.getX() <= (this.shape.getCollisionRectangle().
                getUpperLeft().getX() + TWO * shape
                .getCollisionRectangle().getWidth() / FIVE)) {
            newV = Velocity.fromAngleAndSpeed((THREE_HUNDRED + THIRTY),
                    FIVE);
        }
        //if the ball collide with the  middle of the paddle
        if (collisionPoint.getX() >= this.shape.getCollisionRectangle()
                .getUpperLeft().getX() + TWO * shape.getCollisionRectangle().
                getWidth() / FIVE && collisionPoint.getX() <= (this.shape
                .getCollisionRectangle().getUpperLeft().getX() + THREE * shape.
                getCollisionRectangle().getWidth() / FIVE)) {
            newV = new Velocity(currentVelocity.getDx(),
                    -currentVelocity.getDy());
        }
        //if the ball collide with the second left region of the paddle
        if (collisionPoint.getX() >= this.shape.getCollisionRectangle()
                .getUpperLeft().getX() + THREE * shape.getCollisionRectangle().
                getWidth() / FIVE && collisionPoint.getX()
                <= (this.shape.getCollisionRectangle().getUpperLeft().getX()
                + FOUR * shape.getCollisionRectangle().getWidth()
                / FIVE)) {
            newV = Velocity.fromAngleAndSpeed(THIRTY, FIVE);
        }
        //if the ball collide with the second left region of the paddle
        if (collisionPoint.getX() >= this.shape.getCollisionRectangle()
                .getUpperLeft().getX() + FOUR * shape.getCollisionRectangle().
                getWidth() / FIVE
                && collisionPoint.getX() <= (this.shape.getCollisionRectangle().
                getUpperLeft().getX() + shape.getCollisionRectangle().
                getWidth())) {
            newV = Velocity.fromAngleAndSpeed(SIXTY, FIVE);
        }
        return newV;
    }

    /**
     * @param g the game that we play.
     * @Method add this paddle to the game - add the paddle to the sprites of
     * the game and to the collidables of the game.
     */
    public void addToGame(GameLevel g) {
        g.addSprite(this);
        g.addCollidable(this);
    }

    /**
     * @param keyboard a keyboard
     * @Method define the given keyboard to the keyboard of the paddle
     */
    public void setKeyboard(KeyboardSensor keyboard) {
        this.keyboard = keyboard;
    }
}

