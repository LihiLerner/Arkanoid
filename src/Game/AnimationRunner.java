//Lihi Lerner 207808155
package Game;

import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.Sleeper;

/**
 * create an animation run loop.
 */
public class AnimationRunner {
    //magic numbers
    private static final int ZERO = 0;
    private static final int SIXTY = 60;
    private static final int THOUSAND = 1000;
    //the gui of the animation
    private GUI gui;

    /**
     * @param gui the gui of the game.
     */
    public AnimationRunner(GUI gui) {
        this.gui = gui;
    }

    /**
     * @param animation an animation.
     *                  run given animation loop.
     */
    public void run(Animation animation) {
        //the timing of the loop
        int millisecondsPerFrame = THOUSAND / SIXTY;
        //the time of sleeper in the game
        Sleeper sleeper = new Sleeper();
        while (!animation.shouldStop()) {
            long startTime = System.currentTimeMillis(); // timing
            DrawSurface d = this.gui.getDrawSurface();
            animation.doOneFrame(d);
            this.gui.show(d);
            long usedTime = System.currentTimeMillis() - startTime;
            long milliSecondLeftToSleep = millisecondsPerFrame - usedTime;
            if (milliSecondLeftToSleep > ZERO) {
                sleeper.sleepFor(milliSecondLeftToSleep);
            }
        }
    }

    /**
     * @return the gui of the animation runner.
     */
    public GUI getGui() {
        return this.gui;
    }
}

