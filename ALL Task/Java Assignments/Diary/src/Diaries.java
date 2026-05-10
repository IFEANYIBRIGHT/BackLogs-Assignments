import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;

public class Diaries {
    private List<Diaries> diaries = new ArrayList<>();

    private String accountUserName;
    private String password;

    Diaries(String accountUserName, String password) {
        this.accountUserName = accountUserName;
        this.password = password;
    }



    public String getAccountUserName() {
        return accountUserName;
    }


    public void AddAnewAccount(String accountUserName, String Password) {
        Diaries newDiary = new Diaries(accountUserName, Password);
        diaries.add(newDiary);
    }

    public Diaries findByUserName(String userName) {
        for (Diaries diaries : diaries) {
            if (diaries.getAccountUserName().equals(userName)) {
                return diaries;
            }
        }
        return null;
    }

    public String deleteAccount(String userName) {
        Iterator<Diaries> iterator = diaries.iterator();

        while (iterator.hasNext()) {
            Diaries removeDiary = iterator.next();
            if (removeDiary.getAccountUserName().equals(userName)) {
                iterator.remove();
                return "Deleted Successfully";
            }
        }
        return "Not Found";
    }

    public int numberOfDiary() {
        return diaries.size();
    }


}