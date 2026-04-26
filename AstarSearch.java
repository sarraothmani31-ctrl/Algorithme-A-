package tp7;

import java.util.*;

public class AstarSearch {

    public static List<Node> search(Graph graph, String startName, String goalName,
                                    Map<String, Double> heuristic) {

        // Réinitialisation de tous les nœuds
        for (Node n : graph.nodes.values()) {
            n.g      = Double.MAX_VALUE;
            n.f      = Double.MAX_VALUE;
            n.parent = null;
            n.setH(heuristic.getOrDefault(n.name, 0.0));
        }

        Node start = graph.getNode(startName);
        start.g = 0;
        start.f = start.g + start.h;

        // Open list : file de priorité ordonnée par f(n) croissant
        PriorityQueue<Node> openList = new PriorityQueue<>(Comparator.comparingDouble(n -> n.f));
        openList.add(start);

        // Closed list : nœuds définitivement explorés
        Set<String> closedList = new LinkedHashSet<>();

        int iteration = 0;

        while (!openList.isEmpty()) {
            iteration++;

            // Extraire le nœud de plus faible f
            Node current = openList.poll();

            // --- Affichage trace ---
            System.out.println("=== Itération " + iteration + " ===");
            System.out.printf("Nœud courant : %s | g=%.0f h=%.0f f=%.0f%n",
                    current.name, current.g, current.h, current.f);

            List<String> openStr = new ArrayList<>();
            for (Node n : openList)
                openStr.add(n.name + "(f=" + (int) n.f + ")");
            System.out.println("Open list   : " + openStr);
            System.out.println("Closed list : " + closedList);
            System.out.println();

            // Destination atteinte → reconstruction du chemin
            if (current.name.equals(goalName)) {
                return reconstructPath(current);
            }

            closedList.add(current.name);

            // Développer les voisins
            for (Edge edge : graph.getNeighbors(current.name)) {
                Node neighbor = edge.dest;
                if (closedList.contains(neighbor.name)) continue;

                double gNew = current.g + edge.weight;

                if (gNew < neighbor.g) {
                    neighbor.g      = gNew;
                    neighbor.f      = gNew + neighbor.h;
                    neighbor.parent = current;

                    openList.remove(neighbor);
                    openList.add(neighbor);
                }
            }
        }

        return null; // Aucun chemin trouvé
    }

    public static List<Node> reconstructPath(Node node) {
        List<Node> path = new ArrayList<>();
        while (node != null) {
            path.add(0, node);
            node = node.parent;
        }
        return path;
    }
}