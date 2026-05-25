import java.util.*;

public class GraphMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSAGraph graph = new DSAGraph();
        boolean running = true;

        while (running) {
            System.out.println("\nGraph Operations Menu");
            System.out.println("(a) Add node");
            System.out.println("(b) Delete node");
            System.out.println("(c) Add edge");
            System.out.println("(d) Delete edge");
            System.out.println("(e) Display as list");
            System.out.println("(f) Display as matrix");
            System.out.println("(g) Breadth First Search");
            System.out.println("(h) Depth First Search");
            System.out.println("(x) Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine().toLowerCase();

            try {
                switch (choice) {
                    case "a":
                        System.out.print("Enter node label to add: ");
                        String nodeLabel = sc.nextLine();
                        graph.addNode(nodeLabel);
                        System.out.println("Node " + nodeLabel + " added.");
                        break;
                    case "b":
                        System.out.print("Enter node label to delete: ");
                        String delLabel = sc.nextLine();
                        graph.deleteNode(delLabel);
                        System.out.println("Node " + delLabel + " deleted.");
                        break;
                    case "c":
                        System.out.print("Enter first node label: ");
                        String label1 = sc.nextLine();
                        System.out.print("Enter second node label: ");
                        String label2 = sc.nextLine();
                        graph.addEdge(label1, label2);
                        System.out.println("Edge between " + label1 + " and " + label2 + " added.");
                        break;
                    case "d":
                        System.out.print("Enter first node label: ");
                        String dLabel1 = sc.nextLine();
                        System.out.print("Enter second node label: ");
                        String dLabel2 = sc.nextLine();
                        graph.deleteEdge(dLabel1, dLabel2);
                        System.out.println("Edge between " + dLabel1 + " and " + dLabel2 + " deleted.");
                        break;
                    case "e":
                        graph.displayAsList();
                        break;
                    case "f":
                        graph.displayAsMatrix();
                        break;
                    case "g":
    			System.out.print("Enter starting node for BFS: ");
    			String bfsStart = sc.nextLine();
		    	DSAQueue bfsResult = graph.breadthFirstSearch(bfsStart);
		    	System.out.print("BFS Traversal Path: ");
		    	while (!bfsResult.isEmpty()) {
			DSAGraphNode v = (DSAGraphNode) bfsResult.dequeue();
        		DSAGraphNode w = (DSAGraphNode) bfsResult.dequeue();
        		System.out.print(v.getLabel() + "→" + w.getLabel() + " ");
		    	}
		    	System.out.println();
		   	 break;
		    case "h":
		  	 System.out.print("Enter starting node for DFS: ");
		    	 String dfsStart = sc.nextLine();
		   	 DSAQueue dfsResult = graph.depthFirstSearch(dfsStart);
		    	 System.out.print("DFS Traversal Path: ");
		    	 while (!dfsResult.isEmpty()) {
			 DSAGraphNode v = (DSAGraphNode) dfsResult.dequeue();
			 DSAGraphNode w = (DSAGraphNode) dfsResult.dequeue();
			 System.out.print(v.getLabel() + "→" + w.getLabel() + " ");
		    	 }
		    	 System.out.println();
		    	break;
                    case "x":
                        running = false;
                        System.out.println("Exiting program.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}
