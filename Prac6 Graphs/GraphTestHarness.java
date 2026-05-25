import java.util.LinkedList;

public class GraphTestHarness {
    public static void main(String[] args) {
        System.out.println("=== Graph Implementation Test Harness ===");
        
        // Test DSAGraphNode
        testGraphNode();
        
        // Test DSAGraphEdge
        testGraphEdge();
        
        // Test DSAStack and DSAQueue
        testStackAndQueue();
        
        // Test DSAGraph operations
        testGraphOperations();
        
        // Test BFS and DFS traversals
        testTraversals();
        
        System.out.println("\nAll tests completed.");
    }
    
    private static void testGraphNode() {
        System.out.println("\n=== Testing DSAGraphNode ===");
        
        DSAGraphNode nodeA = new DSAGraphNode("A");
        DSAGraphNode nodeB = new DSAGraphNode("B");
        DSAGraphNode nodeC = new DSAGraphNode("C");
        
        // Test basic properties
        assertTrue(nodeA.getLabel().equals("A"), "Node label should be 'A'");
        assertTrue(nodeB.getLabel().equals("B"), "Node label should be 'B'");
        assertFalse(nodeA.getVisited(), "New node should not be visited");
        
        // Test edge management
        nodeA.addEdge(nodeB);
        nodeA.addEdge(nodeC);
        nodeB.addEdge(nodeC);
        
        LinkedList<DSAGraphNode> adjA = nodeA.getAdjacent();
        assertTrue(adjA.size() == 2, "Node A should have 2 adjacent nodes");
        assertTrue(adjA.get(0).getLabel().equals("B"), "First adjacent should be B (sorted)");
        assertTrue(adjA.get(1).getLabel().equals("C"), "Second adjacent should be C (sorted)");
        
        // Test visited flag
        nodeA.setVisited(true);
        assertTrue(nodeA.getVisited(), "Node should be marked as visited");
        
        // Test unvisited neighbor
        DSAGraphNode unvisited = nodeA.getNextUnvisited();
        assertTrue(unvisited == nodeB || unvisited == nodeC, "Should return an unvisited neighbor");
        
        // Test edge removal
        nodeA.removeEdge(nodeB);
        assertTrue(nodeA.getAdjacent().size() == 1, "After removal, node A should have 1 adjacent");
        
        System.out.println("DSAGraphNode tests passed.");
    }
    
    private static void testGraphEdge() {
        System.out.println("\n=== Testing DSAGraphEdge ===");
        
        DSAGraphNode from = new DSAGraphNode("A");
        DSAGraphNode to = new DSAGraphNode("B");
        DSAGraphEdge edge = new DSAGraphEdge(from, to, 5.0);
        
        assertTrue(edge.getFrom().getLabel().equals("A"), "Edge from should be node A");
        assertTrue(edge.getTo().getLabel().equals("B"), "Edge to should be node B");
        assertTrue(edge.getWeight() == 5.0, "Edge weight should be 5.0");
        
        edge.setWeight(7.5);
        assertTrue(edge.getWeight() == 7.5, "Edge weight should update to 7.5");
        
        assertTrue(edge.toString().contains("A -> B"), "toString should show edge direction");
        
        System.out.println("DSAGraphEdge tests passed.");
    }
    
    private static void testStackAndQueue() {
        System.out.println("\n=== Testing DSAStack and DSAQueue ===");
        
        // Test stack
        DSAStack stack = new DSAStack(3);
        assertTrue(stack.isEmpty(), "New stack should be empty");
        
        stack.push("A");
        stack.push("B");
        assertFalse(stack.isEmpty(), "Stack should not be empty after pushes");
        assertTrue(stack.getCount() == 2, "Stack should have 2 items");
        
        Object top = stack.peek();
        assertTrue(top.equals("B"), "Top item should be 'B'");
        
        Object popped = stack.pop();
        assertTrue(popped.equals("B"), "Popped item should be 'B'");
        assertTrue(stack.getCount() == 1, "Stack should have 1 item after pop");
        
        // Test queue
        DSAQueue queue = new DSAQueue(3);
        assertTrue(queue.isEmpty(), "New queue should be empty");
        
        queue.enqueue("X");
        queue.enqueue("Y");
        assertFalse(queue.isEmpty(), "Queue should not be empty after enqueues");
        
        Object front = queue.peek();
        assertTrue(front.equals("X"), "Front item should be 'X'");
        
        Object dequeued = queue.dequeue();
        assertTrue(dequeued.equals("X"), "Dequeued item should be 'X'");
        assertTrue(queue.peek().equals("Y"), "Front item should now be 'Y'");
        
        System.out.println("DSAStack and DSAQueue tests passed.");
    }
    
    private static void testGraphOperations() {
        System.out.println("\n=== Testing DSAGraph Operations ===");
        
        DSAGraph graph = new DSAGraph();
        
        // Test node operations
        graph.addNode("A");
        graph.addNode("B");
        graph.addNode("C");
        
        assertTrue(graph.hasNode("A"), "Graph should have node A");
        assertTrue(graph.hasNode("B"), "Graph should have node B");
        assertFalse(graph.hasNode("D"), "Graph should not have node D");
        
        // Test edge operations
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("A", "C");
        
        DSAGraphNode nodeA = graph.getNode("A");
        assertTrue(nodeA.getAdjacent().size() == 2, "Node A should have 2 edges");
        
        // Test deletion
        graph.deleteEdge("A", "B");
        assertTrue(nodeA.getAdjacent().size() == 1, "Node A should have 1 edge after deletion");
        
        graph.deleteNode("B");
        assertFalse(graph.hasNode("B"), "Node B should be deleted");
        assertTrue(nodeA.getAdjacent().size() == 1, "Node A should still have edge to C");
        
        System.out.println("DSAGraph operation tests passed.");
    }
    
    private static void testTraversals() {
        System.out.println("\n=== Testing Graph Traversals ===");
        
        DSAGraph graph = new DSAGraph();
        
        // Create a sample graph
        graph.addNode("A");
        graph.addNode("B");
        graph.addNode("C");
        graph.addNode("D");
        graph.addNode("E");
        
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("B", "D");
        graph.addEdge("C", "D");
        graph.addEdge("D", "E");
        
        // Test BFS
        System.out.println("Testing BFS from A:");
        DSAQueue bfsResult = graph.breadthFirstSearch("A");
        printTraversal(bfsResult);
        
        // Test DFS
        System.out.println("Testing DFS from A:");
        DSAQueue dfsResult = graph.depthFirstSearch("A");
        printTraversal(dfsResult);
        
        // Test display methods
        System.out.println("Testing display methods:");
        graph.displayAsList();
        graph.displayAsMatrix();
        
        System.out.println("Graph traversal tests completed.");
    }
    
    private static void printTraversal(DSAQueue traversal) {
        System.out.print("Traversal path: ");
        while (!traversal.isEmpty()) {
            DSAGraphNode v = (DSAGraphNode) traversal.dequeue();
            DSAGraphNode w = (DSAGraphNode) traversal.dequeue();
            System.out.print(v.getLabel() + "→" + w.getLabel() + " ");
        }
        System.out.println();
    }
    
    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("Test failed: " + message);
        }
    }
    
    private static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }
}
