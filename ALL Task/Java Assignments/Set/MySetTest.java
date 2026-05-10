package Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MySetTest {
    MySet set;

    @BeforeEach
    void setUp(){
        set = new MySet();
    }
    @Test
    void TestThatSetExist(){
        assertNotNull(set);
    }

    @Test
    void TestAddToSet(){
        assertTrue(set.add(23));
        assertEquals(1,set.numberOfElement());
    }
    @Test
    void testToClearSet(){
        set.add(23);
        set.add(56);
        set.add(90);
        set.clear();

        assertEquals(0,set.numberOfElement());

    }
    @Test
    void testContains(){
        set.add(23);
        set.add(56);
        set.add(5);
        assertTrue(set.contains(56));
    }

    @Test
    void testRemoveParticularElement(){
        set.add(23);
        set.add(56);
        set.add(5);
        assertTrue(set.remove(23));
    }
    @Test
    void testSizeOfSet(){
        set.add(23);
        set.add(56);
        set.add(5);
        set.add(6);
        assertEquals(4,set.size());
    }
    @Test
    void testSetIsEmpty(){

        assertTrue(set.isEmpty());
    }
}