 public class AirConditional {

    public static String acIsOn(){
        return "Ac is On";
    }

     public static String acIsOff(){
         return "Ac is Off";
     }

     public static boolean increaseAcTemp(int temp){
        if(temp <= 16) {
            temp++;
            return true;
        }return false;
     }
     public static boolean decreaseAcTemp(int temp){
        if(temp <= 30) {
            temp--;
            return true;
        }
        return false;
     }


     public static int increaseAcTempBeyond(int temp){
         if(temp > 30)
              temp = 30;
             return temp;

     }

     public static int decreaseAcTempBeyond(int temp){
         if(temp < 16)
             temp = 16;
         return temp;

     }
}