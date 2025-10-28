import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class RectangleTestNG {

    @Test
    public void testArea() {
        Rectangle r = new Rectangle(4.0, 5.0);
        assertEquals(r.getArea(), 20.0, 0.0001);
    }

    @Test
    public void testSetters() {
        Rectangle r = new Rectangle(1.0, 1.0);
        r.setLength(7.5);
        assertEquals(r.getLength(), 7.5, 0.0001);
    }
}