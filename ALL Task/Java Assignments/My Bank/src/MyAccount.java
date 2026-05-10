import javax.swing.JOptionPane;

public class MyAccount {

    public static void main(String[] args) {
        showMenu();
    }

    private static void showMenu() {
        String option = JOptionPane.showInputDialog("""
                1. Create Account
                2. Deposit
                3. Withdraw
                4. Exit
                """);

        if (option == null) exit();

        switch (option) {
            case "1" -> createAccount();
            case "2" -> deposit();
            case "3" -> withdraw();
            case "4" -> exit();
            default -> {
                message("Invalid option");
                showMenu();
            }
        }
    }

    private static void createAccount() {
        String name = JOptionPane.showInputDialog("Enter name:");
        message("Account created for " + name);
        showMenu();
    }

    private static void deposit() {
        String amount = JOptionPane.showInputDialog("Enter amount:");
        message("Deposited: " + amount);
        showMenu();
    }

    private static void withdraw() {
        String amount = JOptionPane.showInputDialog("Enter amount:");
        message("Withdrawn: " + amount);
        showMenu(); //
    }

    private static void message(String msg) {
        JOptionPane.showMessageDialog(null, msg);
    }

    private static void exit() {
        JOptionPane.showMessageDialog(null, "Goodbye!");
        System.exit(0);
    }





}