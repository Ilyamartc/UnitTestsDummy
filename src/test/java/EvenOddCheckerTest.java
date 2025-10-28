import org.junit.Test;
import static org.junit.Assert.*;

public class EvenOddCheckerTest {

    @Test
    public void testEvenNumbers() {
        assertTrue(EvenOddChecker.check(4));
        assertTrue(EvenOddChecker.check(0));
        assertTrue(EvenOddChecker.check(-2));
    }

    @Test
    public void testOddNumbers() {
        assertFalse(EvenOddChecker.check(1));
        assertFalse(EvenOddChecker.check(3));
        assertFalse(EvenOddChecker.check(-1));
    }
}