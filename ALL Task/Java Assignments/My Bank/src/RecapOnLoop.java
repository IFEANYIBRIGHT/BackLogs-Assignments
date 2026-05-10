public class RecapOnLoop {
    public static void main(String...args) {
        int[] number1 = {1, 2, 3, 4};
        int[] number2 = {12, 13, 14, 5};
        int[] number3 = {11, 16, 15, 6};
        int[] number4 = {10, 9, 8, 7};

        spiralPattern(number1,number2,number3,number4);
    }
         public static void spiralPattern(int []number1,int []number2,int []number3,int[] number4){

         for(int count = 0;count < number1.length;count++){
             System.out.print(number1[count] + " ");
         }
        System.out.println();

        for(int count = 0;count < number2.length;count++){
            System.out.print(number2[count] + " ");
         } System.out.println();

         for (int count = 0; count < number3.length; count++) {
            System.out.print(number3[count]+" ");
        }
        System.out.println();
        for (int count = 0; count < number4.length; count++) {
            System.out.print(number4[count] +" ") ;
        }
        System.out.println();

           }
    }



