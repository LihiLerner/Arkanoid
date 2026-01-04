//Lihi Lerner 207808155
package Game;

import spriteAndCollidable.Ball;
import spriteAndCollidable.Block;
import spriteAndCollidable.HitListener;

/**
 * a Game.BlockRemover is in charge of removing blocks from the game, as well as keeping count
 * of the number of blocks that remain.
 */

public class BlockRemover implements HitListener {
    //magic numbers
    private static final int ONE = 1;
    private static final int FIVE = 5;

    //the current game
    private GameLevel game;
    //the num of blocks that remains
    private Counter remainingBlocks;
    /**
     * @param game         the current game
     * @param removedBlocks the num of blocks that remains.
     * @Method definition of block remover with two values that given.
     * definite the game variable to the game of the ballRemover and
     * definite the removed blocks variable to the remaining blocks of the
     * ballRemover.
     */
    public BlockRemover(GameLevel game, Counter removedBlocks) {
        this.game = game;
        this.remainingBlocks = removedBlocks;
    }

    /**
     * @param beingHit         the block that being hit
     * @param hitter the ball that hit the death block and has to remove.
     * @Method first, remove the ball from the game. second, remove the ball
     * remover from the list of listeners of the remove ball. third, decrease
     * by 1 the num of the remaining balls. then, increase the score of the
     * game by 5 points.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        beingHit.removeFromGame(this.game);
        beingHit.removeHitListener(this);
        this.remainingBlocks.decrease(ONE);
        game.getScoreTrackingListenerValue().increase(FIVE);
    }

    /**
     * @return the value of the counter remaining blocks.
     * @Method return the value of the counter remaining blocks.
     */
    public Counter getRemainingBlocks() {
        return remainingBlocks;
    }
}
