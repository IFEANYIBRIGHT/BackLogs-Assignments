import java.util.Scanner;

public class CreditCardValidator {

     public static void main(String...args) {
    Scanner input = new Scanner(System.in);
         print("Input Account Number: ");
         String accountNumber = input.nextLine();
         if(accountNumber.length() > 16){
             System.out.println("Invalid Credit Card ");
         }
            else{
             print(verifyAccountNumber(accountNumber));
          }
     }

    public static String verifyAccountNumber(String accountNumber){
        int sum = 0;
        for(int count = accountNumber.length() -1;count >= 0 ;count-=2){
            int turnBackToNumber = Character.getNumericValue(accountNumber.charAt(count));
            int doubledNumber = turnBackToNumber * 2;
            if(doubledNumber > 9){
                doubledNumber -= 9;

            }
            sum += doubledNumber;
            if(sum % 10 == 0){
                print(cardType(accountNumber));

                return "Valid Number";

            }
        }

        return "Invalid Account Number";

    }


    public static String cardType(String accountNumber) {
        String cardType = "";
        if (accountNumber.startsWith("4")) {
            cardType = "Visa Card";
        } else if (accountNumber.startsWith("5")) {
            cardType = "Master Card";
        } else if (accountNumber.startsWith("34") || accountNumber.startsWith("37") ) {
            cardType = "American Express Cards";
        }
        else if (accountNumber.startsWith("6")) {
            cardType = "Discover cards";
        }
        return cardType;
    }
    public static void print(String strings){
        System.out.println(strings);
    }

}




