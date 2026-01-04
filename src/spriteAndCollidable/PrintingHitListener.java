//Lihi Lerner 207808155
package spriteAndCollidable;

/**
 * definite hit listener that print sentence when a block was hit.
 */

public class PrintingHitListener implements HitListener {
    /**
     * @param beingHit the block that the ball hit it.
     * @param hitter   the ball that's doing the hitting.
     * @Method print a sentence that a block was hit.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        System.out.println("A Block was hit.");
    }
}
