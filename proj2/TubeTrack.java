import java.io.FileNotFoundException;

/**
 * Author: Sean Beckford
 * This is the main app class.
 */

public class TubeTrack {    
    public static void main(String[] args) {
        TTDriver driver = new TTDriver();
        // Parse CL arguments
        try {
            // Read files first and load Station/Line lists
            driver.readStationData(args[2]);
            driver.readLineData(args[3]);
            // Parse commands
            if (args[0].equals("-vnum")) {
                driver.printIndex(args[1].replace("'", "")); // Strip the single quotations
            } else if (args[0].equals("-vlab")) {
                driver.printStation(Integer.parseInt(args[1]));
            }
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
        } catch (InvalidArgumentException e) {
            System.err.print(e.getMessage());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}