/**
 * Author: Sean Beckford
 * This is the Exception class for if an stationName/index is not found.
 */

public class InvalidArgumentException extends Exception {
    public InvalidArgumentException(String message) {
        super(message);
    }
}