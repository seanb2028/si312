/**
 * Author: Sean Beckford
 * This is the main driver class doing the orchestration.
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
    
    // Finds and prints the index corresponding to the station
    public void printIndex(String station) throws InvalidArgumentException {
        System.out.println(dir.getIndex(station));
    }

    // Finds and prints the station corresponding to the index
    public void printStation(int index) throws Exception { 
        System.out.println(dir.getStationName(index));
    }
    
    // Prints the edge weight from one station to another
    public void printWeight(String sta1, String sta2) throws InvalidArgumentException {
        double weight = graph.getEdge(dir.getIndex(sta1), dir.getIndex(sta2));
        if (weight != 0) {
            System.out.println(String.format("%.2f", weight));
        } else {
            System.out.println("no edge");
        }
    }

    // Prints the time to travel from one station to another (Using Dijkstra's)
    public void printTime(String sta1, String sta2) throws InvalidArgumentException {
        BookkeeperD B = runDijkstra(sta1, sta2);
        System.out.println(String.format("%.2f", B.distance[dir.getIndex(sta2)]));
    }

    // Prints the time and path, in sequence of stations, for the optimum route
    public void printPath(String sta1, String sta2) throws InvalidArgumentException {
        int startIdx = dir.getIndex(sta1);
        int destIdx = dir.getIndex(sta2);
        
        BookkeeperD B = runDijkstra(sta1, sta2);
        System.out.println(String.format("%.2f", B.distance[dir.getIndex(sta2)]));

        if (B.par[destIdx] == -1) {
            System.out.println("No path found.");
            return;
        }

        // Use a Stack to load in the elements into a LIFO structure to print out the path one by one
        Deque<String> routeStack = new ArrayDeque<>(); 
        int curr = destIdx;
        while (curr != startIdx) {
            routeStack.push(dir.getStationName(curr));
            curr = B.par[curr];
        }
        routeStack.push(dir.getStationName(startIdx));

        while (!routeStack.isEmpty()) {
            System.out.println(routeStack.pop());
        }
    }

    // Helper method to run the Dijkstra alg and get a BookkeeperD Obj back.
    private BookkeeperD runDijkstra(String sta1, String sta2) throws InvalidArgumentException {
        BookkeeperD B = new BookkeeperD(graph);
        Search.dijkstraV1(graph, dir.getIndex(sta1), B);
        return B;
    }
}