import java.util.Scanner;

public class DiaryMainApplication {
   private static Scanner input;

    private Diary diary;

    private  DiaryEntry entry;

    private Diaries diaries;

    private String password;

    public  void main(String...args){
      diary = new Diary("User Name ","password","1234");
      entry = new DiaryEntry("1234","My Days","Body");
      diaries = new Diaries("User Name","password");
      input = new Scanner(System.in);
      menu();


}

    public static int userInput() {
        return input.nextInt();
    }

    public static String inputCollector() {
        return input.nextLine();
    }

    public static void print(String string) {
        System.out.println(string);
    }

    public  boolean ifPasswordIsNull(String password){
        if (this.password == null) {
            System.out.println("No password has been created yet");
            menu();
        }

        return false;
    }

    public void menu() {
            print(" ");
            print("""
                    1-> Create Entry
                    2-> Lock Entry
                    3-> Delete Entry
                    4-> Find Your Entry
                    5-> Update Entry
                    6-> Exit                
                    """);

        int usersInput = userInput();
        inputCollector();
        switch (usersInput) {
              case 1 -> {
                print("Create User  Name :");
                String userName = inputCollector();

                print("Set Password :");
                String password = inputCollector();

                  print("Create New ID !:");
                  String usersId = inputCollector();
                  entry.getId();
                  print("Id Saved");

                this.password = password;
                diary.createEntry(userName, password,usersId);
                print("Entry Account : "+userName+"\n"+"Date : "+entry.date());
                menu();
            }
            case 2->{
                diary.lockDiary();
                goToMenu();
            }

            case 3 -> {
                diary.deleteEntry();
                print("Entry Deleted ");
                menu();

            }
            case 4 -> {
                print("Enter ID To Find Entry Account :");
                String userId = inputCollector();
                diaries.findByUserName(userId);
                menu();


            }
            case 5 -> {
                print("Enter new ID :");
                int userId = userInput();
                inputCollector();
                print("Enter New User Name :");
                String userName = inputCollector();
                print("New Password :");
                String password = inputCollector();
                this.password = password;
                diary.updateEntry(userId,userName,password);
                menu();
            }

            case 6 -> {
                print("Exiting ......");

            }

            default -> {
                print("Invalid input !!");
            }
        }

        }

    public void goToMenu() {
        print("""
                Press 1 To UnLock Diary      
                
                """);

        int usersInput = userInput();
        inputCollector();
        switch (usersInput) {
            case 1-> {

                print("Input ur Password To UnLock :");

                String password = inputCollector();

                if (!ifPasswordIsNull(password)) {
                    if (this.password.equals(password)) {
                        System.out.println("Diary Unlocked");
                        menu();
                    } else {
                        System.out.println("Incorrect Password");
                        goToMenu();
                    }

                }
            }

            default -> {
                print("Invalid Key !!!");
                goToMenu();
            }
        }
    }



}
