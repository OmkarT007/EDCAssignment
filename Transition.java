import java.util.*;

final class Transition {

    // J1 conflict arcs (directed)
    static final Set<String> J1_ARCS = new HashSet<>(Arrays.asList(
            "1-5","5-1",
            "2-6","6-2",
            "3-4","4-3"
    ));

    // "Geometric" crossing pairs at the diamond.
    static final Set<String> CROSSING_PAIRS = new HashSet<>();
    static {
        addCross(1,5, 3,4); addCross(5,1, 3,4);
        addCross(2,6, 3,4); addCross(6,2, 3,4);
    }

    private static void addCross(int a, int b, int c, int d) {
        String p1 = edgeKey(a,b) + "|" + edgeKey(c,d);
        String p2 = edgeKey(c,d) + "|" + edgeKey(a,b);
        CROSSING_PAIRS.add(p1); CROSSING_PAIRS.add(p2);
    }

    static String edgeKey(int a, int b) { return a + "-" + b; }

    // Corridor graphs by train type
    private final Map<Train.TrainType, Map<Integer, Set<Integer>>> edges =
            new EnumMap<>(Train.TrainType.class);

    Transition() {
        edges.put(Train.TrainType.PASSENGER, new HashMap<>());
        edges.put(Train.TrainType.FREIGHT, new HashMap<>());

        // Passenger corridor
        addEdge(Train.TrainType.PASSENGER, 1,5);
        addEdge(Train.TrainType.PASSENGER, 2,6);
        addEdge(Train.TrainType.PASSENGER, 5,6);
        addEdge(Train.TrainType.PASSENGER, 5,8);
        addEdge(Train.TrainType.PASSENGER, 6,9);
        addEdge(Train.TrainType.PASSENGER, 6,10);
        addEdge(Train.TrainType.PASSENGER, 10,11);

        // Freight corridor (FIXED: ensure 11 is properly connected)
        addEdge(Train.TrainType.FREIGHT, 3,4);
        addEdge(Train.TrainType.FREIGHT, 4,7);
        addEdge(Train.TrainType.FREIGHT, 7,11);
        // CRITICAL FIX: Explicitly ensure 11 can reach back to 7
        // The addEdge method should handle bidirectional, but let's verify
    }

    private void addEdge(Train.TrainType t, int a, int b) {
        edges.get(t).computeIfAbsent(a, k -> new HashSet<>()).add(b);
        edges.get(t).computeIfAbsent(b, k -> new HashSet<>()).add(a);
    }

    Map<Integer, Set<Integer>> graph(Train.TrainType t) { return edges.get(t); }

    boolean crossesJ1(int from, int to) {
        return to != -1 && J1_ARCS.contains(from + "-" + to);
    }

    static boolean edgesConflict(int aFrom, int aTo, int bFrom, int bTo) {
        if (aTo != -1 && bTo != -1) {
            if (aTo == bTo) return true; // same target
            if (aFrom == bTo && bFrom == aTo) return true; // head-on swap
            String pair = edgeKey(aFrom, aTo) + "|" + edgeKey(bFrom, bTo);
            if (CROSSING_PAIRS.contains(pair)) return true; // geometric crossing
        }
        return false;
    }

    boolean reachable(Train.TrainType t, int src, int dst) {
        if (src == dst) return true;
        Map<Integer, Set<Integer>> g = edges.get(t);
        if (!g.containsKey(src) || !g.containsKey(dst)) return false;
        Set<Integer> seen = new HashSet<>();
        Deque<Integer> q = new ArrayDeque<>();
        seen.add(src); q.add(src);
        while (!q.isEmpty()) {
            int u = q.removeFirst();
            for (int v : g.getOrDefault(u, Collections.emptySet())) {
                if (seen.add(v)) {
                    if (v == dst) return true;
                    q.add(v);
                }
            }
        }
        return false;
    }
}