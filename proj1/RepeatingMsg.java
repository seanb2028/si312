/**
 * Author: Sean Beckford
 * This class is a variant of the original Msg class and adds repeating functionality.
 */

public class RepeatingMsg extends Msg {
    private int interval;
    
    public RepeatingMsg(int time, String event, int interval, String message, int lineNumber) {
        super(time, event, message, lineNumber);
        this.interval = interval;
    }

    // Returns the interval of how often the message repeats
    public int getInterval() { return interval; }

    // This serves as the bridge method to add a modified RepeatingMsg to the queue
    @Override
    public Msg getNext() {
        return new RepeatingMsg(
            this.getTime() + this.interval, // The next time the message should be sent out
            this.getEvent(),
            this.interval,
            this.getMessage(),
            this.getLineNumber()
        );
    }
}