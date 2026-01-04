package Game;

import spriteAndCollidable.Block;
import spriteAndCollidable.Sprite;
import spriteAndCollidable.Velocity;

import java.awt.Color;
import java.util.List;

/**
 * give an information about a specific level.
 */
public interface LevelInformation {
    /**
     * @return the num of balls in the level.
     * @Method return the num of balls in the level.
     */
    int numberOfBalls();

    /**
     * @return a list with initial velocity of each ball.
     * @Method return a list with initial velocity of each ball.
     */
    List<Velocity> initialBallVelocities();

    /**
     * @return the speed of the paddle.
     * @Method return the speed of the paddle.
     */
    int paddleSpeed();
    /**
     * @return the width of the paddle.
     * @Method return the width of the paddle.
     */
    int paddleWidth();

    /**
     * @return the name of the level.
     * @Method return the name of the level.
     */
    String levelName();
    /**
     * @return a sprite with the background of the level.
     * @Method returns a sprite with the background of the level.
     */
    Sprite getBackground();
    /**
     * @return a list with the  Blocks that make up this level, each block
     * contains its size, color and location.
     * @Method returns a list with the  Blocks that make up this level, each
     * block contains its size, color and location.
     */
    List<Block> blocks();
    /**
     * @return the number of blocks that should be removed in the level.
     * @Method returns the number of blocks that should be removed in the level.
     */
    int numberOfBlocksToRemove();

    /**
     * @return the color of the paddle in the game.
     * @Method returns the color of the paddle in the game.
     */
    Color colorOfPaddle();
}
