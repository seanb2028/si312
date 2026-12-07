/**
 * Author: Sean Beckford
 * This is the class for the Station object.
 */

public class Station {
    private int index;
    private String name;
    private int osX, osY;
    private double latitude, longitude;
    private int[] zones;
    private String postcode;

    // Constructor for initializing a Station object with its respective data
    public Station(int index, String name, int osX, int osY, double latitude, double longitude, int[] zones, String postcode) {
        this.index = index;
        this.name = name;
        this.osX = osX;
        this.osY = osY;
        this.latitude = latitude;
        this.longitude = longitude;
        this.zones = zones;
        this.postcode = postcode;
    }

    // Getters
    public String getName() { return this.name; }
    public int getOsX() { return this.osX; }
    public int getOsY() { return this.osY; }

    // Parses the individual line in the file (individual Station obj)
    public static Station parseStationData(String line, int index) throws Exception {
        String[] data = line.split("\t");
        // Parse zone data
        String[] zonesTokens = data[5].split(",");
        int[] zones = new int[zonesTokens.length];
        for (int i = 0; i < zonesTokens.length - 1; i++) {
            zones[i] = Integer.parseInt(zonesTokens[i]);
        }
        return new Station(
            index,
            data[0], 
            Integer.parseInt(data[1]), 
            Integer.parseInt(data[2]), 
            Double.parseDouble(data[3]), 
            Double.parseDouble(data[4]), 
            zones, 
            data[6]
        );
    }
}