//Lihi Lerner 207808155
package Game;

import spriteAndCollidable.Ball;
import spriteAndCollidable.Block;
import spriteAndCollidable.HitListener;

/**
 * calculate the score of the game.
 */
public class ScoreTrackingListener implements HitListener {
    //magic numbers
    private static final int FIVE = 5;
    private static final int HUNDRED = 100;

    //the score of the game
    private Counter currentScore;

    /**
     * @param scoreCounter the current score of the game.
     * @Method definite a given counter to the current score of the score
     * tracking listener.
     */

    public ScoreTrackingListener(Counter scoreCounter) {
        this.currentScore = scoreCounter;
    }

    /**
     * @return the current score of the game.
     * @Method return the current score of the game.
     */
    public Counter getCurrentScore() {
        return currentScore;
    }

    /**
     * @param hitter the ball that hit the block.
     * @param beingHit the block that was hit.
     * @Method increase the current score of the game by 5 points.
     */
    public void hitEvent(Block beingHit, Ball hitter) {
        this.currentScore.increase(FIVE);
    }

    /**
     * @Method increase the current score of the game by 100 points.
     */
    public void endOfGame() {
        this.currentScore.increase(HUNDRED);
    }

}
