
package exceptions;

/**
 * ArrayProcessor provides array manipulation methods.
 *
 * This class demonstrates clean and defensive Java programming
 * by avoiding exceptions for normal loop control.
 *
 * @author Roshan Rokaya
 */
public class ArrayProcessor {

    /**
     * Gets the length of the given array.
     *
     * Returns 0 if the array is null.
     *
     * @param a the array for which the length is required
     * @return the length of the array, or 0 if the array is null
     */
    public int getArrayLength(Object[] a) {

        if (a == null) {
            return 0;
        }

        return a.length;
    }
}
