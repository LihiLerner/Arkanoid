//Lihi Lerner 207808155
import Game.AnimationRunner;
import Game.Counter;
import Game.GameFlow;
import Game.LevelInformation;
import Game.ScoreTrackingListener;
import Game.ThirdLevel;
import Game.FirstLevel;
import Game.SecondLevel;
import biuoop.GUI;

import java.util.ArrayList;
import java.util.List;

/**
 * a game.
 */
public class Ass6Game {
    //magic numbers
    private static final int ZERO = 0;
    private static final int HEIGHT_OF_FRAME = 600;
    private static final int WIDTH_OF_FRAME = 800;
    /**
     * @param args
     * create new game, initialize and run it.
     */
    public static void main(String[] args) {
        List<LevelInformation> levels = new ArrayList<>();
        if (args.length != ZERO) {
            for (int i = ZERO; i < args.length; i++) {
                try {
                    Double.parseDouble(args[i].toString());
                    if (args[i].toString().equals("1")) {
                        levels.add(new FirstLevel());
                    } else if (args[i].toString().equals("2")) {
                        levels.add(new SecondLevel());
                    } else if (args[i].toString().equals("3")) {
                        levels.add(new ThirdLevel());
                    }
                } catch (Exception e) {
                }
            }
            if (levels.isEmpty()) {
                levels.add(new FirstLevel());
                levels.add(new SecondLevel());
                levels.add(new ThirdLevel());
            }
        } else {
            levels.add(new FirstLevel());
            levels.add(new SecondLevel());
            levels.add(new ThirdLevel());
        }
        GUI gui = new GUI("Game", WIDTH_OF_FRAME, HEIGHT_OF_FRAME);
        ScoreTrackingListener scoreTrackingListener = new
                ScoreTrackingListener(new Counter(ZERO));
        GameFlow gameFlow = new GameFlow(new AnimationRunner(gui), null,
                scoreTrackingListener);
        gameFlow.runLevels(levels);
    }
}
