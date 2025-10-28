import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class CalculatorTestNG {

    @Test
    public void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(calc.add(2, 3), 5);
        assertEquals(calc.add(0, 0), 0);
    }

    @Test
    public void testDivideByZero() {
        Calculator calc = new Calculator();
        assertThrows(ArithmeticException.class, () -> calc.divide(1, 0));
    }
}