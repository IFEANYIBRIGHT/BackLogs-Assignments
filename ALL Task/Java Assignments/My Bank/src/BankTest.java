//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.math.BigDecimal;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class BankTest {
//
//    Bank bank;
//    Account account;
//
//    @BeforeEach
//    public void setUp() {
//        account = new Account("Customer name","customer account number","password");
//        bank = new Bank();
//    }
//
//    @Test
//    public void testDeposit() {
//        assertThrows(InvalidAmountException.class, () -> {
//            bank.deposit(BigDecimal.valueOf(0));
//        });
//    }
//
//    @Test
//    public void testWithdraw(){
//       bank.deposit(BigDecimal.valueOf(300));
//        assertThrows(InsufficientFundsException.class, () ->{
//                bank.withdraw(BigDecimal.valueOf(500),"password");
//        });
//
//    }
//    @Test
//    public void testTranfer(){
//        bank.deposit(BigDecimal.valueOf(1000));
//        bank.withdraw(BigDecimal.valueOf(500),"password");
//        assertEquals(BigDecimal.valueOf(500),bank.getBalance());
//}
//
//    @Test
//    public void testCheckBalance(){
//    bank.deposit(BigDecimal.valueOf(1000));
//    assertEquals(BigDecimal.valueOf(1000),bank.getBalance());
//
//}
//
//@Test
//    public void testRegisterCustomer(){
//    Account customerAccount = new Account("Customer Name ","Customer Account Number"," Customer Pin");
//
//
//    assertNotNull(customerAccount);
//    assertEquals("Customer name",account.getName());
//    assertEquals("customer account number",account.getCustomerAccountNumber());
//    assertEquals(1,bank.numberOfCustomers());
//
//
//}
//
//@Test
//public void testRemoveAccount() {
//    account.getName();
//    account.getCustomerAccountNumber();
//     bank.removeAccount("Customer name", "customer account number");
//    assertEquals(0,bank.numberOfCustomers());
//
//}
//
//
//@Test
//    public void testFindAccount(){
//    Account customerAccount = new Account("Customer Name ","Customer Account Number"," Customer Pin");
//
//
//    assertNotNull(customerAccount);
//    assertEquals("Customer name",account.getName());
//    assertEquals("customer account number",account.getCustomerAccountNumber());
//
//
//    account.getCustomerAccountNumber();
//    bank.findAccount("customer account number");
//
//}
//
//
//
//
//
//
//
//}
//
//
//
//
