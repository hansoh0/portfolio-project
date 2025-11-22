package components.phantomqueue;

import components.standard.Standard;

/**
 * Secondary abstract class for {@code PhantomQueue}.
 *
 * Provides default implementations of secondary methods.
 *
 * @param <T>
 *            the type of elements stored in this queue
 *
 * @author Canyon Bishop | bishop.712
 */
public abstract class PhantomQueueSecondary<T>
        implements PhantomQueue<T>, Standard<PhantomQueue<T>> {

    /**
     * Default TTL value for elements.
     */
    protected static final int DEFAULT_TTL = 5;

    /**
     * Adds {@code e} with the default TTL.
     *
     * @param e
     *            the element to enqueue
     * @requires e != null
     * @ensures this = #this * [e with DEFAULT_TTL]
     */
    @Override
    public void enqueue(T e) {
        assert e != null : "Violation of: e is not null";

        this.enqueue(e, DEFAULT_TTL);
    }

    /**
     * Reports whether the queue is empty.
     *
     * @return true if no unexpired elements remain
     * @ensures isEmpty = (this.size() = 0)
     */
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    /**
     * Returns but does not remove the next unexpired element.
     *
     * @return the next unexpired element
     * @requires this.size() > 0
     * @ensures peek = the first unexpired element in this and this = #this
     */
    @Override
    public T peek() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        return this.front();
    }

    /**
     * Returns a string representation of the unexpired elements in the queu
     * from oldest to newest.
     *
     * @return string representation of queue elements
     * @ensures getQueue = "<e1, e2, ...>"
     */
    @Override
    public String getQueue() {
        StringBuilder result = new StringBuilder();
        result.append("<");

        // Creating a queue to hold elements while we operate
        PhantomQueue<T> tmp = this.newInstance();
        boolean first = true;

        int qSize = this.size();

        for (int i = 0; i < qSize; i++) {
            T element = this.front();
            int eTTL = this.frontTTL();
            this.dequeue();

            if (!first) {
                result.append(", ");
            }

            result.append(element.toString());
            first = false;
            tmp.enqueue(element, eTTL);
        }

        this.transferFrom(tmp);
        result.append(">");
        return result.toString();
    }

    /**
     * Returns a string representation of this queue.
     *
     * @return string representation of queue
     * @ensures toString() = getQueue()
     */
    @Override
    public String toString() {
        return this.getQueue();
    }

    /**
     * Reports whether queue is equal to {@code obj}.
     *
     * @param obj
     *            the object to compare to queue
     * @return true if the queues have the same elements in the same order
     * @ensures equals = (this.toString().equals(obj.toString()))
     */
    @Override
    public boolean equals(Object obj) {
        // Theres most definitely a better way to do this
        boolean ret = false;
        if (obj == this) {
            ret = true;
        } else if (obj instanceof PhantomQueue<?>) {
            // We can cast object as phantomqueue now for further checks
            PhantomQueue<?> objPhantom = (PhantomQueue<?>) obj;
            if (this.size() == objPhantom.size()
                    && this.toString().equals(objPhantom.toString())) {
                ret = true;
            }
        }
        return ret;
    }

    /**
     * Needed for PhantomQueue Kernel implementation to not error. Empty
     * implementation means it should use imported standard component.
     */
    @Override
    public void transferFrom(PhantomQueue<T> source) {
    }
}
