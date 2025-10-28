import org.junit.Test;
import static org.junit.Assert.*;

public class RectangleTest {

    @Test
    public void testConstructorAndGetters() {
        Rectangle r = new Rectangle(5.0, 3.0);
        assertEquals(5.0, r.getLength(), 0.0001);
        assertEquals(3.0, r.getWidth(), 0.0001);
    }

    @Test
    public void testSetters() {
        Rectangle r = new Rectangle(1.0, 1.0);
        r.setLength(10.0);
        r.setWidth(4.0);
        assertEquals(10.0, r.getLength(), 0.0001);
        assertEquals(4.0, r.getWidth(), 0.0001);
    }

    @Test
    public void testGetArea() {
        Rectangle r = new Rectangle(5.0, 3.0);
        assertEquals(15.0, r.getArea(), 0.0001);

        r.setLength(0.0);
        assertEquals(0.0, r.getArea(), 0.0001);
    }
}