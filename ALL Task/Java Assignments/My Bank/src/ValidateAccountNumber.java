public class ValidateAccountNumber {
    public int validateAccountNumber(String accountNumber) {

        int[] constantWeightValues = {3, 7, 3, 3, 7, 3, 3, 7, 3, 3, 7, 3};

        int result = 0;

        for (int count = 0; count < accountNumber.length(); count++) {

            int digit = Character.getNumericValue(accountNumber.charAt(count));

            result += digit * constantWeightValues[count];
        }

        int remainder = result % 10;

        int checkDigit = 10 - remainder;

        if (checkDigit == 10) {
            checkDigit = 0;
        }

        return checkDigit;
    }






}