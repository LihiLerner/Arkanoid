//Lihi Lerner 207808155
package spriteAndCollidable;

import biuoop.DrawSurface;

/**
 * an interface that draw the sprite and notify the sprite that time has
 * passed.
 */
public interface Sprite {

    /**
     * @param d the surface of the game
     * @Method draw the sprite to the screen.
     */
    void drawOn(DrawSurface d);

    /**
     * @Method notify the sprite that time has passed.
     */
    void timePassed();
}

