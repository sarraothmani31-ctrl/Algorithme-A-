package tp7;

public class Node {
    public String name;
    public double g; // coût réel depuis la source
    public double h; // heuristique (injectée depuis table externe)
    public double f; // f = g + h
    public Node parent;

    public Node(String name) {
        this.name   = name;
        this.g      = Double.MAX_VALUE;
        this.h      = 0;
        this.f      = Double.MAX_VALUE;
        this.parent = null;
    }

    // h est injecté depuis une table externe → pas de valeur en dur ici
    public void setH(double h) {
        this.h = h;
    }

    @Override
    public String toString() {
        return name;
    }
}