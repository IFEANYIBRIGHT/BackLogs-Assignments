import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Account {
    private String customerName;
    private String customerAccountNumber;
    private String password;
    private String customerNumber;
     private BigDecimal balance = BigDecimal.ZERO;

    public Account(String customerName,String customerAccountNumber,String password){
        this.customerName = customerName;
        this.customerAccountNumber = customerAccountNumber;
        this.password = password;

    }

    public void deposit(BigDecimal money){
        if(money.compareTo(balance) <= 0){
            throw new InvalidAmountException("Amount Should Be Greater Than 0");
        }
        balance = balance.add(money) ;

    }
    public void withdraw(BigDecimal moneyToBeWithdrawn,String password){
        if(moneyToBeWithdrawn.compareTo(balance) > 0){
            throw new InsufficientFundsException("Insufficient balance");
        }

        balance = balance.subtract(moneyToBeWithdrawn);
        this.password = password;
    }

    public BigDecimal getBalance() {
        return balance;
    }


    public String getName(){return customerName;}

    public String getCustomerAccountNumber(){return customerAccountNumber;}

    @Override
     public String toString(){
        return customerName +" || "+customerAccountNumber;
    }


}
