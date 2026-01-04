package Game;

import biuoop.DrawSurface;
import spriteAndCollidable.Sprite;

import java.awt.Color;

/**
 * crate a score that draw on the screen.
 */
public class ScoreIndicator implements Sprite {
    //magic numbers
    private static final int ZERO = 0;
    private static final int FIFTEEN = 15;
    //the current game
    private GameLevel game;

    /**
     * @param game the current game.
     * @Method definite a given game to the game of the score indicator.
     */
    public ScoreIndicator(GameLevel game) {
        this.game = game;
    }

    /**
     * @param d the surface of the game.
     * @Method draw the score of the game.
     */
    @Override
    public void drawOn(DrawSurface d) {
        d.setColor(Color.lightGray);
        d.fillRectangle(ZERO, ZERO, 800,
                30);
        d.setColor(Color.BLACK);
        d.drawText(350, FIFTEEN, "Score: "
                        + this.game.getScoreTrackingListenerValue().getValue(),
                FIFTEEN);
        d.drawText(500, FIFTEEN, "Level Name: "
                        + this.game.getLevelInformation().levelName(),
                FIFTEEN);
    }

    @Override
    public void timePassed() {

    }

    /**
     * @param game the current game.
     * @Method add score indicator to the sprites of a given game.
     */
    public void addToGame(GameLevel game) {
        game.addSprite(this);
    }
}
