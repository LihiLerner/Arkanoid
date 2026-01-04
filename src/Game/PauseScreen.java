package Game;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

import java.awt.Color;

/**
 * The type Pause screen.
 */
public class PauseScreen implements Animation {
    //magic numbers
    private static final int TWO = 2;
    private static final int TEN = 10;
    private static final int THIRTY_TWO = 32;
    //the keyboard of the level
    private KeyboardSensor keyboard;
    //a boolean variable that sign if we have to stop the game
    private boolean stop;

    /**
     * Instantiates a new Pause screen.
     *
     * @param k the keyboard of the game.
     */
    public PauseScreen(KeyboardSensor k) {
        this.keyboard = k;
        this.stop = false;
    }
    /**
     * @Method Instantiates a new Pause screen.
     * @param d the draw surface of the game.
     */
    public void doOneFrame(DrawSurface d) {
        d.setColor(Color.BLACK);
        d.drawText(TEN, d.getHeight() / TWO,
                "paused -- press space to continue", THIRTY_TWO);
    }
    /**
     * @Method returns he field stop of the pause screen.
     * @return the field stop of the pause screen.
     */
    public boolean shouldStop() {
        return this.stop;
    }
}
