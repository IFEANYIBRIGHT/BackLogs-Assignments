public class MyBike {

    public static String turnOnTheBike() {
        return "Bike Is Turned On .....";
    }

    public static String turnOffTheBike() {
        return "Bike Is Turned Off .....";
    }

    public static int accelerates_inIncrementOfOne(int speed) {
        return speed + 1;
    }

    public static int accelerates_inIncrementOfTwo(int speed) {
        return speed + 2;
    }

    public static int accelerates_inIncrementOfThree(int speed) {
        return speed + 3;
    }

    public static int accelerates_inIncrementOfFour(int speed) {
        return speed + 4;
    }

    public static int deceleratesByOne(int speed) {
        return speed - 1;
    }

    public static int deceleratesByTwo(int speed) {
        return speed - 2;
    }

    public static int deceleratesByThree(int speed) {
        return speed - 3;
    }

    public static int deceleratesByFour(int speed) {
        return speed - 4;
    }

    public static boolean bikeAtGearOne(int gear) {
        return gear >= 0 && gear <= 20;
    }

    public static boolean bikeAtGearTwo(int gear) {
        return gear >= 21 && gear <= 30;
    }

    public static boolean bikeAtGearThree(int gear) {
        return gear >= 31 && gear <= 40;
    }

    public static boolean bikeAtGearFour(int gear) {
        return gear >= 41;
    }
}
