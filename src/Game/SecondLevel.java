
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
 * create the second level of the game and run it.
 */
public class SecondLevel implements LevelInformation {
    //magic numbers
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final int THREE = 3;
    private static final int SIX = 6;
    private static final int TEN = 10;
    private static final int FIFTEEN = 15;
    private static final int WIDTH_OF_BLOCK = 52;
    private static final int HEIGHT_OF_FRAME = 600;
    private static final int WIDTH_OF_FRAME = 800;
    private static final int X_START_OF_BLOCK = 738;

    /**
     * Instantiates a new Second level.
     */
    public SecondLevel() {

    }
    @Override
    public int numberOfBalls() {
        return TEN;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
        for (int i = ONE; i < SIX; i++) {
            velocities.add(Velocity.fromAngleAndSpeed(TEN * i, THREE));
        }
        for (int i = ONE; i < SIX; i++) {
            velocities.add(Velocity.fromAngleAndSpeed(-TEN * i, THREE));
        }
        return velocities;
    }

    @Override
    public int paddleSpeed() {
        return THREE;
    }

    @Override
    public int paddleWidth() {
        return 600;
    }

    @Override
    public String levelName() {
        return "Wide easy";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(Color.WHITE);
                d.fillRectangle(ZERO, ZERO, WIDTH_OF_FRAME, HEIGHT_OF_FRAME);
                d.setColor(Color.YELLOW);
                d.fillCircle(100, 100, 50);
                d.setColor(Color.orange);
                d.fillCircle(100, 100, 30);
                for (int i = ZERO; i < 20; i++) {
                    d.setColor(Color.yellow);
                    d.drawLine(100, 130, 10 + 10 * i, 250);
                }
            }

            @Override
            public void timePassed() {

            }
        };
    }

    @Override
    public List<Block> blocks() {
        Color[] colors = {Color.cyan, Color.cyan, Color.pink, Color.pink,
                Color.blue, Color.blue, Color.green, Color.green, Color.green,
                Color.yellow, Color.yellow, Color.orange, Color.orange,
                Color.red, Color.red};
        List<Block> blocks = new ArrayList<>();
        for (int i = ZERO; i < FIFTEEN; i++) {
            blocks.add(new Block(new Rectangle(new Point(
                    X_START_OF_BLOCK - WIDTH_OF_BLOCK * i, 250),
                    WIDTH_OF_BLOCK, 20), colors[i]));
        }
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return FIFTEEN;
    }

    @Override
    public Color colorOfPaddle() {
        return Color.orange;
    }

}
