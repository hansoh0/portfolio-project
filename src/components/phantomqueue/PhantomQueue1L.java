package components.phantomqueue;

import components.queue.Queue;
import components.queue.Queue1L;

/**
 * {@code PhantomQueue} represented as a {@code Queue} of element, TTL pairs.
 *
 * @param <T>
 *            type of {@code PhantomQueue} entries
 * @mathdefintions <pre>
 *
 * IS_VALID_TTL_PAIR(
 *  P: pair of (T, integer)
 *  ) : boolean is
 *  p is not null and p.element is not null and p.ttl > 0
 *
 * IS_VALID_PHANTOM_QUEUE(
 *  q: queue of pairs of (T, integer)
 *  ) : boolean is
 *  for all p: pair of (T, integer)
 *      (if p is in q then IS_VALID_TTL_PAIR(p))
 *
 * QUEUE_ENTRIES(
 *  q: queue of pairs of (T, integer)
 *  ) : finite multiset of (T, integer) is
 *  the multiset of pairs {p: pair of (T, integer) | p is in q}
 *
 * </pre>
 * @convention <pre>
 *
 * IS_VALID_PHANTOM_QUEUE($this.rep) and
 * for all i, j: integer
 *      where (0 <= i < j < |$this.rep|)
 *          (the pair at position i in $this.rep was inserted before
 *          the pair of poisition j in $this.rep)
 *
 * </pre>
 * @correspondence <pre>
 *
 * this = QUEUE_ENTRIES($this.rep)
 *
 * </pre>
 *
 * @author Canyon Bishop | bishop.712
 */
public class PhantomQueue1L<T> extends PhantomQueueSecondary<T> {

    /**
     * Class to hold Element/TTL pairs and helper methods.
     *
     * @param <T>
     *            the type of elements stored in the pair
     *
     */
    private static final class Pair<T> {
        /**
         * The element stored in the pair.
         */
        private final T element;

        /**
         * The time-to-live value for the element in the pair.
         */
        private int ttl;

        /**
         * Creates a new element/ttl pair.
         *
         * @param element
         *            the element to store
         * @param ttl
         *            the related time-to-live value
         * @requires element != null and ttl >= 0
         */
        private Pair(T element, int ttl) {
            this.element = element;
            this.ttl = ttl;
        }

        /**
         * Returns the element stored in a specified pair.
         *
         * @return the element stored in this pair
         * @ensures getElement = this.element
         */
        private T getElement() {
            return this.element;
        }

        /**
         * Returns the current time-to-live value for this pair.
         *
         * @return the ttl stored in this pair
         * @ensures getTTL = this.ttl
         */
        private int getTTL() {
            return this.ttl;
        }

        /**
         * Decrements the time-to-live value by 1.
         *
         * @ensures this.ttl = #this.ttl - 1
         */
        private void decrementTTL() {
            this.ttl--;
        }

        /**
         * Repoerts if this pair has expired, ttl <= 0.
         *
         * @return true if this pair has expired, false if not
         * @ensures isExpired = this.ttl <= 0
         */
        private boolean isExpired() {
            return this.ttl <= 0;
        }

    }

    /**
     * The representation of this PhantomQueue as a queue of element/ttl pairs.
     */
    private Queue<Pair<T>> rep;

    /**
     * Default constructor.
     */
    public PhantomQueue1L() {
        this.rep = new Queue1L<Pair<T>>();
    }

    /**
     * Default constructor for standard.
     *
     * @param n
     */
    public PhantomQueue1L(int n) {
        this();
    }

    /**
     * Constructor using PhantomQueue.
     *
     * @param model
     *            PhantomQueue object to model from
     */
    public PhantomQueue1L(PhantomQueue<T> model) {
        this();
        PhantomQueue<T> tmp = new PhantomQueue1L<T>();
        int size = model.size();

        for (int i = 0; i < size; i++) {
            T element = model.dequeue();
            int ttl = model.frontTTL();
            this.enqueue(element, ttl);
            tmp.enqueue(element, ttl);
        }
        // Restore model
        while (tmp.size() > 0) {
            T element = tmp.dequeue();
            int ttl = tmp.frontTTL();
            model.enqueue(element, ttl);
        }
    }

    /**
     * Creates new instance of PhantomQueue. (Compatability)
     */
    // This implementation is here because it would fix this error:
    //      The type PhantomQueue1L<T> must implement the inherited abstract
    //      method Standard<PhantomQueue<T>>.newInstance()
    @Override
    public PhantomQueue<T> newInstance() {
        return new PhantomQueue1L<T>();
    }

    /**
     * Enqueues an element with a specified time-to-live value.
     *
     * @param element
     *            the element to enqueue
     * @param ttl
     *            the time-to-live value
     * @requires element != null and ttl >= 0
     * @ensures if ttl > 0 then this = #this * [(element, ttl)]
     */
    @Override
    public void enqueue(T element, int ttl) {
        assert element != null : "Violation of: element is not null";
        assert ttl >= 0 : "Violation of: ttl >= 0";

        // Enqueue if TTL is positive
        if (ttl > 0) {
            this.rep.enqueue(new Pair<T>(element, ttl));
        }
    }

    /**
     * Dequeues and returns the front element.
     *
     * @return the front element
     * @requires this.size() > 0
     * @ensures #this = [dequeue] * this
     */
    @Override
    public T dequeue() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        // Remove and return next element
        return this.rep.dequeue().getElement();
    }

    /**
     *
     */
    @Override
    public void tick() {
        int startSize = this.rep.length();

        // Decrement all TTL and remove those with TTL <= 0
        for (int i = 0; i < startSize; i++) {
            Pair<T> ghostPair = this.rep.dequeue();
            ghostPair.decrementTTL();

            // Readd unexired pairs
            if (!ghostPair.isExpired()) {
                this.rep.enqueue(ghostPair);
            }
        }
    }

    /**
     * Reports the number of unexpired elements in this queue.
     *
     * @return the number of unexpired elements
     * @ensures size = |this|
     */
    @Override
    public int size() {
        return this.rep.length();
    }

    /**
     * Removes all elements from this queue.
     *
     * @ensures this is empty
     */
    @Override
    public void clear() {
        this.rep.clear();
    }

    /**
     * Returns the front element of the queue without removing it.
     *
     * @return the front element
     * @requires this.size() > 0
     * @ensures front = first element in this and this = #this
     */
    @Override
    public T front() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        return this.rep.front().getElement();
    }

    /**
     * Returns the front element TTL value without removing it.
     *
     * @return the TTL value of the front element
     * @requires this.size() > 0
     * @ensures frontTTL = TTL of the first unexpired element in this and this =
     *          #this
     */
    @Override
    public int frontTTL() {
        assert this.size() > 0 : "Violation of: this.size() > 0";

        return this.rep.front().getTTL();
    }

    /**
     * Creates a new representation with copies of all element/ttl pairs in
     * queue.
     *
     * @return newRep new queue containing copies of all pairs in this.rep
     * @ensures newRep is not null and for every pair in this.rep, there is a
     *          copy of it in newRep with the same element and TTL value.
     */
    private Queue<Pair<T>> createNewRep() {
        Queue<Pair<T>> newRep = new Queue1L<Pair<T>>();
        Queue<Pair<T>> tmp = new Queue1L<Pair<T>>();
        while (this.rep.length() > 0) {
            Pair<T> ghostPair = this.rep.dequeue();
            newRep.enqueue(
                    new Pair<T>(ghostPair.getElement(), ghostPair.getTTL()));
            tmp.enqueue(ghostPair);

        }
        this.rep.transferFrom(tmp);
        return newRep;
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
