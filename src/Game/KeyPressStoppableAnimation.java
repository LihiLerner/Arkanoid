//Lihi Lerner 207808155
package Game;

import biuoop.DrawSurface;
import biuoop.KeyboardSensor;

/**
 * The type Key press stoppable animation.
 */
public class KeyPressStoppableAnimation implements Animation {
    //the keyboard of the animation
    private KeyboardSensor sensor;
    //the string that the user pressed
    private String key;
    //the animation of the level
    private Animation animation;
    //a boolean variable that sign if we have to stop the game
    private boolean stop;
    //a boolean variable that sign if the key already pressed
    private boolean isAlreadyPressed;
    /**
     * Instantiates a new Key press stoppable animation.
     *
     * @param sensor          the sensor
     * @param key             the key
     * @param animation       the animation
     */
    public KeyPressStoppableAnimation(KeyboardSensor sensor, String key,
                                      Animation animation) {
        this.sensor = sensor;
        this.key = key;
        this.animation = animation;
        this.stop = false;
        this.isAlreadyPressed = false;
    }

    @Override
    public void doOneFrame(DrawSurface d) {
        if (this.sensor.isPressed(this.key)) {
            this.stop = true;
            this.isAlreadyPressed = true;
        }
        this.animation.doOneFrame(d);
    }

    @Override
    public boolean shouldStop() {
        return this.stop;
    }
}
