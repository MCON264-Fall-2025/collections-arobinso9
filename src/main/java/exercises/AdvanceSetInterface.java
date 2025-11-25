package exercises;

import edu.touro.mcon264.apps.collections.CollectionInterface;

/**
 *Advanced Set Interface that extends CollectionInterface with set operations.
 *  * A set is a collection that does not allow duplicate elements.
 *  *
 *  * @param <T> the type of elements in the set
 *
 */
public interface AdvanceSetInterface <T> extends CollectionInterface<T> {
/*
 Starter code the exercise 6
 Desig signatures for the following methods:
    union()
    intersection()
    difference()
 */

    /**
     * Returns a new set that is the union of this set and the other set.
     * The union contains all elements that are in either this set or the other set (or both).
     *
     * @param other the other set
     * @return a new set containing all elements from both sets
     */
    AdvanceSetInterface<T> union(AdvanceSetInterface<T> other);

    /**
     * Returns a new set that is the intersection of this set and the other set.
     * The intersection contains only elements that are in both sets.
     *
     * @param other the other set
     * @return a new set containing only elements present in both sets
     */
    AdvanceSetInterface<T> intersection(AdvanceSetInterface<T> other);

    /**
     * Returns a new set that is the difference of this set and the other set.
     * The difference contains elements that are in this set but NOT in the other set.
     *
     * @param other the other set
     * @return a new set containing elements in this set but not in the other set
     */
    AdvanceSetInterface<T> difference(AdvanceSetInterface<T> other);
}
