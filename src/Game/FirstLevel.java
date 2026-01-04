//Lihi Lerner 207808155
package Game;
import Geometry.Point;
import Geometry.Rectangle;
import biuoop.DrawSurface;
import spriteAndCollidable.Block;
import spriteAndCollidable.Sprite;
import spriteAndCollidable.Velocity;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * create the first level of the game and run it.
 */
public class FirstLevel implements LevelInformation {
    //magic numbers
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final int THREE = 3;
    private static final int PADDLE_SPEED = 10;
    private static final int WIDTH_OF_BLOCK = 40;
    private static final int PADDLE_WIDTH = 70;
    private static final int HEIGHT_OF_FRAME = 600;
    private static final int WIDTH_OF_FRAME = 800;

    /**
     * Instantiates a new First level.
     */
    public FirstLevel() {

    }
    @Override
    public int numberOfBalls() {
        return ONE;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        velocities.add(Velocity.fromAngleAndSpeed(ZERO, THREE));
        return velocities;
    }

    @Override
    public int paddleSpeed() {
        return PADDLE_SPEED;
    }

    @Override
    public int paddleWidth() {
        return PADDLE_WIDTH;
    }

    @Override
    public String levelName() {
        return "Direct hit";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(Color.BLACK);
                d.fillRectangle(ZERO, ZERO, WIDTH_OF_FRAME, HEIGHT_OF_FRAME);
                d.setColor(Color.pink);
                d.fillCircle(400, 170, 100);
                d.setColor(Color.yellow);
                d.fillCircle(400, 170, 90);
                d.setColor(Color.cyan);
                d.fillCircle(400, 170, 80);
                d.setColor(Color.green);
                d.fillCircle(400, 170, 70);
                d.setColor(Color.orange);
                d.fillCircle(400, 170, 60);
                d.setColor(Color.white);
                d.fillCircle(400, 170, 50);
            }

            @Override
            public void timePassed() {

            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
        blocks.add(new Block(new Rectangle(new Point(380, 150),
                WIDTH_OF_BLOCK, WIDTH_OF_BLOCK), Color.RED));
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return ONE;
    }

    @Override
    public Color colorOfPaddle() {
        return Color.red;
    }
}
