import java.util.*;

final class Places {
    // Valid sections on the board
    static final Set<Integer> ALL_SECTIONS = new HashSet<>(
            Arrays.asList(1,2,3,4,5,6,7,8,9,10,11)
    );

    // Occupancy: section -> train name (null => free)
    private final Map<Integer,String> occ = new HashMap<>();

    Places() {
        for (int s : ALL_SECTIONS) occ.put(s, null);
    }

    void requireValidSection(int s) {
        if (!ALL_SECTIONS.contains(s))
            throw new IllegalArgumentException("Invalid section id: " + s);
    }

    String get(int section) { return occ.get(section); }

    void put(int section, String trainName) { occ.put(section, trainName); }

    boolean isFree(int section) { return occ.get(section) == null; }

    void clear(int section) { occ.put(section, null); }

    /** Snapshot of non-null occupancy at the start of a tick. */
    Map<Integer,String> snapshotNonNull() {
        Map<Integer,String> m = new HashMap<>();
        for (Map.Entry<Integer,String> e : occ.entrySet()) {
            if (e.getValue() != null) m.put(e.getKey(), e.getValue());
        }
        return m;
    }
}