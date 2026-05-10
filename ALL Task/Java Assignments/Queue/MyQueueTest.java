package Queue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Queue;

import static org.junit.jupiter.api.Assertions.*;

class MyQueueTest {
MyQueue queue ;

@BeforeEach
    void setUp(){
    queue = new MyQueue();
    }

    @Test
    void testQueueExists(){
    assertNotNull(queue);
    }

    @Test
    void testAddToQueue(){
    queue.add(7);
    queue.add(7);
    queue.add(7);
    queue.add(7);

        assertEquals(4,queue.size());

    }
    @Test
    void testRetrieves(){
        queue.add(2);
        queue.add(1);
        queue.add(4);
        queue.add(7);
        assertEquals(2,queue.retrieveElement());}

    @Test
    void testOffer(){
        queue.add(2);
        queue.add(1);
        queue.add(4);
        queue.add(7);
        assertTrue(queue.offer(23));
    }
@Test
    void testPeek(){
    queue.add(2);
    queue.add(1);
    queue.add(4);
    queue.add(7);

    assertEquals(7,queue.peek());
}

@Test
    void testPoll(){
    queue.add(2);
    queue.add(1);
    queue.add(4);

    assertEquals(2,queue.poll());
}

@Test
    void testRemove(){
    queue.add(3);
    queue.add(6);
    queue.add(8);
    assertEquals(3,queue.remove());
}

}