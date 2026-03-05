/**
 * Counter class.
 */
public class Counter {

    private int counter;

    /**
     * constructor.
     */
    public Counter() {
        counter = 0;
    }

    /**
     * increase.
     * @param number
     */
    public void increase(int number) {
        counter += number;
    }

    /**
     * decrease.
     * @param number
     */
    public void decrease(int number) {
        counter -= number;
    }
    /**
     * return the counter.
     * @return return counter;
     */
    public int getValue() {
        return counter;
    }
}
