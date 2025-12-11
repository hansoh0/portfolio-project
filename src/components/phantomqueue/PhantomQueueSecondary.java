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

    @Override
    public void enqueue(T e) {
        assert e != null : "Violation of: e is not null";

        this.enqueue(e, DEFAULT_TTL);
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public T peek() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        return this.front();
    }

    @Override
    public String getQueue() {
        StringBuilder result = new StringBuilder();
        result.append("<");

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

            result.append("(").append(element.toString()).append(", ")
                    .append(eTTL).append(")");
            first = false;
            tmp.enqueue(element, eTTL);
        }

        this.transferFrom(tmp);
        result.append(">");
        return result.toString();
    }

    @Override
    public String toString() {
        return this.getQueue();
    }

    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj == this) {
            ret = true;
        } else if (obj instanceof PhantomQueue<?>) {
            PhantomQueue<?> objPhantom = (PhantomQueue<?>) obj;
            if (this.size() == objPhantom.size()
                    && this.toString().equals(objPhantom.toString())) {
                ret = this.hashCode() == objPhantom.hashCode();
            }
        }
        return ret;
    }

    @Override
    public int hashCode() {
        int ret = 1;
        PhantomQueue<T> tmp = this.newInstance();

        while (this.size() > 0) {
            int ttl = this.frontTTL();
            T element = this.dequeue();
            ret = 31 * ret + element.hashCode();
            ret = 31 * ret + ttl;
            tmp.enqueue(element, ttl);
        }
        this.transferFrom(tmp);
        return ret;
    }
}
