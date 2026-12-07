/**
 * Author: Sean Beckford
 * This class sets up all of the important data.
 */
import java.util.*;
import java.io.*;
import static java.lang.Math.*;

public class DataSetup {
    private StationDirectory dir = new StationDirectory();
    private ArrayList<Line> lines = new ArrayList<>();
    private Graph graph = new AdjacencyListGraph();

    public DataSetup(StationDirectory dir, ArrayList<Line> lines, Graph graph) {
        this.dir = dir;
        this.lines = lines;
        this.graph = graph;
    }

    // Sets up Directory of Stations, List of Lines, and the Station Graph
    public void loadAll(String stationsFile, String linesFile) throws Exception {
        loadStationData(stationsFile);
        loadLineData(linesFile);
    }

    // Reads and adds the Stations in the file to our Station List
    private void loadStationData(String filename) throws Exception {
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
                graph.addVertex(index);
                index++;
            }
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Could not find the file '" + filename + "'.");
        }
    }

    // Reads and adds the Lines in the file to our Line List
    private void loadLineData(String filename) throws Exception {
        try (Scanner sc = new Scanner(new File(filename))) {
            boolean headerRead = false;
            while (sc.hasNextLine()) {
                // Skip the header
                if (!headerRead) {
                    sc.nextLine();
                    headerRead = true;
                    continue;
                }
                // Gets the current line and adds it to the Graph edges and Line List
                Line currentLine = Line.parseLineData(sc.nextLine());
                addGraphEdges(currentLine);
                lines.add(currentLine);
            }
        } catch (FileNotFoundException f) {
            throw new FileNotFoundException("Could not find the file '" + filename + "'.");
        }
    }

    // Adds the graph edges from the Line object (undirected graph)
    private void addGraphEdges(Line line) throws InvalidArgumentException {
        int fromStationIdx = dir.getIndex(line.getFromStation());
        int toStationIdx = dir.getIndex(line.getToStation());
        Station sta1 = dir.getStation(fromStationIdx);
        Station sta2 = dir.getStation(toStationIdx);
        double weight = calculateWeight(sta1, sta2);
        graph.addEdge(fromStationIdx, toStationIdx, weight);
        graph.addEdge(toStationIdx, fromStationIdx, weight);
    }

    // Calculates the weight from two edges based on the coordinate-distance formula
    private double calculateWeight(Station sta1, Station sta2) {
        return 0.943 * (calculateDist(sta1.getOsX(), sta2.getOsX(), sta1.getOsY(), sta2.getOsY())) + 0.815 + 17.0 / 60.0;
    }

    // Calculates the distance between two coordinates
    private double calculateDist(double x1, double x2, double y1, double y2) {
        return sqrt(pow((x1 - x2) / 1000, 2) + pow((y1 - y2) / 1000, 2)); // Coonvert m to km
    }
}