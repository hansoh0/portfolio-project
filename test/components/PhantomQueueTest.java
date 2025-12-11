package components;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.phantomqueue.PhantomQueue;

/**
 * Abstract test class for PhantomQueue implementations.
 *
 * @author Canyon Bishop | bishop.712
 */
public abstract class PhantomQueueTest {

    /**
     * Invokes the appropriate {@code PhantomQueue} constructor for the
     * implementation under test and returns the result.
     *
     * @return the new phantomqueue
     * @ensures constructorTest = <(<>,<>)>
     */
    protected abstract PhantomQueue<String> constructorTest();

    /**
     * Invokes the appropriate {@code PhantomQueue} constructor for the
     * reference implementation and returns the result.
     *
     * @return the new phantomqueue
     * @ensures constructorRef = <(<>,<>)>
     */
    protected abstract PhantomQueue<String> constructorRef();

    /**
     * Creates and returns a {@code PhantomQueue<String>} with given pairs.
     *
     * @param args
     *            pair of (element, TTL)
     * @return the built queue
     * @requires args.length % 2 == 0
     * @ensures queue contains elements with corresponding TTLs
     */
    protected final PhantomQueue<String> createFromArgsTest(Object... args) {
        PhantomQueue<String> queue = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            String element = (String) args[i];
            int ttl = (Integer) args[i + 1];
            queue.enqueue(element, ttl);
        }
        return queue;
    }

    /**
     * Creates and returns a {@code PhantomQueue} with given pairs using utils
     * referenxe.
     *
     * @param args
     *            pair of (element, TTL)
     * @return the built queue
     * @requires args.length % 2 = 0
     * @ensures queue contains elements with their corresponding TTLs
     */
    protected final PhantomQueue<String> createFromArgsRef(Object... args) {
        PhantomQueue<String> queue = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            String element = (String) args[i];
            int ttl = (Integer) args[i + 1];
            queue.enqueue(element, ttl);
        }
        return queue;
    }

    /**
     * ------------ Constructor tests ------------.
     */

    @Test
    public final void testConstructorEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        assertEquals(ref.size(), test.size());
        assertEquals(0, test.size());
    }

    /**
     * ------------ enqueue(T, int) tests ------------.
     */

    @Test
    public final void testEnqueueOne() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        ref.enqueue("1", 3);

        assertEquals(ref.size(), test.size());
        assertEquals(ref.front(), test.front());
        assertEquals(ref.frontTTL(), test.frontTTL());
    }

    @Test
    public final void testEnqueueMultiple() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 5);
        test.enqueue("2", 3);
        test.enqueue("3", 2);

        ref.enqueue("1", 5);
        ref.enqueue("2", 3);
        ref.enqueue("3", 2);

        assertEquals(ref.size(), test.size());
        assertEquals(ref.toString(), test.toString());
    }

    @Test
    public final void testEnqueueZeroTTL() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 0);
        ref.enqueue("1", 0);

        assertEquals(ref.size(), test.size());
        assertEquals(0, test.size());
    }

    @Test
    public final void testEnqueueWithDefaultTTL() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1");
        ref.enqueue("1");

        assertEquals(ref.size(), test.size());
        assertEquals(ref.front(), test.front());
        assertEquals(5, test.frontTTL());
    }

    /**
     * ------------ dequeue() tests ------------.
     */

    @Test
    public final void testDequeueOne() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        ref.enqueue("1", 3);

        String testResult = test.dequeue();
        String refResult = ref.dequeue();

        assertEquals(refResult, testResult);
        assertEquals(ref.size(), test.size());
    }

    @Test
    public final void testDequeueMultiple() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 5);
        test.enqueue("2", 3);
        test.enqueue("3", 2);

        ref.enqueue("1", 5);
        ref.enqueue("2", 3);
        ref.enqueue("3", 2);

        assertEquals(ref.dequeue(), test.dequeue());
        assertEquals(ref.dequeue(), test.dequeue());
        assertEquals(ref.size(), test.size());
        assertEquals(1, test.size());
    }

    @Test
    public final void testDequeueToEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        ref.enqueue("1", 3);

        test.dequeue();
        ref.dequeue();

        assertEquals(ref.size(), test.size());
        assertTrue(test.isEmpty());
    }

    /**
     * ------------ tick() tests ------------.
     */

    @Test
    public final void testTickDecrementsTTL() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        ref.enqueue("1", 3);

        test.tick();
        ref.tick();

        assertEquals(ref.frontTTL(), test.frontTTL());
        assertEquals(2, test.frontTTL());
    }

    @Test
    public final void testTickRemovesExpiredElements() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 1);
        ref.enqueue("1", 1);

        test.tick();
        ref.tick();

        assertEquals(ref.size(), test.size());
        assertTrue(test.isEmpty());
    }

    @Test
    public final void testTickMultipleElements() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        test.enqueue("2", 1);
        test.enqueue("3", 2);

        ref.enqueue("1", 3);
        ref.enqueue("2", 1);
        ref.enqueue("3", 2);

        test.tick();
        ref.tick();

        assertEquals(ref.size(), test.size());
        assertEquals(2, test.size());
        assertEquals(ref.front(), test.front());
    }

    @Test
    public final void testTickOnEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.tick();
        ref.tick();

        assertEquals(ref.size(), test.size());
        assertEquals(0, test.size());
    }

    @Test
    public final void testTickFullQueueExpired() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "2", 1, "3",
                1);
        test.tick();
        assertTrue(test.isEmpty());
    }

    /**
     * ------------ size() tests ------------.
     */

    @Test
    public final void testSizeEmpty() {
        PhantomQueue<String> test = this.constructorTest();

        assertEquals(0, test.size());
    }

    @Test
    public final void testSizeAfterEnqueue() {
        PhantomQueue<String> test = this.constructorTest();

        test.enqueue("1", 3);
        test.enqueue("2", 2);

        assertEquals(2, test.size());
    }

    @Test
    public final void testSizeAfterDequeue() {
        PhantomQueue<String> test = this.constructorTest();

        test.enqueue("1", 3);
        test.enqueue("2", 2);
        test.dequeue();

        assertEquals(1, test.size());
    }

    /**
     * ------------ clear() tests ------------.
     */

    @Test
    public final void testClearEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.clear();
        ref.clear();

        assertEquals(ref.size(), test.size());
        assertTrue(test.isEmpty());
    }

    @Test
    public final void testClearNonEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        test.enqueue("2", 2);
        ref.enqueue("1", 3);
        ref.enqueue("2", 2);

        test.clear();
        ref.clear();

        assertEquals(ref.size(), test.size());
        assertTrue(test.isEmpty());
    }

    /**
     * ------------ front() tests ------------.
     */

    @Test
    public final void testFrontOne() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        ref.enqueue("1", 3);

        assertEquals(ref.front(), test.front());
        assertEquals("1", test.front());
    }

    @Test
    public final void testFrontDoesNotRemove() {
        PhantomQueue<String> test = this.constructorTest();

        test.enqueue("1", 3);
        test.front();

        assertEquals(1, test.size());
        assertEquals("1", test.front());
    }

    /**
     * ------------ frontTTL() tests ------------.
     */

    @Test
    public final void testFrontTTL() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 7);
        ref.enqueue("1", 7);

        assertEquals(ref.frontTTL(), test.frontTTL());
        assertEquals(7, test.frontTTL());
    }

    @Test
    public final void testFrontTTLDoesNotRemove() {
        PhantomQueue<String> test = this.constructorTest();

        test.enqueue("1", 5);
        test.frontTTL();

        assertEquals(1, test.size());
    }

    /**
     * ------------ isEmpty() tests ------------.
     */

    @Test
    public final void testIsEmptyTrue() {
        PhantomQueue<String> test = this.constructorTest();

        assertTrue(test.isEmpty());
    }

    @Test
    public final void testIsEmptyFalse() {
        PhantomQueue<String> test = this.constructorTest();

        test.enqueue("1", 3);

        assertFalse(test.isEmpty());
    }

    /**
     * ------------ peek() tests ------------.
     */

    @Test
    public final void testPeek() {
        PhantomQueue<String> test = this.constructorTest();

        test.enqueue("1", 3);

        assertEquals("1", test.peek());
        assertEquals(1, test.size());
    }

    /**
     * ------------ transferFrom() tests ------------.
     */

    @Test
    public final void testTransferFromEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> source = this.constructorTest();

        test.transferFrom(source);

        assertEquals(0, test.size());
        assertEquals(0, source.size());
    }

    @Test
    public final void testTransferFromNonEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> source = this.constructorTest();

        source.enqueue("1", 5);
        source.enqueue("2", 3);

        test.transferFrom(source);

        assertEquals(2, test.size());
        assertEquals(0, source.size());
        assertEquals("1", test.front());
    }

    @Test
    public final void testTransferFromPreservesOrder() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> source = this.createFromArgsTest("1", 2, "2", 3,
                "3", 4, "4", 5);
        PhantomQueue<String> expected = this.createFromArgsRef("1", 2, "2", 3,
                "3", 4, "4", 5);

        test.transferFrom(source);
        assertEquals(expected, test);
    }

    /**
     * ------------ equals() tests ------------.
     */
    @Test
    public final void testEqualsEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        assertTrue(test.equals(ref));
    }

    @Test
    public final void testEqualsOne() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 1);

        assertTrue(test.equals(ref));
    }

    @Test
    public final void testEqualsMultiple() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 2, "2", 3, "3",
                4, "4", 5);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 2, "2", 3, "3",
                4, "4", 5);

        assertTrue(test.equals(ref));
    }

    @Test
    public final void testNotEqualsOneDiffTTL() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 2);

        assertFalse(test.equals(ref));
    }

    @Test
    public final void testNotEqualsOneDiffElement() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("2", 1);

        assertFalse(test.equals(ref));
    }

    @Test
    public final void testEqualsMultipleDiffTTL() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "2", 2, "3",
                3, "4", 4);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 2, "2", 3, "3",
                4, "4", 5);

        assertFalse(test.equals(ref));
    }

    @Test
    public final void testEqualsMultipleDiffElement() {
        PhantomQueue<String> test = this.createFromArgsTest("4", 2, "3", 3, "2",
                4, "1", 5);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 2, "2", 3, "3",
                4, "4", 5);

        assertFalse(test.equals(ref));
    }

    @Test
    public final void testEqualsDupes() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 1, "1", 1);

        assertTrue(test.equals(ref));
    }

    @Test
    public final void testEqualsDupesDiffSize() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 1);

        assertFalse(test.equals(ref));
    }

    @Test
    public final void testEqualsSwitched() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "2", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("2", 1, "1", 1);

        assertFalse(test.equals(ref));
    }

    /**
     * ------------ hashCode() tests ------------.
     */

    @Test
    public final void testHashCodeEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();
        assertEquals(ref.hashCode(), test.hashCode());
        assertTrue(ref.hashCode() == test.hashCode());
    }

    @Test
    public final void testHashCodeOne() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 1);
        assertEquals(ref.hashCode(), test.hashCode());
        assertTrue(ref.hashCode() == test.hashCode());
    }

    @Test
    public final void testHashCodeMulti() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "2", 2, "3",
                3);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 1, "2", 2, "3",
                3);
        assertEquals(ref.hashCode(), test.hashCode());
        assertTrue(ref.hashCode() == test.hashCode());
    }

    @Test
    public final void testHashCodeOneDiffTTl() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 2);
        assertFalse(ref.hashCode() == test.hashCode());
    }

    @Test
    public final void testHashCodeOneDiffElement() {
        PhantomQueue<String> test = this.createFromArgsTest("2", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 2);
        assertFalse(ref.hashCode() == test.hashCode());
    }

    @Test
    public final void testHashCodeOneSameElementDiffPos() {
        PhantomQueue<String> test = this.createFromArgsTest("2", 2, "1", 1);
        PhantomQueue<String> ref = this.createFromArgsRef("1", 1, "2", 2);
        assertFalse(ref.hashCode() == test.hashCode());
    }

    /**
     * ------------ Edge case tests ------------.
     */

    @Test
    public final void testMultiOperation() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        test.enqueue("2", 2);
        test.enqueue("3", 4);

        ref.enqueue("1", 3);
        ref.enqueue("2", 2);
        ref.enqueue("3", 4);

        test.tick();
        ref.tick();

        assertEquals(ref.size(), test.size());

        test.dequeue();
        ref.dequeue();

        assertEquals(ref.size(), test.size());

        test.tick();
        ref.tick();

        assertEquals(ref.size(), test.size());
        assertEquals(1, test.size());
        assertEquals("3", test.front());
    }

    @Test
    public final void testToString() {
        PhantomQueue<String> test = this.constructorTest();
        PhantomQueue<String> ref = this.constructorRef();

        test.enqueue("1", 3);
        test.enqueue("2", 2);

        ref.enqueue("1", 3);
        ref.enqueue("2", 2);

        assertEquals(ref.toString(), test.toString());
        assertEquals("<(1, 3), (2, 2)>", test.toString());
    }

    @Test
    public final void testFullQueueTick() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 1, "2", 2, "3",
                3);
        PhantomQueue<String> ref = this.createFromArgsRef("2", 1, "3", 2);
        test.tick();
        assertEquals(ref, test);

        test.tick();
        assertEquals(1, test.size());

        assertEquals("3", test.front());
        assertEquals(1, test.frontTTL());

        test.tick();
        assertEquals(0, test.size());
    }

    /**
     * ------------ Assertion tests ------------.
     */
    @Test(expected = AssertionError.class)
    public final void testDequeueEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        test.dequeue();
    }

    @Test(expected = AssertionError.class)
    public final void testFrontEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        test.front();
    }

    @Test(expected = AssertionError.class)
    public final void testFrontTTLEmpty() {
        PhantomQueue<String> test = this.constructorTest();
        test.frontTTL();
    }

    @Test(expected = AssertionError.class)
    public final void testEnqueueNegativeTTL() {
        PhantomQueue<String> test = this.constructorTest();
        test.enqueue("1", -1);
    }

    @Test(expected = AssertionError.class)
    public final void testTransferSelf() {
        PhantomQueue<String> test = this.createFromArgsTest("1", 2);
        test.transferFrom(test);
    }

}
