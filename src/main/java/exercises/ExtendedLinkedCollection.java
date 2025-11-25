package exercises;

import edu.touro.mcon264.apps.collections.LinkedCollection;
import edu.touro.mcon264.support.LLNode;

public class ExtendedLinkedCollection<T> extends LinkedCollection<T> {
    /**
     * Returns a string representation of this collection in the format [element1, element2, ...]
     * Traverses the linked list from head to end using StringBuilder for efficiency.
     *
     * @return string representation of the collection
     */
    @Override
    public String toString() {
      //ТОDO: implement this method. Use StringBuider. Create Javadoc.
        StringBuilder sb = new StringBuilder("[");

        if (numElements == 0) {
            return "[]";
        }
        LLNode<T> current = head;
        while (current != null) {
            sb.append(current.getInfo());
            current = current.getLink();
            if (current != null) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Counts the number of times the target element appears in this collection.
     * Traverses the linked list and counts all occurrences using equals().
     *
     * @param target the element to count
     * @return the number of occurrences of target in the collection
     */
    public int count(T target) {
      //ТОDO: implement this method. Count the number of times target appears in the collection. Create Javadoc.
        int counter = 0;
        LLNode<T> current = head;

        while (current != null) {
            if (current.getInfo().equals(target)) {
                counter++;
            }
            current = current.getLink();
        }

        return counter;
    }

    /**
     * Removes all occurrences of the target element from this collection.
     * Repeatedly calls remove() while the element exists in the collection.
     *
     * @param target the element to remove all occurrences of
     */
    public int removeAll(T target) {
      //ТОDO: implement this method. Remove all occurrences of target from the collection and return the number of elements removed. Create Javadoc.
        int removed = 0;
        while (contains(target)) {
            remove(target);
            removed++;
        }
        return removed;
    }
}
