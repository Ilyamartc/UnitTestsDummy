import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class EvenOddCheckerTestNG {

    @Test
    public void testEven() {
        assertTrue(EvenOddChecker.check(4));
        assertTrue(EvenOddChecker.check(0));
    }

    @Test
    public void testOdd() {
        assertFalse(EvenOddChecker.check(1));
        assertFalse(EvenOddChecker.check(-3));
    }
}