package tp7;

import java.util.*;

public class Graph {
    public Map<String, Node>       nodes     = new HashMap<>();
    public Map<String, List<Edge>> adjacency = new HashMap<>();

    public void addNode(String name) {
        nodes.put(name, new Node(name));
        adjacency.put(name, new ArrayList<>());
    }

    public void addEdge(String srcName, String destName, double weight) {
        Node src  = nodes.get(srcName);
        Node dest = nodes.get(destName);
        adjacency.get(srcName).add(new Edge(src, dest, weight));
        adjacency.get(destName).add(new Edge(dest, src, weight)); // graphe non-orienté
    }

    public Node getNode(String name) {
        return nodes.get(name);
    }

    public List<Edge> getNeighbors(String name) {
        return adjacency.getOrDefault(name, new ArrayList<>());
    }
}