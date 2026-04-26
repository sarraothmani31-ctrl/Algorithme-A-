package tp7;

import java.util.*;

public class UCS {

    public static List<Node> search(Graph graph, String startName, String goalName) {

        // Réinitialisation
        for (Node n : graph.nodes.values()) {
            n.g      = Double.MAX_VALUE;
            n.parent = null;
        }

        Node start = graph.getNode(startName);
        start.g = 0;

        // Open list ordonnée par g(n) croissant (coût réel)
        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.g));
        open.add(start);

        Set<String> closed = new HashSet<>();

        while (!open.isEmpty()) {
            Node curr = open.poll();

            if (curr.name.equals(goalName)) {
                return AstarSearch.reconstructPath(curr);
            }

            closed.add(curr.name);

            for (Edge e : graph.getNeighbors(curr.name)) {
                if (closed.contains(e.dest.name)) continue;

                double gNew = curr.g + e.weight;
                if (gNew < e.dest.g) {
                    e.dest.g      = gNew;
                    e.dest.parent = curr;
                    open.remove(e.dest);
                    open.add(e.dest);
                }
            }
        }

        return null;
    }
}