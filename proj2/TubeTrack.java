/**
 * Author: Sean Beckford
 * This is the main app class.
 */
import java.io.*;

public class TubeTrack {    
    public static void main(String[] args) {
        TTDriver driver = new TTDriver();
        // Parse CL arguments
        try {
            // Handle different argument format/lengths
            int prefix = 0;
            if (args[0].equals("-vnum") || args[0].equals("-vlab")) {
                prefix = 2;
            } else if (args[0].equals("-ew") || args[0].equals("-time") || args[0].equals("-path")) {
                prefix = 3;
            }
            // Load in all the data to start
            driver.loadData(args[prefix], args[prefix + 1]);
            // Parse commands
            if (args[0].equals("-vnum")) {
                driver.printIndex(args[1].replace("'", "")); // Strip the single quotations
            } else if (args[0].equals("-vlab")) {
                driver.printStation(Integer.parseInt(args[1]));
            } else if (args[0].equals("-ew")) {
                driver.printWeight(args[1], args[2]);
            } else if (args[0].equals("-time")) {
                driver.printTime(args[1], args[2]);
            } else if (args[0].equals("-path")) {
                driver.printPath(args[1], args[2]);
            } else {
                System.out.println("Invalid command.");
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