package components;

import components.phantomqueue.PhantomQueue;
import components.phantomqueue.PhantomQueue1L;
import components.phantomqueue.PhantomQueue2;

/**
 * Customized JUnit test fixture for {@code PhantomQueue}.
 */
public class PhantomQueue1LTest extends PhantomQueueTest {

    @Override
    protected final PhantomQueue<String> constructorTest() {
        return new PhantomQueue1L<String>();
    }

    @Override
    protected final PhantomQueue<String> constructorRef() {
        return new PhantomQueue2<String>();
    }

}
