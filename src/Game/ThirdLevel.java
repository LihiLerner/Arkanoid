//Lihi Lerner 207808155
package Game;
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
public class ThirdLevel implements LevelInformation {
    //magic numbers
    private static final int ZERO = 0;
    private static final int WIDTH_OF_BLOCK = 52;
    private static final int X_START_OF_BLOCK = 738;
    private static final int HEIGHT_OF_FRAME = 600;
    private static final int WIDTH_OF_FRAME = 800;
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int FIVE = 5;
    private static final int TEN = 10;
    private static final int TWENTY = 20;
    private static final int FOURTY_FIVE = 45;


    /**
     * Instantiates a new Third level.
     */
    public ThirdLevel() {

    }
    @Override
    public int numberOfBalls() {
        return TWO;
    }

    @Override
    public List<Velocity> initialBallVelocities() {
        List<Velocity> velocities = new ArrayList<>();
            velocities.add(Velocity.fromAngleAndSpeed(FOURTY_FIVE, THREE));
            velocities.add(Velocity.fromAngleAndSpeed(-FOURTY_FIVE, THREE));
        return velocities;
    }

    @Override
    public int paddleSpeed() {
        return FIVE;
    }

    @Override
    public int paddleWidth() {
        return 70;
    }

    @Override
    public String levelName() {
        return "Green 3";
    }

    @Override
    public Sprite getBackground() {
        return new Sprite() {
            @Override
            public void drawOn(DrawSurface d) {
                d.setColor(Color.green.darker().darker());
                d.fillRectangle(ZERO, ZERO, WIDTH_OF_FRAME, HEIGHT_OF_FRAME);
                d.setColor(Color.BLACK);
                d.fillRectangle(50, 470, 100, 200);
                for (int i = ZERO; i < 5; i++) {
                    for (int j = ZERO; j < 5; j++) {
                        d.setColor(Color.WHITE);
                        d.fillRectangle(55 + 20 * j, 475 + 25 * i, 10,
                                20);
                    }
                }
                d.setColor(Color.darkGray.darker());
                d.fillRectangle(85, 380, 30, 90);
                d.setColor(Color.darkGray);
                d.fillRectangle(95, 180, 10, 200);
                d.setColor(Color.YELLOW);
                d.fillCircle(100, 190, 10);
                d.setColor(Color.RED);
                d.fillCircle(100, 190, 5);
                d.setColor(Color.white);
                d.fillCircle(100, 190, 2);
            }

            @Override
            public void timePassed() {

            }
        };
    }

    @Override
    public List<Block> blocks() {
        List<Block> blocks = new ArrayList<>();
                Color[] colors = {Color.gray, Color.red, Color.yellow,
                        Color.blue, Color.lightGray};
        for (int j = ZERO; j < colors.length; j++) {
            for (int i = ZERO; i < TEN - j; i++) {
                Geometry.Rectangle rect = new Geometry.Rectangle(new Geometry.Point(
                        X_START_OF_BLOCK - WIDTH_OF_BLOCK * i, 150
                        + TWENTY * j), WIDTH_OF_BLOCK, TWENTY);
                blocks.add(new Block(rect, colors[j]));
            }
        }
        return blocks;
    }

    @Override
    public int numberOfBlocksToRemove() {
        return 40;
    }

    @Override
    public Color colorOfPaddle() {
        return Color.orange;
    }
}
