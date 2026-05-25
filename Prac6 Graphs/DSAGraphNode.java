import java.util.LinkedList;

public class DSAGraphNode {
    private String label;
    private LinkedList<DSAGraphNode> links;
    private boolean visited;

    public DSAGraphNode(String inLabel) {
        label = inLabel;
        links = new LinkedList<DSAGraphNode>();
        visited = false;
    }

    public String getLabel() {
        return label;
    }

    public LinkedList<DSAGraphNode> getAdjacent() {
        return links;
    }

    public void addEdge(DSAGraphNode node) {
        if (!links.contains(node)) {
            links.add(node);
            // Maintain alphabetical order
            links.sort((a, b) -> a.getLabel().compareTo(b.getLabel()));
        }
    }

    public void removeEdge(DSAGraphNode node) {
        links.remove(node);
    }

    public void setVisited(boolean visited) {
        this.visited = visited;
    }

    public boolean getVisited() {
        return visited;
    }

    public DSAGraphNode getNextUnvisited() {
        for (DSAGraphNode node : links) {
            if (!node.getVisited()) {
                return node;
            }
        }
        return null;
    }
}
