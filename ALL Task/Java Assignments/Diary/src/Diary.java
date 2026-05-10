import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class Diary {
    private String userName;
    private   String password;
    private boolean isLocked = true;
    private String userId;
        DiaryEntry entry = new DiaryEntry("1234","Best Day","Body");
    private List<Diary> diaries = new ArrayList<>();

    public Diary(String userName, String password,String userId) {
        this.userName = userName;
        this.password = password;
        this.userId = userId;
    }

    private String getUserName() {
        return this.userName;
    }

    public void unlockDiary(String password) {
        isLocked = false;
        System.out.println("Unlocked");
    }

    public void lockDiary() {
        isLocked = true;
        System.out.println("Locked");
    }

    public boolean isDiaryLocked() {
        return isLocked;
    }

    public void createEntry(String userName, String password,String userId) {
        Diary newEntry = new Diary(userName,password,userId );
        diaries.add(newEntry);
        System.out.println("Entry Created ");
    }

    public int numberOfUsers() {
        return diaries.size();
    }

    public void deleteEntry() {
        Diary newEntry = new Diary(userName, userId, password);
         diaries.remove(newEntry);

    }

    public Diary findEntry(String userId) {

        for (Diary diary : diaries) {
            if (diary.entry != null && diary.entry.getId().equals(userId)) {
                return diary;
            }
        }

        return null;
    }

    public void updateEntry(int userId, String userName, String title) {
        Diary newEntry = new Diary("Bright","1234","1232");

        for(Diary diary : diaries) {
           if(diary.getUserName().equals(userName)){
                entry.setTitle(title);
                entry.setBody(title);
           }
       }


    }


}





