import java.util.*;

final class GraphHelper {
    private GraphHelper() {}

    // Standard BFS distance (respecting occupancy; treat some sections as free)
    static Integer bfsDistance(Map<Integer, Set<Integer>> graph,
                               String me,
                               Map<Integer,String> occ,
                               int src, int dst,
                               Set<Integer> treatAsFree) {
        if (src == dst) return 0;
        Deque<Integer> q = new ArrayDeque<>();
        Map<Integer,Integer> dist = new HashMap<>();
        q.add(src);
        dist.put(src, 0);
        while (!q.isEmpty()) {
            int u = q.removeFirst();
            for (int v : graph.getOrDefault(u, Collections.emptySet())) {
                if (dist.containsKey(v)) continue;
                String occName = occ.get(v);
                boolean blocked = (occName != null && !occName.equals(me)
                        && (treatAsFree == null || !treatAsFree.contains(v)));
                if (blocked) continue;
                dist.put(v, dist.get(u) + 1);
                if (v == dst) return dist.get(v);
                q.add(v);
            }
        }
        return null; // unreachable in current snapshot
    }
}