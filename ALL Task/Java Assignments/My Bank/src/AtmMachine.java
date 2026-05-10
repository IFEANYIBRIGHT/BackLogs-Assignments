import java.math.BigDecimal;
import java.util.Scanner;

public class AtmMachine {
    private static Bank bank;
    static Account account;
    private static Scanner input;

    public static void main(String[] args) {
        bank = new Bank();
        account = new Account("Customer Name :", "Account Number:", "password");
        input = new Scanner(System.in);

        goBackToMenu();
    }

    public static void leave() {
        print("Exiting....");
     }

    public static void findUserAccount(String customerAccountNumber) {
        bank.findAccount(customerAccountNumber);
        print("Account :" + customerAccountNumber);
        goBackToMenu();
    }

    public static void removeUrAccount(String accountNumber, String accountName) {
         bank.removeAccount(accountNumber, accountName);
        print("Account: " + accountNumber + " Removed Successfully");
        goBackToMenu();
    }

    public static void registerACustomer(String customerName, String customerAccountNumber, String password) {
        bank.registerCustomer(customerName, customerAccountNumber, password);
        print("Customer :" + customerName + " Have been registered " + " || Your Account Number is  " + customerAccountNumber);
        goBackToMenu();
    }

    public static void checkUrBalance() {
        print("Balance Is  $" + bank.getBalance());
        goBackToMenu();
    }

    public static void transferMoney(String accountName, String AccountNumber, String password) {
        if(AccountNumber.length() > 10) {
            bank.transfer(accountName, AccountNumber, password);
            print("Transfer To " + accountName + " Was Successful || New Balance is $" + bank.getBalance());
            goBackToMenu();
        }else{
            print("Invalid Account Number !!!");
            goBackToMenu();

        }
    }

    public static void withdrawMoney(BigDecimal money, String userPassword) {
        bank.withdraw(money, userPassword);
        print("You Withdrew $" + money + " || New Balance is $" + bank.getBalance());
        goBackToMenu();
    }

    public static String input() {
        return input.nextLine();
    }

    public static void print(String text) {
        System.out.println(text);
    }

    public static BigDecimal intInput() {
        BigDecimal value = input.nextBigDecimal();
        input.nextLine();
        return value;
    }

    public static void depositMoney(BigDecimal money) {
        bank.deposit(money);
        print("You Deposited $" + money + " and Your Balance is $" + bank.getBalance());
        goBackToMenu();
    }

    public static void goBackToMenu() {
        String atmOptions = """
                WELCOME TO MY BRIGHTX OF ALL BANK 
                1-> Register As A Customer
                2-> Deposit
                3-> Withdraw
                4-> Transfer
                5-> Check Balance
                6-> Remove An Account
                7-> Find Account
                8-> Exit
                """;

        print(atmOptions);
        String userOptions = input();

        switch (userOptions) {
            case "1" -> {
                print("Account Name :");
                String accountName = input();

                print("Account Number :");
                String accountNumber = input();

                print("User Password");
                String password = input();

                registerACustomer(accountName, accountNumber, password);
            }

            case "2" -> {
                print("How much do u want to deposit: ");
                BigDecimal deposit = intInput();
                depositMoney(deposit);
            }

            case "3" -> {
                print("How much do u want to withdraw :");
                BigDecimal withdrawMoney = intInput();

                print("Enter Password :");
                String password = input();

                withdrawMoney(withdrawMoney, password);
            }

            case "4" -> {
                print("Enter Account Number :");
                String accountNumber = input();

                print("Enter Account Name :");
                String accountName = input();

                print("Enter Password: ");
                String password = input();

                transferMoney(accountName, accountNumber, password);
            }

            case "5" -> {
                checkUrBalance();
            }


            case "6" -> {
                print("Account Number: ");
                String accountNumber = input();

                print("Account Name: ");
                String accountName = input();

                removeUrAccount(accountNumber, accountName);
            }

            case "7" -> {
                print("Account Number : ");
                String accountNumber = input();

                findUserAccount(accountNumber);
            }

            case "8" -> {
                leave();
            }
        }

        goBackToMenu();
    }
}