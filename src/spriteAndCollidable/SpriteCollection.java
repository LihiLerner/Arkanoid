//Lihi Lerner 207808155
package spriteAndCollidable;

import biuoop.DrawSurface;

import java.util.ArrayList;

/**
 * create a list of sprites, draw it on the screen and call the time passed
 * method.
 */
public class SpriteCollection {
    //a list of sprites
    private ArrayList<Sprite> sprites;

    /**
     * @param s a given sprite
     * @Method if the sprites list is null so create a new list. Else, add the
     * given sprite to the list of sprites.
     */
    public void addSprite(Sprite s) {
        if (this.sprites == null) {
            this.sprites = new ArrayList<Sprite>();
        }
        sprites.add(s);
    }

    /**
     * @Method activate the time passed method on each sprite in the list of
     * the collection sprite.
     */
    public void notifyAllTimePassed() {
        ArrayList<Sprite> copySprites = new ArrayList<Sprite>(this.sprites);
        for (Sprite copySprite : copySprites) {
            copySprite.timePassed();
        }
    }

    /**
     * @param d the surface of the game.
     * @Method activate the draw on method on each sprite in the list of
     * the collection sprite.
     */
    public void drawAllOn(DrawSurface d) {
        for (Sprite sprite : sprites) {
            sprite.drawOn(d);
        }
    }

    /**
     * @param s a given sprite
     * @Method if the sprites list is not null remove the
     * given sprite from the list of sprites.
     */
    public void removeSprite(Sprite s) {
        if (this.sprites != null) {
            sprites.remove(s);
        }
    }
}
