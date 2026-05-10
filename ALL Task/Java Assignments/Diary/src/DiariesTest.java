import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {
    Diaries dairy;
    @BeforeEach
    public void setUp(){
        dairy = new Diaries("Best day ever","Contents");
    }
    @Test
    public void testDiaries(){
    dairy.AddAnewAccount("AccountName","Password");
    }
    @Test
    public void testToFindByName(){
        dairy.AddAnewAccount("Bright","1234");
        Diaries name = dairy.findByUserName("Bright");
         assertNotNull(name);
    }

    @Test
    public void testDeleteAccount(){
        dairy.AddAnewAccount("Bright","1234");
        dairy.deleteAccount("Bright");
        assertEquals(0,dairy.numberOfDiary());

    }

}