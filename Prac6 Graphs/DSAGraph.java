import java.util.*;

public class DSAGraph {
    private LinkedList<DSAGraphNode> vertices;

    public DSAGraph() {
        vertices = new LinkedList<DSAGraphNode>();
    }

    public void addNode(String label) {
        if (!hasNode(label)) {
            vertices.add(new DSAGraphNode(label));
            // Maintain alphabetical order
            vertices.sort((a, b) -> a.getLabel().compareTo(b.getLabel()));
        }
    }

    public boolean hasNode(String label) {
        return getNode(label) != null;
    }

    public DSAGraphNode getNode(String label) {
        for (DSAGraphNode node : vertices) {
            if (node.getLabel().equals(label)) {
                return node;
            }
        }
        return null;
    }

    public void deleteNode(String label) {
        DSAGraphNode nodeToRemove = getNode(label);
        if (nodeToRemove != null) {
            // Remove all edges pointing to this node
            for (DSAGraphNode node : vertices) {
                node.removeEdge(nodeToRemove);
            }
            // Remove the node itself
            vertices.remove(nodeToRemove);
        }
    }

    public void addEdge(String label1, String label2) {
        DSAGraphNode node1 = getNode(label1);
        DSAGraphNode node2 = getNode(label2);

        if (node1 == null || node2 == null) {
            throw new IllegalArgumentException("One or both nodes don't exist");
        }

        node1.addEdge(node2);
        node2.addEdge(node1); // Undirected graph
    }

    public void deleteEdge(String label1, String label2) {
        DSAGraphNode node1 = getNode(label1);
        DSAGraphNode node2 = getNode(label2);

        if (node1 != null && node2 != null) {
            node1.removeEdge(node2);
            node2.removeEdge(node1); // Undirected graph
        }
    }

    public void displayAsList() {
        System.out.println("\nAdjacency List:");
        for (DSAGraphNode node : vertices) {
            System.out.print(node.getLabel() + " | ");
            for (DSAGraphNode adj : node.getAdjacent()) {
                System.out.print(adj.getLabel() + " ");
            }
            System.out.println();
        }
    }

    public void displayAsMatrix() {
        System.out.println("\nAdjacency Matrix:");
        // Print header
        System.out.print("  ");
        for (DSAGraphNode node : vertices) {
            System.out.print(" " + node.getLabel());
        }
        System.out.println();

        // Print matrix
        for (DSAGraphNode node1 : vertices) {
            System.out.print(node1.getLabel() + " ");
            for (DSAGraphNode node2 : vertices) {
                System.out.print(node1.getAdjacent().contains(node2) ? " 1" : " 0");
            }
            System.out.println();
        }
    }

    private void resetVisited() {
        for (DSAGraphNode node : vertices) {
            node.setVisited(false);
        }
    }
    
    //Reference : Alogortihm from the practical Worksheet Provided

    public DSAQueue breadthFirstSearch(String startLabel) {
        // T = Queue to store traversal pairs (v, w)
        DSAQueue traversalPairs = new DSAQueue(100); // Adjust size as needed
        // Q = Queue for BFS processing
        DSAQueue processingQueue = new DSAQueue(100);
        
        // Clear all visited flags
        resetVisited();
        
        // Get starting vertex
        DSAGraphNode v = getNode(startLabel);
        if (v == null) return traversalPairs;
        
        // Mark v as visited and enqueue
        v.setVisited(true);
        processingQueue.enqueue(v);
        
        while (!processingQueue.isEmpty()) {
            v = (DSAGraphNode) processingQueue.dequeue();
            
            // Process adjacent nodes
            for (DSAGraphNode w : v.getAdjacent()) {
                if (!w.getVisited()) {
                    // Add (v, w) pair to traversal output
                    traversalPairs.enqueue(v);
                    traversalPairs.enqueue(w);
                    
                    // Mark as visited and enqueue
                    w.setVisited(true);
                    processingQueue.enqueue(w);
                }
            }
        }
        
        return traversalPairs;
    }
    
    //Reference : Alogortihm from the practical Worksheet Provided

    public DSAQueue depthFirstSearch(String startLabel) {
        // T = Queue to store traversal pairs (v, w)
        DSAQueue traversalPairs = new DSAQueue(100);
        // S = Stack for DFS processing
        DSAStack processingStack = new DSAStack(100);
        
        // Clear all visited flags
        resetVisited();
        
        // Get starting vertex
        DSAGraphNode v = getNode(startLabel);
        if (v == null) return traversalPairs;
        
        // Mark v as visited and push onto stack
        v.setVisited(true);
        processingStack.push(v);
        
        while (!processingStack.isEmpty()) {
            // Inner while loop for unvisited adjacent nodes
            while (true) {
                DSAGraphNode w = getNextUnvisitedAdjacent(v);
                if (w == null) break;
                
                // Add (v, w) pair to traversal output
                traversalPairs.enqueue(v);
                traversalPairs.enqueue(w);
                
                // Mark as visited and push onto stack
                w.setVisited(true);
                processingStack.push(w);
                v = w;
            }
            
            v = (DSAGraphNode) processingStack.pop();
        }
        
        return traversalPairs;
    }

    // Helper method to find next unvisited adjacent node
    private DSAGraphNode getNextUnvisitedAdjacent(DSAGraphNode node) {
        for (DSAGraphNode adj : node.getAdjacent()) {
            if (!adj.getVisited()) {
                return adj;
            }
        }
        return null;
    }
}
