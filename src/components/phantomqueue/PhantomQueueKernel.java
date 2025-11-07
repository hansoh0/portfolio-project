package components.phantomqueue;

/**
 * Kernel interface for {@code PhantomQueue}.
 *
 * @param <T>
 *            the type of elements stored in this queue
 *
 * @convention for all elements in this, ttl > 0
 * @correspondence this = sequence of unexpired (element, ttl) pairs, ttl > 0
 *
 * @author Canyon Bishop | Bishop.712
 *
 */
public interface PhantomQueueKernel<T> {

    /**
     * Adds {@code e} with a specified time-to-live counter {@code ttl}.
     *
     * @param e
     *            the element to enqueue
     * @param ttl
     *            the time-to-live value
     * @requires e != null and ttl >= 0
     * @ensures this = #this * [e with ttl]
     */
    void enqueue(T e, int ttl);

    /**
     * Removes and returns the oldest unexpired element in the queue.
     *
     * @return the oldest unexpired element
     * @requires this.size() > 0
     * @ensures #this = [dequeue] * this
     */
    T dequeue();

    /**
     * Decrements the TTL of all elements and removes those that have expired.
     *
     * @ensures all elements have TTL decreased by 1 and expired elements
     *          removed
     */
    void tick();

    /**
     * Reports the number of unexpired elements in the queue.
     *
     * @return number of unexpired elements
     */
    int size();

    /**
     * Clears all elements from the queue.
     *
     * @ensures this = empty_queue
     */
    void clear();

    /**
     * Creates a new instance of the same type.
     *
     * @return new instance of this
     * @ensures newInstance is empty and of the same type
     */
    PhantomQueue<T> newInstance();

    /**
     * Returns the front element of the queue without removing it or affecting
     * TTL.
     *
     * @return the front element
     * @requires this.size() > 0
     * @ensures front = first element in this and this = #this
     */
    T front();

    /**
     * Returns the TTL of the front element.
     *
     * @return TTL value of the front element
     * @requires this.size() > 0
     * @ensures frontTTL = TTL of the first element in this and this = #this
     */
    int frontTTL();

    /**
     * Trasfers all elements from source to this queue preserving TTL.
     *
     * @param source
     *            is the source queue
     * @updates this, source
     * @requires source != this
     * @ensures this = #this * #source and source is empty
     */
    void transferFrom(PhantomQueue<T> source);

}
