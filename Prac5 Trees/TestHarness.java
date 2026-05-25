public class TestHarness {
    public static void main(String[] args) {
        DSABinarySearchTree tree = new DSABinarySearchTree();

        System.out.println("===== Test Harness: DSABinarySearchTree =====");

        // 1. Insert test keys
        System.out.println("\nInserting nodes:");
        tree.insert("d", "D");
        tree.insert("b", "B");
        tree.insert("f", "F");
        tree.insert("a", "A");
        tree.insert("c", "C");
        tree.insert("e", "E");
        tree.insert("g", "G");

        // 2. Display traversals
        System.out.println("\nTraversals:");
        tree.inorder();
        tree.preorder();
        tree.postorder();

        // 3. Test find
        System.out.println("\nSearching for key 'c': " + tree.find("c"));
        System.out.println("Searching for key 'g': " + tree.find("g"));

        // 4. Display tree height
        System.out.println("\nTree height: " + tree.height());

        // 5. Test max/min
        System.out.println("Minimum key: " + tree.min());
        System.out.println("Maximum key: " + tree.max());

        // 6. Display balance
        System.out.println("Tree balance: " + tree.balance() + "%");

        // 7. Delete a node
        System.out.println("\nDeleting node with key 'f'");
        tree.delete("f");
        tree.inorder();

        // 8. Recheck balance
        System.out.println("Tree balance after deletion: " + tree.balance() + "%");

        // 9. Attempting to delete nonexistent key (should throw exception)
        try {
            System.out.println("\nTrying to delete nonexistent key 'z'");
            tree.delete("z");
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("\n===== End of Test =====");
    }
}

