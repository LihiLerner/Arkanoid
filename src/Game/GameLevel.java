//Lihi Lerner 207808155
package Game;

import Geometry.Point;
import Geometry.Rectangle;
import biuoop.DrawSurface;
import biuoop.GUI;
import biuoop.KeyboardSensor;
import spriteAndCollidable.Ball;
import spriteAndCollidable.Block;
import spriteAndCollidable.Collidable;
import spriteAndCollidable.GameEnvironment;
import spriteAndCollidable.Paddle;
import spriteAndCollidable.Sprite;
import spriteAndCollidable.SpriteCollection;

import java.awt.Color;
import java.util.List;

/**
 * create a game with blocks, paddle and two balls that move on the screen.
 */
public class GameLevel implements Animation {
    //magic numbers
    private static final int ZERO = 0;
    private static final int TWO = 2;
    private static final int THREE = 3;
    private static final int FIVE = 5;
    private static final int TEN = 10;
    private static final int TWENTY = 20;
    private static final int THIRTY = 30;
    private static final int PADDLE_UPPER_LEFT_X = 400;
    private static final int PADDLE_UPPER_LEFT_Y = 560;
    private static final int HEIGHT_OF_FRAME = 600;
    private static final int WIDTH_OF_FRAME = 800;
    //the sprite collection of the game
    private SpriteCollection sprites;
    //the environment of the game
    private GameEnvironment environment;
    //the paddle of the game
    private Paddle paddle;
    //the score tracking listener of the game
    private ScoreTrackingListener scoreTrackingListener;
    //the score indicator of the game
    private ScoreIndicator scoreIndicator;
    //the block remover of the game
    private BlockRemover blockRemover;
    //the ball remove of the game
    private BallRemover ballRemover;
    //the animation runner of the game
    private AnimationRunner runner;
    //a boolean variable that indicates if the game is running at that time
    private boolean running;
    //the gui of the game
    private GUI gui;
    //the keyboard of the game
    private biuoop.KeyboardSensor keyboard;
    //the level information of the level
    private LevelInformation levelInformation;

    /**
     * @param gui                   the gui of the game.
     * @param levelInformation      the level information of the level.
     * @param scoreTrackingListener the score of the game.
     * @Method definite a new block remover to the block remover of the game.
     * definite a new ball remover to the ball remover of the game.
     * definite a new score tracking listener to the score tracking
     * of the game.
     * definite a new score indicator to the score indicator of the game.
     */
    public GameLevel(LevelInformation levelInformation, GUI gui,
                     ScoreTrackingListener scoreTrackingListener) {
        this.gui = gui;
        this.levelInformation = levelInformation;
        addSprite(this.levelInformation.getBackground());
        this.blockRemover = new BlockRemover(this,
                new Counter(this.levelInformation.numberOfBlocksToRemove()));
        this.ballRemover = new BallRemover(this, new Counter(
                this.levelInformation.numberOfBalls()));
        this.scoreTrackingListener = scoreTrackingListener;
        this.scoreIndicator = new ScoreIndicator(this);
        this.keyboard = null;
    }

    /**
     * @param c the collidable object that we want to add to the game
     *          environment.
     * @Method add the collidable to the game environment. if its null, the
     * function creates new game environment.
     */
    public void addCollidable(Collidable c) {
        if (this.environment == null) {
            this.environment = new GameEnvironment();
        }
        environment.addCollidable(c);
    }

    /**
     * @param s the sprite object that we want to add to the sprites of the
     *          game.
     * @Method add the sprite object to the sprite of the game. if its null,
     * the function creates new sprite collection.
     */
    public void addSprite(Sprite s) {
        if (this.sprites == null) {
            this.sprites = new SpriteCollection();
        }
        this.sprites.addSprite(s);
    }

    /**
     * @Method Initialize a new game: create the Blocks, ball and Paddle and
     * add them to the game.
     */
    public void initialize() {
        this.environment = new GameEnvironment();
        this.paddle = createPaddle();
        paddle.addToGame(this);
        //draw some raw's of blocks
        setFrame();
        List<Block> blocks = this.levelInformation.blocks();
        for (Block block : blocks) {
            block.addToGame(this);
            block.addHitListener(this.blockRemover);
        }
        createBalls(this.levelInformation.numberOfBalls());
        this.scoreIndicator.addToGame(this);
    }

    /**
     * @Method Run the game - start the animation loop and close it when
     * all the blocks remove or all the ball remove.
     */
    public void run() {
        CountdownAnimation countdownAnimation = new CountdownAnimation(
                TWO, THREE, this.sprites);
        this.runner = new AnimationRunner(this.gui);
        this.runner.run(countdownAnimation);
        this.running = true;
        this.runner.run(this);
    }

    /**
     * @param c a collidable object.
     * @Method if the environment of the game is not empty, removes c from the
     * environment of the game.
     */
    public void removeCollidable(Collidable c) {
        if (this.environment != null) {
            this.environment.removeCollidable(c);
        }
    }

    /**
     * @param s a sprite object.
     * @Method if the sprites of the game is not empty, removes s from the
     * sprites of the game.
     */
    public void removeSprite(Sprite s) {
        if (this.sprites != null) {
            this.sprites.removeSprite(s);
        }
    }

    /**
     * @Method create the frame of the game, add them to the game and
     * add the block remover listener to each of them.
     */
    public void setFrame() {
        Block top = new Block(new Geometry.Rectangle(new Point(TEN, THIRTY),
                WIDTH_OF_FRAME, TEN), Color.GRAY);
        top.addToGame(this);
        Block right = new Block(new Geometry.Rectangle(new Point(
                WIDTH_OF_FRAME - TEN, THIRTY),
                TEN, WIDTH_OF_FRAME - TWENTY), Color.GRAY);
        right.addToGame(this);
        Block down = new Block(new Rectangle(new
                Point(TEN, HEIGHT_OF_FRAME), WIDTH_OF_FRAME - TEN, TEN),
                Color.BLUE);
        down.addToGame(this);
        down.addHitListener(ballRemover);
        Block left = new Block(new Geometry.Rectangle(
                new Point(ZERO, THIRTY),
                TEN, WIDTH_OF_FRAME), Color.GRAY);
        left.addToGame(this);
    }

    /**
     * @param numOfBalls the num of balls that the function has to create.
     * @Method create the balls of the game , set for each ball it environment
     * and add them to the game.
     */
    public void createBalls(int numOfBalls) {
        for (int i = ZERO; i < numOfBalls; i++) {
            Ball newBall = new Ball(new Point(410.0, 555.0), FIVE,
                    Color.white, this.levelInformation.initialBallVelocities().
                    get(i));
            newBall.setGameEnvironment(this.environment);
            newBall.addToGame(this);
        }
    }

    /**
     * @return the score of the game.
     * @Method return the score of the game.
     */
    public Counter getScoreTrackingListenerValue() {
        return this.scoreTrackingListener.getCurrentScore();
    }

    /**
     * @Method draw all the sprites in the game and check some conditions
     * about a key press stoppable animation.
     */
    @Override
    public void doOneFrame(DrawSurface d) {
        this.paddle.setKeyboard(this.gui.getKeyboardSensor());
        this.keyboard = gui.getKeyboardSensor();
        sprites.drawAllOn(d);
        sprites.notifyAllTimePassed();
        //if all the blocks removed
        if (this.blockRemover.getRemainingBlocks().getValue() == ZERO) {
            this.running = false;
            this.scoreTrackingListener.endOfGame();
        }
        //if all the balls removed
        if (this.ballRemover.getRemainingBalls().getValue() == ZERO) {
            this.running = false;
        }
        if (this.keyboard.isPressed("p") || this.keyboard.isPressed("P")
                || this.keyboard.isPressed("פ")) {
            KeyPressStoppableAnimation kpsa = new KeyPressStoppableAnimation(
                    this.keyboard, KeyboardSensor.SPACE_KEY, new PauseScreen(
                    this.keyboard));
            this.runner.run(kpsa);
        }
    }

    /**
     * @return the opposite of the running of the game level.
     * @Method return the opposite of the running of the game level.
     */
    @Override
    public boolean shouldStop() {
        return !this.running;
    }

    /**
     * @return the new paddle.
     * @Method create a new paddle.
     */
    public Paddle createPaddle() {
        return new Paddle(new Block(new Geometry.
                Rectangle(new Point(PADDLE_UPPER_LEFT_X
                - (double) this.levelInformation.paddleWidth() / TWO,
                PADDLE_UPPER_LEFT_Y),
                this.levelInformation.paddleWidth(), THIRTY / TWO),
                this.levelInformation.colorOfPaddle()),
                this.levelInformation.paddleSpeed());
    }

    /**
     * @return the level information of the game.
     * @Method return the level information of the game.
     */
    public LevelInformation getLevelInformation() {
        return levelInformation;
    }

    /**
     * @return the ball remover of the game.
     * @Method return the ball remover of the game.
     */
    public BallRemover getBallRemover() {
        return ballRemover;
    }

    /**
     * @return the block remover of the game.
     * @Method return the block remover of the game.
     */
    public BlockRemover getBlockRemover() {
        return blockRemover;
    }

    /**
     * @return the keyboard of the game.
     * @Method return the keyboard of the game.
     */
    public KeyboardSensor getKeyboard() {
        return keyboard;
    }
}
