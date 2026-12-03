/**
 * Author: Sean Beckford
 * This class is a variant of the original Msg class and adds countdown functionality.
 */

public class CountdownMsg extends RepeatingMsg {
    private int countdown;
    
    public CountdownMsg(int time, String event, int interval, int countdown, String message, int lineNumber) {
        super(time, event, interval, message, lineNumber);
        this.countdown = countdown;
    }

    public int getCountdown() { return countdown; }

    // Our new modified toString to fit the format
    @Override
    public String toString() {
        return "[" + countdown + " : " + this.getMessage() + "]";
    }

    // This serves as the bridge method to add a modified CountdownMsg to the queue
    @Override 
    public Msg getNext() {
        if (this.countdown == 1) {
            return null;
        }

        return new CountdownMsg(
            this.getTime() + this.getInterval(),
            this.getEvent(),
            this.getInterval(),
            this.countdown - 1, // To keep track of where we are in the countdown when we readd another CountdownMsg object
            this.getMessage(),
            this.getLineNumber()
        );
    }
}