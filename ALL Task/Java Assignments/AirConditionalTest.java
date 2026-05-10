import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class AirConditionalTest {
    @Test
    public void airConditionTest() {
        AirConditional testAc = new AirConditional();
        String actual = testAc.acIsOn();
        assertEquals(actual, "Ac is On");
    }

    @Test
    public void airConditionSecondTest() {
        AirConditional testAc = new AirConditional();
        String actual = testAc.acIsOff();
        assertEquals(actual, "Ac is Off");

    }

    @Test
    public void airConditionalThreeTest() {
        AirConditional testAc = new AirConditional();
        boolean actual = testAc.increaseAcTemp(12);
        assertTrue(actual);

    }

    @Test
    public void airConditionalFourthTest() {
        AirConditional testAc = new AirConditional();
        boolean actual = testAc.decreaseAcTemp(23);
        assertTrue(actual);

    }

    @Test

    public void airConditionalFifthTest() {
        AirConditional testAc = new AirConditional();
        int actual = testAc.increaseAcTempBeyond(36);
        assertEquals(actual, 30);
    }

    @Test
    public void airConditionalSixthTest() {
        AirConditional testAc = new AirConditional();
        int actual = testAc.decreaseAcTempBeyond(6);
        assertEquals(actual, 16);
    }
}
