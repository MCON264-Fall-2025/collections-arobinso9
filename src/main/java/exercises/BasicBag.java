package exercises;

import edu.touro.mcon264.apps.collections.ArrayCollection;
import edu.touro.mcon264.apps.collections.BagInterface;

public class BasicBag<T> extends ArrayCollection<T> implements BagInterface<T> {
    /**
     * If this bag is not empty, removes and returns a random element of the bag;
     * otherwise returns null.
     *
     * @return a random element from the bag, or null if bag is empty
     */
    @Override
    public T grab() {
        if (isEmpty()) {
            return null;
        }

        int randomIndex = (int)(Math.random() * numElements);
        T grabbed = elements[randomIndex];
        remove(grabbed);
        return grabbed;
    }

    /**
     * Returns a count of all elements e in this collection such that
     * e.equals(target).
     *
     * @param target the element to count
     * @return the number of occurrences of target
     */
    @Override
    public int count(T target) {
        int counter = 0;
        for (int i = 0; i < numElements; i++) {
            if (elements[i].equals(target)) {
                counter++;
            }
        }
        return counter;
    }

    /**
     * Removes all elements e from this collection such that e.equals(target)
     * and returns the number of elements removed.
     *
     * @param target the element to remove
     * @return the number of elements removed
     */
    @Override
    public int removeAll(T target) {
        int removed = 0;

        while (contains(target)) {
            remove(target);
            removed++;
        }

        return removed;
    }

    /**
     * Empties this bag so that it contains zero elements.
     */
    @Override
    public void clear() {
        for (int i = 0; i < numElements; i++) {
            elements[i] = null;
        }
        numElements = 0;
    }

    // TODO: implement the methods in the BagInterface using an array as the underlying data structure
    // consider extending ArrayCollection<T>
    // put in the JavaDoc comments as specified in the BagInterface.
    // Which SOLID principles is being applied here?
/**
 * SOLID PRINCIPLES APPLIED:
 *
 * 1. SINGLE RESPONSIBILITY PRINCIPLE (SRP)
 *    - BasicBag has one responsibility: implement bag-specific operations
 *    - Array storage and basic collection operations are delegated to ArrayCollection
 *
 * 2. OPEN/CLOSED PRINCIPLE (OCP)
 *    - BasicBag extends ArrayCollection without modifying its code
 *    - New functionality is added through inheritance and method implementation
 *
 * 3. LISKOV SUBSTITUTION PRINCIPLE (LSP)
 *    - BasicBag can be used anywhere ArrayCollection or BagInterface is expected
 *    - It properly fulfills the contract of both parent class and interface
 *
 * 4. INTERFACE SEGREGATION PRINCIPLE (ISP)
 *    - BagInterface defines only bag-specific methods (grab, count, removeAll, clear)
 *    - Clients only depend on the methods they need, not unnecessary ones
 *
 * 5. DEPENDENCY INVERSION PRINCIPLE (DIP)
 *    - BasicBag depends on abstractions (ArrayCollection, BagInterface)
 *    - Not on concrete implementations of low-level details
 *    - Uses inherited protected methods like elements[], numElements
 */

}
