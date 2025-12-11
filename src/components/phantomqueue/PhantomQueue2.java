package components.phantomqueue;

import java.util.ArrayList;

/**
 * {@code PhantomQueue} represented as ArrayLists.
 *
 * Simple reference implementation for testing purposes.
 *
 * @param <T>
 *            type of {@code PhantomQueue} entries
 *
 * @author Canyon Bishop | bishop.712
 */
public class PhantomQueue2<T> extends PhantomQueueSecondary<T> {

    /**
     * Elements in the queue.
     */
    private ArrayList<T> elements;

    /**
     * Corresponding TTL values.
     */
    private ArrayList<Integer> ttls;

    /**
     * Default constructor.
     */
    public PhantomQueue2() {
        this.elements = new ArrayList<T>();
        this.ttls = new ArrayList<Integer>();
    }

    @Override
    public PhantomQueue<T> newInstance() {
        return new PhantomQueue2<T>();
    }

    @Override
    public void enqueue(T element, int ttl) {
        assert element != null : "Violation of: element is not null";
        assert ttl >= 0 : "Violation of: ttl >= 0";

        if (ttl > 0) {
            this.elements.add(element);
            this.ttls.add(ttl);
        }
    }

    @Override
    public T dequeue() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        this.ttls.remove(0);
        return this.elements.remove(0);
    }

    @Override
    public void tick() {
        for (int i = this.ttls.size() - 1; i >= 0; i--) {
            int newTTL = this.ttls.get(i) - 1;

            if (newTTL <= 0) {
                this.elements.remove(i);
                this.ttls.remove(i);
            } else {
                this.ttls.set(i, newTTL);
            }
        }
    }

    @Override
    public int size() {
        return this.elements.size();
    }

    @Override
    public void clear() {
        this.elements.clear();
        this.ttls.clear();
    }

    @Override
    public T front() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        return this.elements.get(0);
    }

    @Override
    public int frontTTL() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        return this.ttls.get(0);
    }

    @Override
    public void transferFrom(PhantomQueue<T> source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";

        this.clear();

        while (source.size() > 0) {
            int ttl = source.frontTTL();
            T element = source.dequeue();
            this.enqueue(element, ttl);
        }
    }
}
