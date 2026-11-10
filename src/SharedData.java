import java.util.ArrayList;

/**
 * Class representing shared data that can be accessed and modified by multiple threads.
 */
public class SharedData {
    private ArrayList<Integer> array;
    private boolean[] winArray;
    private boolean flag;
    private final int b;

    /**
     * Constructor initializes the shared data with an integer array and a constant value for `b`.
     *
     * @param array the integer array representing the shared data
     * @param b       the constant value used in calculations or conditions
     */
    public SharedData(ArrayList<Integer> array, int b) {
        this.array = new ArrayList<>(array);
        this.b = b;
        this.winArray = new boolean[array.size()];
    }

    /**
     * Getter method for the `winArray` field.
     *
     * @return the boolean array representing win conditions or flags
     */
    public boolean[] getWinArray() { return winArray; }

    /**
     * Setter method for the `winArray` field.
     *
     * @param winArray the new boolean array to set
     */
    public void setWinArray(boolean[] winArray) { this.winArray = winArray; }

    /**
     * Getter method for the `array` field.
     *
     * @return the ArrayList<Integer> representing the shared data
     */
    public ArrayList<Integer> getArray() { return array; }

    /**
     * Getter method for the constant value of `b`.
     *
     * @return the value of `b`
     */
    public int getB() { return b; }

    /**
     * Getter method for the `flag` field.
     *
     * @return the current state of the `flag` field
     */
    public boolean getFlag() { return flag; }

    /**
     * Setter method for the `flag` field.
     *
     * @param flag the new value to set for the `flag` field
     */
    public void setFlag(boolean flag) { this.flag = flag; }
}
