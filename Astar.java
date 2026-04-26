package tp7;

import java.util.*;

public class Astar {

    // ── Construction du graphe de base ──────────────────────────────────
    static Graph buildGraph() {
        Graph g = new Graph();
        for (String city : new String[]{"Tunis","Sousse","Kairouan","Sfax","Gafsa","Tozeur"})
            g.addNode(city);

        g.addEdge("Tunis",    "Sousse",   140);
        g.addEdge("Tunis",    "Kairouan", 160);
        g.addEdge("Sousse",   "Kairouan",  90);
        g.addEdge("Sousse",   "Sfax",     130);
        g.addEdge("Kairouan", "Gafsa",    200);
        g.addEdge("Sfax",     "Gafsa",    150);
        g.addEdge("Gafsa",    "Tozeur",    90);
        return g;
    }

    // ── Heuristiques (distance à vol d'oiseau vers Tozeur) ──────────────
    static Map<String, Double> buildHeuristic() {
        Map<String, Double> h = new HashMap<>();
        h.put("Tunis",    400.0);
        h.put("Sousse",   300.0);
        h.put("Kairouan", 250.0);
        h.put("Sfax",     230.0);
        h.put("Gafsa",    100.0);
        h.put("Tozeur",     0.0);
        return h;
    }

    // ── Calcul du coût réel d'un chemin ─────────────────────────────────
    static double pathCost(List<Node> path, Graph graph) {
        double cost = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            String from = path.get(i).name;
            String to   = path.get(i + 1).name;
            for (Edge e : graph.getNeighbors(from)) {
                if (e.dest.name.equals(to)) { cost += e.weight; break; }
            }
        }
        return cost;
    }

    // ── Affichage d'un chemin ────────────────────────────────────────────
    static String pathStr(List<Node> path) {
        if (path == null) return "Aucun chemin trouvé";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            sb.append(path.get(i).name);
            if (i < path.size() - 1) sb.append(" → ");
        }
        return sb.toString();
    }

    // ── Main ─────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        Map<String, Double> heuristic = buildHeuristic();

        // ── 1. A* de base ────────────────────────────────────────────────
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   A*  —  Tunis → Tozeur (de base)    ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Graph g1 = buildGraph();
        List<Node> pathAStar = AstarSearch.search(g1, "Tunis", "Tozeur", heuristic);
        System.out.println("▶ Chemin : " + pathStr(pathAStar));
        System.out.printf ("▶ Coût   : %.0f km%n%n", pathCost(pathAStar, g1));

        // ── 2. Comparaison UCS / Best-First / A* ─────────────────────────
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Comparaison des algorithmes         ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Graph gU = buildGraph();
        List<Node> pUCS = UCS.search(gU, "Tunis", "Tozeur");
        System.out.println("UCS        : " + pathStr(pUCS)
                + "  |  Coût : " + (int)pathCost(pUCS, gU) + " km");

        Graph gB = buildGraph();
        List<Node> pBF = BestFirst.search(gB, "Tunis", "Tozeur", heuristic);
        System.out.println("Best-First : " + pathStr(pBF)
                + "  |  Coût : " + (int)pathCost(pBF, gB) + " km");

        Graph gA = buildGraph();
        List<Node> pA = AstarSearch.search(gA, "Tunis", "Tozeur", heuristic);
        System.out.println("A*         : " + pathStr(pA)
                + "  |  Coût : " + (int)pathCost(pA, gA) + " km");

        // ── 3. Extension Q4 ───────────────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   A*  —  Graphe étendu (Q4)          ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Graph g2 = buildGraph();
        g2.addNode("Gabes");
        g2.addNode("ElKef");
        g2.addEdge("Sfax",     "Gabes",   75);
        g2.addEdge("Gabes",    "Gafsa",  130);
        g2.addEdge("Tunis",    "ElKef",  170);
        g2.addEdge("ElKef",    "Kairouan", 110);

        Map<String, Double> h2 = new HashMap<>(heuristic);
        h2.put("Gabes", 180.0);
        h2.put("ElKef", 320.0);

        List<Node> pExt = AstarSearch.search(g2, "Tunis", "Tozeur", h2);
        System.out.println("▶ Chemin : " + pathStr(pExt));
        System.out.printf ("▶ Coût   : %.0f km%n%n", pathCost(pExt, g2));

        // ── 4. Test heuristique inadmissible h(Gafsa)=500 ────────────────
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Test h inadmissible — h(Gafsa)=500 ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        Graph g3 = buildGraph();
        Map<String, Double> hBad = new HashMap<>(heuristic);
        hBad.put("Gafsa", 500.0);
        List<Node> pBad = AstarSearch.search(g3, "Tunis", "Tozeur", hBad);
        System.out.println("▶ Chemin : " + pathStr(pBad));
        System.out.printf ("▶ Coût   : %.0f km%n", pathCost(pBad, g3));
    }
}