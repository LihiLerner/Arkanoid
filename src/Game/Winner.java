//Lihi Lerner 207808155
package Game;
import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * checks if the user win the game or not.
 */
public class Winner implements Animation {
    //magic numbers
    private static final int TWO = 2;
    private static final int TEN = 10;
    private static final int THIRTY_TWO = 32;


    private KeyboardSensor keyboard;
    private boolean isTheWinner;
    private int score;

    /**
     * Instantiates a new Winner.
     *
     * @param keyboard    the keyboard of the level.
     * @param isTheWinner notify if the user is the Game.winner.
     * @param score       the score of the game.
     */
    public Winner(KeyboardSensor keyboard, boolean isTheWinner, int score) {
        this.keyboard = keyboard;
        this.isTheWinner = isTheWinner;
        this.score = score;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        if (isTheWinner) {
            d.drawText(TEN, d.getHeight() / TWO,
                    "You Win! Your score is "  + score, THIRTY_TWO);
        } else {
            d.drawText(TEN, d.getHeight() / TWO,
                    "Game Over. Your score is " + score, THIRTY_TWO);
        }
    }

    @Override
    public boolean shouldStop() {
        return false;
    }
}
