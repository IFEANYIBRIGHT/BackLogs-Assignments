import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accountsArraylist = new ArrayList<>();
    private BigDecimal balance = BigDecimal.ZERO;
    private String CURRENT_PIN;
    private Account account = new Account("User Name","Customer Number","password");

    public void deposit(BigDecimal money) {
        if (money.compareTo(balance) <= 0) {
            throw new InvalidAmountException("Amount Should Be Greater Than 0");
        }
        balance = balance.add(money);

    }

    public void withdraw(BigDecimal moneyToBeWithdraw, String password) {
        if (moneyToBeWithdraw.compareTo(balance) > 0) {
            throw new InsufficientFundsException("Insufficient balance");
        }
        checkIfPasswordIsNull();
        if (this.CURRENT_PIN != password) {
            throw new InvalidPinException("Invalid Password ");
        }
        balance = balance.subtract(moneyToBeWithdraw);
        this.CURRENT_PIN = password;
    }

    public void transfer(String accountName, String AccountNumber, String password) {
        checkIfPasswordIsNull();
        if (this.CURRENT_PIN != password) {
            throw new InvalidPinException("Invalid Password ");
        }

    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void checkIfPasswordIsNull() {
        if (this.CURRENT_PIN == null) {
            throw new InvalidPinException("Customer Must Register First To Have A Password ");
        }


    }
    public Account registerCustomer(String customerName,String customerAccountNumber,String password){
        Account newAccount = new Account(customerName,customerAccountNumber,password);
        accountsArraylist.add(newAccount);

        return newAccount;
    }

    public void removeAccount(String accountNumber, String accountName) {

        for (Account account : accountsArraylist) {
            if (account.getCustomerAccountNumber().equals(accountNumber)) {
                accountsArraylist.remove(account);
                return;
            }
        }

        throw new CustomerDoesNotExistException("Customer Do Not Exist");
    }

    public String findAccount(String customerAccountNumber) {

        for (Account account : accountsArraylist) {
            if (account.getCustomerAccountNumber().equals(customerAccountNumber)) {
                return " Account Number :" + account.getCustomerAccountNumber() + " Account Name :" + account.getName();
            }
        }
        throw new CustomerDoesNotExistException("Customer do not exist");

    }

    public int numberOfCustomers(){return accountsArraylist.size();}


}
