package exceptions;

/**
 * ArrayProcessor provides array manipulation methods.
 *
 * Refactored getArrayLength from exception-driven loop termination to a clean
 * null check and direct array length lookup.
 *
 * @author mdixon
 */
public class ArrayProcessor {

    /**
     * Gets the length of the given array.
     *
     * @param a the array for which the length is required.
     * @return the length of the array, or 0 if array is null.
     */
    public int getArrayLength(Object[] a) {
        if (a == null) {
            return 0;
        }
        return a.length;
    }
}