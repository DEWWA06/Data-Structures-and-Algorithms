public class DSAGraphEdge {
    private DSAGraphNode from;
    private DSAGraphNode to;
    private double weight;

    public DSAGraphEdge(DSAGraphNode from, DSAGraphNode to, double weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public DSAGraphNode getFrom() {
        return from;
    }

    public DSAGraphNode getTo() {
        return to;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return from.getLabel() + " -> " + to.getLabel() + " (" + weight + ")";
    }
}
