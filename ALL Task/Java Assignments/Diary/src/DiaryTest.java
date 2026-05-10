import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {
    Diary diary;

    @BeforeEach
    public void setUp(){
       diary  =  new Diary("Bright","1234","1234");

    }
    @Test
        public void testUnlockDiary(){
         diary.unlockDiary("1234");
    }
    @Test
    public void testLockDiary(){
        diary.lockDiary();
}
    @Test
    public void  testIsLocked(){
        assertTrue(diary.isDiaryLocked());
    }
    @Test
    public void testCreateEntry(){
        diary.createEntry("User Name ","password","user ID");
        assertEquals(1,diary.numberOfUsers());
    }
    @Test
    public void testDeleteEntry(){
         diary.deleteEntry();
        assertEquals(0,diary.numberOfUsers());
    }
    @Test
    public void testFindEntryById(){
        diary.createEntry("User Name ","password","12344");

            diary.findEntry("1234");

    }
    @Test
    public void testUpdateEntry(){
        diary.createEntry("User Name ","password","1234");
        diary.updateEntry(1234,"john","password");
    }

}