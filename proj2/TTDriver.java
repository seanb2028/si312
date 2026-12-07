/**
 * Author: Sean Beckford
 * This is the main driver class doing the heavy lifting.
 */
import java.util.*;
import java.io.*;

public class TTDriver {
    private StationDirectory dir = new StationDirectory();
    private ArrayList<Line> lines = new ArrayList<>();
    private Graph graph = new AdjacencyListGraph();
    private DataSetup data = new DataSetup(dir, lines, graph);

    public void loadData(String stationsFile, String linesFile) throws Exception {
        data.loadAll(stationsFile, linesFile);
    }

    public void printWeight(String sta1, String sta2) throws InvalidArgumentException {
        double weight = graph.getEdge(dir.getIndex(sta1), dir.getIndex(sta2));
        if (weight != 0) {
            System.out.println(String.format("%.2f", weight));
        } else {
            System.out.println("no edge");
        }
    }
    
    // Finds and prints the index corresponding to the station
    public void printIndex(String station) throws InvalidArgumentException {
        System.out.println(dir.getIndex(station));
    }

    // Finds and prints the station corresponding to the index
    public void printStation(int index) throws IndexOutOfBoundsException { 
        System.out.println(dir.getStationName(index));
    }
}