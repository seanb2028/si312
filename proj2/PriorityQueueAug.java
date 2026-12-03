/**
 * A generic interface for a (min) Priority Queue data structure.
 * This interface makes no assumptions on type T.  Instead, the
 * it is expected that class that implements this interface will
 * have its constructor require a Comprator<T> object.
 */
public interface PriorityQueueAug<T> {
  /**
   * Returns the number of elements currently in the queue.
   */
  public int size();

  /**
   * Inserts the specified element into the queue.
   */
  public void enqueue(T s);

  /**
   * Retrieves, but does not remove, the lowest priority
   * element in the queue.
   */
  public T peek();

  /**
   * Retrieves and removes the lowest priority element
   * from the queue.
   */
  public T dequeue();
  
  /**
   * Notification that the priority of value has decreased
   */
  public void decreasePriority(T value);
}
