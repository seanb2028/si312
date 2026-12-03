/**
 * Author: Sean Beckford
 * This uses the funcitonality of the indexed list
 * in order to create a directory to map name -> index and v.v.
 */
import java.util.*;

public class StationNameDirectory {
    private IndexedList<Station> I = new IndexedList<>();
    private Map<String, Integer> H = new HashMap<>();
    
    // Appends item to list and hash
    public void add(Station station) {
        // Check for duplicates
        if (!H.containsKey(station.getName())) {    
            int index = I.size();
            I.add(station);
            H.put(station.getName(), index);
        }
    }

    // Returns the index of the item (Using HashMap)
    public int getIndex(String stationName) throws InvalidArgumentException {
        Integer index = H.get(stationName);
        if (index != null) {
            return index;
        }
        throw new InvalidArgumentException("No vertex with name '" + stationName + "'");
    }

    // Returns the item from the index (Using ArrayList)
    public String getItem(int index) throws IndexOutOfBoundsException {
        try {
            return I.get(index).getName();
        } catch (IndexOutOfBoundsException e ) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
    }
}