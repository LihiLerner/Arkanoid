//Lihi Lerner 207808155
package Game;

import biuoop.DrawSurface;

/**
 * an interface of animation.
 */
public interface Animation {
    /**
     * @param d the draw surface of the game
     * start one frame of the animation.
     */
    void doOneFrame(DrawSurface d);
    /**
     * check if the animation should stop.
     * @return a boolean variable.
     */
    boolean shouldStop();
}
