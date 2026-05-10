package MyArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyListTest {
    MyList myList;
    @BeforeEach
    void setUp(){
        myList = new MyList();}

    @Test
    void testIfListExist(){
        assertNotNull(myList);
    }

    @Test
    void testAddToList(){
        assertTrue(myList.add(35));
     }

    @Test
    void testIsListEmpty(){
        assertFalse(myList.isEmpty());
    }

    @Test
    void testContains(){
        myList.add(35);
        myList.add(34);
        myList.add(32);
        assertEquals(true,myList.contains(32));
    }
    @Test
    void testSort(){
         myList.sort();
    }
@Test
    void testRemove(){
        int number[] = {1,2,3,4,5};
        assertEquals(4,myList.remove(4));
}
}
