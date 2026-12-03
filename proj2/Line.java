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

    // Parses the individual line in the file (individual Line obj)
    public static Line parseLineData(String line) {
        String[] data = line.split("\t");
        try {
            return new Line(data[0], data[1], data[2]);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return null;
    }
}