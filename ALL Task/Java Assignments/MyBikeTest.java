import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
 public class MyBikeTest{
     
     @Test
     public void testThatBikeCanBeTurnedOn() {
     MyBike bike = new MyBike();
     String actual = bike.turnOnTheBike();
     assertEquals(actual, "Bike Is Turned On .....");

     }
     @Test
     public void testThatBikeCanBeTurnedOff(){
     MyBike bike = new MyBike();
     String actual = bike.turnOffTheBike();
     assertEquals(actual, "Bike Is Turned Off .....");

     }

     @Test
     public void testThatBikeAcceleratesByOne(){
     MyBike bike = new MyBike();
     int actual = bike.accelerates_inIncrementOfOne(15);
     int expected = 16;
     assertEquals(actual,expected);
     }

     @Test
     public void testThatBikeAcceleratesByTwo(){
     MyBike bike = new MyBike();
     int actual = bike.accelerates_inIncrementOfTwo(24);
     int expected = 26;
     assertEquals(actual,expected);


     }

     @Test
     public void testThatBikeAcceleratesByThree(){
     MyBike bike = new MyBike();
     int actual = bike.accelerates_inIncrementOfThree(35);
     int expected = 38;
     assertEquals(actual,expected);


     }

     @Test
     public void testThatBikeAcceleratesByFour(){
     MyBike bike = new MyBike();
     int actual = bike.accelerates_inIncrementOfFour(44);
     assertEquals(actual,48);

     }

     @Test
     public void testThatBikeDeceleratesByOne(){
     MyBike bike = new MyBike();
     int actual = bike.deceleratesByOne(15);
     assertEquals(actual,14);

     }
    @Test
     public void testThatBikeDeceleratesByTwo(){
     MyBike bike = new MyBike();
     int actual = bike.deceleratesByTwo(24);
     assertEquals(actual,22);

     }

     @Test
     public void testThatBikeDeceleratesByThree() {
     MyBike bike = new MyBike();
     int actual = bike.deceleratesByThree(35);
     assertEquals(actual, 32);
 }

     @Test
     public void testThatBikeDeceleratesByFour(){
     MyBike bike = new MyBike();
     int actual = bike.deceleratesByFour(44);
     assertEquals(actual, 40);

     }
    @Test
     public void testIfBikeIsAtGearOne(){
         MyBike bike = new MyBike();
         boolean actual = bike.bikeAtGearOne(20);
         assertTrue(actual);

    }

     @Test
     public void testIfBikeIsAtGearTwo(){
         MyBike bike = new MyBike();
         boolean actual = bike.bikeAtGearOne(30);
         assertTrue(actual);

     }

     @Test
     public void testIfBikeIsAtGearThree(){
         MyBike bike = new MyBike();
         boolean actual = bike.bikeAtGearOne(40);
         assertTrue(actual);

     }






 }