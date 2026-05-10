package Stack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {
    Stack stack;
    @BeforeEach
    void setUp(){
        stack = new Stack();}

    @Test
    void testThatStackExist(){
        assertNotNull(stack);
    }

    @Test
    void testThatStackISEmpty(){
        assertEquals(true,stack.emptyStack());}

    @Test
    void testPushStack(){
        stack.push(23);
        assertEquals(1,stack.countOfElements());
    }

    @Test
    void testPeekStack(){
        stack.push(23);
        stack.push(24);
        stack.push(56);
          assertEquals(3,stack.countOfElements());
        assertEquals(56,stack.peek());
    }
    @Test
    void testPopStack(){
        stack.push(34);
        stack.push(23);
         assertEquals(23,stack.pop());

        assertEquals(1,stack.countOfElements());}

    @Test
    void testSearchStack(){
        stack.push(23);
        stack.push(34);

        assertEquals(34,stack.search(34));
        assertEquals(23,stack.search(23));
    }


}