package tp7;

public class Edge {
    public Node src;
    public Node dest;
    public double weight;

    public Edge(Node src, Node dest, double weight) {
        this.src    = src;
        this.dest   = dest;
        this.weight = weight;
    }
}