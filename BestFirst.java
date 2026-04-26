package tp7;

import java.util.*;

public class BestFirst {

    public static List<Node> search(Graph graph, String startName, String goalName,
                                    Map<String, Double> heuristic) {

        // Injection des heuristiques + réinitialisation
        for (Node n : graph.nodes.values()) {
            n.h      = heuristic.getOrDefault(n.name, 0.0);
            n.g      = Double.MAX_VALUE;
            n.parent = null;
        }

        Node start = graph.getNode(startName);
        start.g = 0;

        // Open list ordonnée par h(n) croissant
        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.h));
        open.add(start);

        Set<String> closed = new HashSet<>();

        while (!open.isEmpty()) {
            Node curr = open.poll();

            if (curr.name.equals(goalName)) {
                return AstarSearch.reconstructPath(curr);
            }

            if (closed.contains(curr.name)) continue;
            closed.add(curr.name);

            for (Edge e : graph.getNeighbors(curr.name)) {
                if (!closed.contains(e.dest.name)) {
                    // Mise à jour du coût réel pour reconstruction correcte
                    double gNew = curr.g + e.weight;
                    if (gNew < e.dest.g) {
                        e.dest.g      = gNew;
                        e.dest.parent = curr;
                        open.add(e.dest);
                    }
                }
            }
        }

        return null;
    }
}