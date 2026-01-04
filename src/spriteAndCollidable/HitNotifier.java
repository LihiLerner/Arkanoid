//Lihi Lerner 207808155
package spriteAndCollidable;

/**
 * an interface that defines method that every object that define as hit
 * notifier has to implement.
 */
public interface HitNotifier {
    /**
     * @param hl a hit listener.
     * @Method Add hl as a listener to hit events.
     */
    void addHitListener(HitListener hl);

    /**
     * @param hl a hit listener.
     * @Method Remove hl from the list of listeners to hit events.
     */
    void removeHitListener(HitListener hl);
}
