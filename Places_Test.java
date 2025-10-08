import org.junit.*;
import static org.junit.Assert.*;

public class Places_Test {
    @Test
    public void testOccupancy() {
        Places p = new Places();
        assertTrue(p.isFree(1));
        p.put(1, "T1");
        assertEquals("T1", p.get(1));
        p.clear(1);
        assertNull(p.get(1));
    }

    @Test(expected=IllegalArgumentException.class)
    public void testInvalidSection() {
        new Places().requireValidSection(99);
    }
}
