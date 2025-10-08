import java.util.*;

/**
 * Minimal Petri net helper used only for visualization / sanity checks.
 * - Places hold integer tokens.
 * - Transitions consume tokens from input places and produce tokens to output places.
 * - A Transition is enabled iff all its input places have at least 1 token.
 */
public class Petri_Net_Builder {

    public static final class Place {
        public final String name;
        private int tokens;
        Place(String name, int tokens) { this.name = name; this.tokens = tokens; }
        public int tokens() { return tokens; }
        void add(int k) { tokens += k; }
        void sub(int k) { tokens -= k; if (tokens < 0) tokens = 0; }
        @Override public String toString() { return name + "(" + tokens + ")"; }
    }

    public static final class Transition {
        public final String name;
        private final List<Place> inputs = new ArrayList<>();
        private final List<Place> outputs = new ArrayList<>();
        Transition(String name) { this.name = name; }
        public Transition in(Place... ps) { inputs.addAll(Arrays.asList(ps)); return this; }
        public Transition out(Place... ps){ outputs.addAll(Arrays.asList(ps)); return this; }
        public boolean enabled() {
            for (Place p : inputs) if (p.tokens() <= 0) return false;
            return true;
        }
        public boolean fire() {
            if (!enabled()) return false;
            for (Place p : inputs) p.sub(1);
            for (Place p : outputs) p.add(1);
            return true;
        }
        @Override public String toString() { return name; }
    }

    /** Builder / container */
    private final Map<String, Place> places = new LinkedHashMap<>();
    private final Map<String, Transition> trans = new LinkedHashMap<>();

    public Place place(String name) { return place(name, 0); }
    public Place place(String name, int tokens) {
        return places.computeIfAbsent(name, k -> new Place(k, tokens));
    }

    public Transition transition(String name) {
        return trans.computeIfAbsent(name, Transition::new);
    }

    public Collection<Place> places() { return places.values(); }
    public Collection<Transition> transitions() { return trans.values(); }

    /** Helper: try to fire all enabled transitions once; returns how many fired. */
    public int stepOnce() {
        int fired = 0;
        for (Transition t : trans.values()) {
            if (t.fire()) fired++;
        }
        return fired;
    }

    /** Helper: run up to maxSteps steps or until no transition fires. */
    public int runUntilStable(int maxSteps) {
        int total = 0;
        for (int i = 0; i < maxSteps; i++) {
            int fired = stepOnce();
            total += fired;
            if (fired == 0) break;
        }
        return total;
    }
}
