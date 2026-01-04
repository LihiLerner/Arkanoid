//Lihi Lerner 207808155
package Game;

/**
 * a counter that can increase, decrease and return its value.
 */
public class Counter {
    //the current value of the counter
    private int count;

    /**
     * @param count the value of the counter that we want to set
     * @Method definite the count to the value of the counter.
     */
    public Counter(int count) {
        this.count = count;
    }

    /**
     * @param number the num that we want to add to the value of the counter.
     * @Method add number to current count.
     */
    public void increase(int number) {
        this.count = this.count + number;
    }

    /**
     * @param number the num that we want to subscribe from the counter.
     * @Method subtract number from current count.
     */
    public void decrease(int number) {
        this.count = this.count - number;
    }

    /**
     * @return the count of the counter.
     * @Method get the value of the counter.
     */
    public int getValue() {
        return this.count;
    }
}
