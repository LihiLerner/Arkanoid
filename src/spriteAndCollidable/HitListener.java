//Lihi Lerner 207808155
package spriteAndCollidable;

/**
 * an interface that defines method that every object that define as hit
 * listener has to implement.
 */
public interface HitListener {
    /**
     * @param beingHit the block that the ball hit it.
     * @param hitter   the ball that's doing the hitting.
     * @Method This method is called whenever the beingHit object is hit.
     */
    void hitEvent(Block beingHit, Ball hitter);
}
