import static org.junit.Assert.*;
import org.junit.Test;

public class Step3_Test {

    @Test
    public void passengerMovesStepByStep() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P1", 1, 9); // now reachable via 1-5-6-9
        for (int i=0;i<3;i++) {
            il.moveTrains(new String[]{"P1"});
        }
        assertEquals(9, il.getTrain("P1"));
    }

    @Test
    public void passengerFirstAtJ1() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("F1", 3, 11); // wants 3->4 across J1
        il.addTrain("P1", 1, 8);  // wants 1->5 across J1
        int moved = il.moveTrains(new String[]{"F1","P1"});
        assertEquals(1, moved); // passenger moves, freight blocked
    }

    @Test
    public void exitsAndSetsMinusOne() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P",1,5);
        il.moveTrains(new String[]{"P"}); // 1->5
        il.moveTrains(new String[]{"P"}); // exits
        assertEquals(-1, il.getTrain("P"));
    }

    @Test
    public void entersAfterVacate_nextTick() {
        InterlockingImpl il = new InterlockingImpl();
        il.addTrain("P1",1,5);
        il.moveTrains(new String[]{"P1"}); // 1->5
        il.moveTrains(new String[]{"P1"}); // exit
        assertEquals(-1, il.getTrain("P1"));

        il.addTrain("P2",2,6); // legal entry
        il.moveTrains(new String[]{"P2"});
        assertEquals(6, il.getTrain("P2"));
    }
}
