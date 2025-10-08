// Step1.1_Tests.java

import static org.junit.Assert.*;
import org.junit.Test;

public class Step11_Test {

    @Test
    public void addAndGetTrain() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("T1", 1, 8); // passenger
        assertEquals(1, il.getTrain("T1"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void duplicateNameFails() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("T1", 1, 8);
        il.addTrain("T1", 2, 9); // duplicate
    }

    @Test
    public void simpleMoveAndExit() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P", 1, 5); // short hop: 1 -> 5 then exit
        int m1 = il.moveTrains(new String[]{"P"});
        assertEquals(1, m1); // moved into 5
        int m2 = il.moveTrains(new String[]{"P"});
        assertEquals(1, m2); // exited
        assertEquals(-1, il.getTrain("P")); // gone
    }
}
