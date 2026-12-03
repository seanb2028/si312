/**
 * Author: Sean Beckford
 * This is the main driver class doing the heavy lifting.
 */
import java.util.*;
import java.io.*;

public class TTDriver {
    private StationNameDirectory dir = new StationNameDirectory();
    private ArrayList<Line> lines = new ArrayList<>();

    // Reads and adds the Stations in the file to our Station List
    public void readStationData(String filename) throws Exception {
        try (Scanner sc = new Scanner(new File(filename))) {
            int index = 0;
            boolean headerRead = false;
            while (sc.hasNextLine()) {
                // Skip the header
                if (!headerRead) {
                    sc.nextLine();
                    headerRead = true;
                    continue;
                }
                dir.add(Station.parseStationData(sc.nextLine(), index));
                index++;
            }
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Could not find the file '" + filename + "'.");
        }
    }

    // Reads and adds the Lines in the file to our Line List
    public void readLineData(String filename) {
        try (Scanner sc = new Scanner(new File(filename))) {
            boolean headerRead = false;
            while (sc.hasNextLine()) {
                // Skip the header
                if (!headerRead) {
                    sc.nextLine();
                    headerRead = true;
                    continue;
                }
                lines.add(Line.parseLineData(sc.nextLine()));
            }
        } catch (FileNotFoundException f) {
            System.err.println("Could not find the file '" + filename + "'.");
        }
    }
    
    // Finds and prints the index corresponding to the station
    public void printIndex(String station) throws InvalidArgumentException {
        System.out.println(dir.getIndex(station));
    }

    // Finds and prints the station corresponding to the index
    public void printStation(int index) throws InvalidArgumentException { 
        System.out.println(dir.getItem(index));
    }
}