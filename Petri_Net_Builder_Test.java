import org.junit.*;
import static org.junit.Assert.*;
import java.util.*;

public class Petri_Net_Builder_Test {

    @Test
    public void singleMove() {
        Petri_Net_Builder pn = new Petri_Net_Builder();
        Petri_Net_Builder.Place pA = pn.place("A", 1);
        Petri_Net_Builder.Place pB = pn.place("B", 0);
        Petri_Net_Builder.Transition t = pn.transition("A_to_B").in(pA).out(pB);

        assertTrue(t.enabled());
        assertTrue(t.fire());
        assertEquals(0, pA.tokens());
        assertEquals(1, pB.tokens());
    }

    @Test
    public void disabledWhenNoTokens() {
        Petri_Net_Builder pn = new Petri_Net_Builder();
        Petri_Net_Builder.Place pA = pn.place("A", 0);
        Petri_Net_Builder.Place pB = pn.place("B", 0);
        Petri_Net_Builder.Transition t = pn.transition("A_to_B").in(pA).out(pB);

        assertFalse(t.enabled());
        assertFalse(t.fire());
        assertEquals(0, pA.tokens());
        assertEquals(0, pB.tokens());
    }

    /*@Test
    public void pipelineLikeTwoHops() {
        Petri_Net_Builder pn = new Petri_Net_Builder();
        Petri_Net_Builder.Place A = pn.place("A", 1);
        Petri_Net_Builder.Place B = pn.place("B", 0);
        Petri_Net_Builder.Place C = pn.place("C", 0);

        Petri_Net_Builder.Transition t1 = pn.transition("A_B").in(A).out(B);
        Petri_Net_Builder.Transition t2 = pn.transition("B_C").in(B).out(C);

        // step 1: only A_B fires
        assertEquals(1, pn.stepOnce());
        assertEquals(0, A.tokens()); assertEquals(1, B.tokens()); assertEquals(0, C.tokens());
        // step 2: only B_C fires
        assertEquals(1, pn.stepOnce());
        assertEquals(0, A.tokens()); assertEquals(0, B.tokens()); assertEquals(1, C.tokens());
    }*/

    @Test
    public void runUntilStableStops() {
        Petri_Net_Builder pn = new Petri_Net_Builder();
        Petri_Net_Builder.Place A = pn.place("A", 2);
        Petri_Net_Builder.Place B = pn.place("B", 0);

        pn.transition("A_B").in(A).out(B);

        int firedTotal = pn.runUntilStable(10);
        assertEquals(2, firedTotal);
        assertEquals(0, A.tokens());
        assertEquals(2, B.tokens());
    }
}