//Lihi Lerner 207808155
package Game;

import biuoop.KeyboardSensor;

import java.util.List;

/**
 * The type Game flow.
 */
public class GameFlow {
    //magic numbers
    private static final int ZERO = 0;
    private biuoop.KeyboardSensor keyboard;
    private AnimationRunner runner;
    private Counter score;
    private ScoreTrackingListener scoreTrackingListener;

    /**
     * Instantiates a new Game flow.
     *
     * @param animationRunner       the animation runner
     * @param keyboard              the keyboard
     * @param scoreTrackingListener the score tracking listener
     */
    public GameFlow(AnimationRunner animationRunner, KeyboardSensor keyboard,
                    ScoreTrackingListener scoreTrackingListener) {
        this.runner = animationRunner;
        this.keyboard = keyboard;
        this.scoreTrackingListener = scoreTrackingListener;
        this.score = new Counter(ZERO);
    }

    /**
     * Run levels.
     *
     * @param levels the levels
     */
    public void runLevels(List<LevelInformation> levels) {
        int count = ZERO;
        for (LevelInformation levelInfo : levels) {
            GameLevel level = new GameLevel(levelInfo, this.runner.getGui(),
                    new ScoreTrackingListener(new Counter(
                            this.score.getValue())));
            level.initialize();
            while (level.getBallRemover().getRemainingBalls().getValue() != ZERO
                    && level.getBlockRemover().getRemainingBlocks().getValue()
                    != ZERO) {
                level.run();
            }
            this.score = new Counter(level.getScoreTrackingListenerValue().
                    getValue());
            count++;
            if (level.getBallRemover().getRemainingBalls().getValue() == ZERO) {
                runner.run(new KeyPressStoppableAnimation(level.getKeyboard(),
                        KeyboardSensor.SPACE_KEY,
                        new Winner(level.getKeyboard(), false,
                                this.score.getValue())));
                this.runner.getGui().close();
            }
            if (level.getBlockRemover().getRemainingBlocks().getValue() == ZERO
                    && count == levels.size()) {
                runner.run(new KeyPressStoppableAnimation(level.getKeyboard(),
                        KeyboardSensor.SPACE_KEY, new Winner(
                        level.getKeyboard(), true,
                        this.score.getValue())));
                this.runner.getGui().close();
            }
        }
    }
}
