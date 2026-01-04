//Lihi Lerner 207808155
package Game;

import spriteAndCollidable.Ball;
import spriteAndCollidable.Block;
import spriteAndCollidable.HitListener;

/**
 * create a ball remover that remove the ball from the game in specific cases.
 */

public class BallRemover implements HitListener {
    //magic numbers
    private static final int ONE = 1;
    //the current game
    private GameLevel game;
    //the num of the balls that are remains
    private Counter remainingBalls;

    /**
     * @param game         the current game
     * @param removedBalls the num of the balls that are removed.
     * @Method definition of ball remover with two values that given.
     * definite the game variable to the game of the ballRemover and
     * definite the removed balls variable to the remaining balls of the
     * ballRemover .
     */
    public BallRemover(GameLevel game, Counter removedBalls) {
        this.game = game;
        this.remainingBalls = removedBalls;
    }

    /**
     * @param beingHit the block that being hit
     * @param hitter   the ball that hit the death block and has to remove.
     * @Method first, remove the ball from the game. second, remove the ball
     * remover from the list of listeners of the remove ball. third, decrease
     * by 1 the num of the remaining balls.
     */
    @Override
    public void hitEvent(Block beingHit, Ball hitter) {
        hitter.removeFromGame(this.game);
        this.remainingBalls.decrease(ONE);
    }

    /**
     * @return the value of the counter remaining balls.
     * @Method return the value of the counter remaining balls.
     */
    public Counter getRemainingBalls() {
        return remainingBalls;
    }
}
