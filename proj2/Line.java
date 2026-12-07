/**
 * Author: Sean Beckford
 * This is the class for the Line object.
 */

public class Line {
    private String lineName, fromStation, toStation;
    
    public Line(String lineName, String fromStation, String toStation) {
        this.lineName = lineName;
        this.fromStation = fromStation;
        this.toStation = toStation;    
    }

    // Getters
    public String getFromStation() { return fromStation; }
    public String getToStation() { return toStation; }

    // Parses the individual line in the file (individual Line obj)
    public static Line parseLineData(String line) throws Exception {
        String[] data = line.split("\t");
        return new Line(data[0], data[1], data[2]);
    }
}