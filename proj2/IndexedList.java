/**
 * Author: Sean Beckford
 * This combines the functionality of an ArrayList
 * with the efficiency of a HashMap.
 */
import java.util.*;

public class IndexedList<T> {
    private ArrayList<T> A = new ArrayList<>();
    private Map<T, Integer> M = new HashMap<>();

    // Appends item to list and hash
    public void add(T item) {
        // Check for duplicates
        if (!M.containsKey(item)) {
            int index = A.size();
            A.add(item);
            M.put(item, index);
        }
    }

    // Returns the item from the index (Using ArrayList)
    public T get(int index) {
        return A.get(index);
    }

    // Returns the size of the List
    public int size() { 
        return A.size(); 
    }
}