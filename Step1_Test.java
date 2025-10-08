//Creating a Simple Test file (understanding the implementation)

import static org.junit.Assert.*;
import org.junit.Test;

public class Step1_Test {

    @Test
    public void canCreateInterlockingImpl() {
        InterlockingImpl impl = new InterlockingImpl();
        assertNotNull(impl);
    }

    @Test
    public void addAndGetTrainWorks() {
        InterlockingImpl impl = new InterlockingImpl();
        impl.addTrain("T1", 1, 8);
        assertEquals(1, impl.getTrain("T1"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void duplicateTrainNameThrows() {
        InterlockingImpl impl = new InterlockingImpl();
        impl.addTrain("T1", 1, 8);
        impl.addTrain("T1", 2, 9);
    }
}