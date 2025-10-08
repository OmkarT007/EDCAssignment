import static org.junit.Assert.*;
import org.junit.Test;

public class PipeSanity_Test {
    @Test
    public void freightWaterfallFrom11Toward3WithPassengerAt1() {
        Interlocking il = new InterlockingImpl();
        il.addTrain("p", 1, 9);    // passenger corridor
        il.addTrain("f", 11, 3);   // freight corridor

        // tick 1: p:1->5, f:11->7
        assertEquals(2, il.moveTrains(new String[]{"p","f"}));
        assertEquals(5, il.getTrain("p"));
        assertEquals(7, il.getTrain("f"));

        // tick 2: p may go 5->6, f should be allowed 7->4 even if p uses J1 this tick
        assertEquals(2, il.moveTrains(new String[]{"p","f"}));
        assertEquals(6, il.getTrain("p"));
        assertEquals(4, il.getTrain("f"));

        // tick 3: f:4->3 reach target
        assertTrue(il.moveTrains(new String[]{"p","f"}) >= 1);
        assertEquals(3, il.getTrain("f"));
    }
}
