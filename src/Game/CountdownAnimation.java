package Game;

import biuoop.DrawSurface;
import biuoop.Sleeper;
import spriteAndCollidable.SpriteCollection;

import java.awt.Color;

/**
 * The Game.CountdownAnimation will display the given gameScreen,
 * for numOfSeconds seconds, and on top of them it will show
 * a countdown from countFrom back to 1, where each number will
 * appear on the screen for (numOfSeconds / countFrom) seconds, before
 * it is replaced with the next one.
 */
public class CountdownAnimation implements Animation {
    //magic numbers
    private static final int ZERO = 0;
    private static final int ONE = 1;
    private static final int THREE = 3;
    private static final int FOURTY = 40;
    private static final int THREE_HUNDRED = 300;
    private static final int FOUR_HUNDRED = 400;
    private static final int THOUSAND = 1000;
    private double numOfSeconds;
    private int countFrom;
    private int currentCountFrom;
    private SpriteCollection gameScreen;
    private boolean stop;

    /**
     * Instantiates a new Countdown animation.
     *
     * @param numOfSeconds the num of seconds that the text will present on the
     *                     screen.
     * @param countFrom    the number that we want to count from.
     * @param gameScreen   the game screen of the game.
     * @Method create new count down animation.
     */
    public CountdownAnimation(double numOfSeconds,
                              int countFrom,
                              SpriteCollection gameScreen) {
        this.numOfSeconds = numOfSeconds;
        this.countFrom = countFrom;
        this.gameScreen = gameScreen;
        this.currentCountFrom = countFrom;
        this.stop = false;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        Sleeper sleeper = new Sleeper();
        if (this.currentCountFrom < this.countFrom) {
            sleeper.sleepFor((long) ((this.numOfSeconds / THREE) * THOUSAND));
        }
        this.gameScreen.drawAllOn(d);
        if (this.currentCountFrom != ZERO) {
            d.setColor(Color.RED);
            d.drawText(FOUR_HUNDRED, THREE_HUNDRED, String.valueOf(
                    this.currentCountFrom), FOURTY);
        }
        this.currentCountFrom = this.currentCountFrom - ONE;
        if (this.currentCountFrom < ZERO) {
            this.stop = true;
        }
    }

    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}

