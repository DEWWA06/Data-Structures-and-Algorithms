import java.util.NoSuchElementException;

// DSATreeNode class 
class DSATreeNode 
{
    private String key;
    private Object value;
    private DSATreeNode left;
    private DSATreeNode right;

    public DSATreeNode(String key, Object value) 
    {
        if (key == null) 
        {
            throw new IllegalArgumentException("Key cannot be null");
        }
        this.key = key;
        this.value = value;
        this.left = null;
        this.right = null;
    }

    public void setKey(String key)
{
    this.key = key;
}

public void setValue(Object value)
{
    this.value = value;
}

    public String getKey() 
    {
    	return key; 
    }
    public Object getValue() 
    {
    	return value; 
    }
    public DSATreeNode getLeft() 
    {
    	return left; 
    }
    public void setLeft(DSATreeNode node) 
    { 
    	left = node; 
    }
    public DSATreeNode getRight() 
    { 
    	return right; 
    }
    public void setRight(DSATreeNode node) 
    { 
    	right = node; 
    }
}

// Binary Search Tree using DSATreeNode
public class DSABinarySearchTree 
{
    private DSATreeNode root;

    public DSABinarySearchTree() 
    {
        root = null;
    }

    public void insert(String key, Object value) 
    {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        root = insertRec(root, key, value);
    }

    private DSATreeNode insertRec(DSATreeNode curr, String key, Object value) 
    {
        if (curr == null) 
        {
            return new DSATreeNode(key, value);
        }
        if (key.compareTo(curr.getKey()) < 0) 
        {
            curr.setLeft(insertRec(curr.getLeft(), key, value));
        }
        else if (key.compareTo(curr.getKey()) > 0) 
        {
            curr.setRight(insertRec(curr.getRight(), key, value));
        } 
        else 
        {
            throw new IllegalArgumentException("Duplicate key: " + key);
        }
        return curr;
    }

    public Object find(String key) 
    {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        return findRec(root, key);
    }

    private Object findRec(DSATreeNode curr, String key) 
    {
        if (curr == null) throw new NoSuchElementException("Key not found: " + key);
        if (key.equals(curr.getKey())) return curr.getValue();
        else if (key.compareTo(curr.getKey()) < 0) return findRec(curr.getLeft(), key);
        else return findRec(curr.getRight(), key);
    }

    public void delete(String key) 
    {
        if (key == null) throw new IllegalArgumentException("Key cannot be null");
        root = deleteRec(root, key);
    }

    
    private DSATreeNode deleteRec(DSATreeNode curr, String key) 
    {
        if (curr == null)
        throw new NoSuchElementException("Key not found: " + key);

        if (key.compareTo(curr.getKey()) < 0) 
        {
            curr.setLeft(deleteRec(curr.getLeft(), key));
        } 
        else if (key.compareTo(curr.getKey()) > 0) 
        {
            curr.setRight(deleteRec(curr.getRight(), key));
        } 
        else 
        {
            // Node with only one child or no child
            if (curr.getLeft() == null) return curr.getRight();
            else if (curr.getRight() == null) return curr.getLeft();

            // Node with two children:
            // Get the in-order successor (smallest in the right subtree)
            DSATreeNode minNode = findMin(curr.getRight());

            // Copy successor's data to current node
            curr.setKey(minNode.getKey());
            curr.setValue(minNode.getValue());

            // Delete the in-order successor
            curr.setRight(deleteRec(curr.getRight(), minNode.getKey()));
        }
        return curr;
    }


    public DSATreeNode findMin(DSATreeNode curr) 
    {
        if (curr == null) throw new NoSuchElementException("Tree is empty");
        while (curr.getLeft() != null) 
        {
            curr = curr.getLeft();
        }
        return curr;
    }

    public Object min() 
    {
        return findMin(root).getKey();
    }

    public Object max() 
    {
        if (root == null) throw new NoSuchElementException("Tree is empty");
        DSATreeNode curr = root;
        while (curr.getRight() != null) 
        {
            curr = curr.getRight();
        }
        return curr.getKey();
    }

    public int height() 
    {
        return heightRec(root);
    }

    private int heightRec(DSATreeNode curr) 
    {
        if (curr == null) return -1;
        return 1 + Math.max(heightRec(curr.getLeft()), heightRec(curr.getRight()));
    }


    public double balance()
    {
        if (root == null) return 100.0;  //Empty tree is fully balanced

        int totalNodes = countNodes(root);
        double totalImbalance = sumImbalance(root);

        int treeHeight = heightRec(root);
        if (treeHeight <= 0) return 100.0;  // Tree of height 0 or less is 100% balanced

        // Average imbalance per node compared to max possible imbalance (tree height)
        double averageImbalance = totalImbalance / totalNodes;
        double balancePercentage = (1 - (averageImbalance / treeHeight)) * 100;

        return Math.max(0, Math.min(100, balancePercentage));  // Clamp to 0–100%
    }

    private double sumImbalance(DSATreeNode node)
    {
        if (node == null)
        return 0;

        int leftHeight = heightRec(node.getLeft());
        int rightHeight = heightRec(node.getRight());
        double currentImbalance = Math.abs(leftHeight - rightHeight);

        return currentImbalance + sumImbalance(node.getLeft()) + sumImbalance(node.getRight());
    }

    private int countNodes(DSATreeNode node)
    {
        if (node == null)
        return 0;
        return 1 + countNodes(node.getLeft()) + countNodes(node.getRight());
    }


    private double findMaxImbalance(DSATreeNode node)
    {
        if (node == null)
        return 0;

        int leftHeight = heightRec(node.getLeft());
        int rightHeight = heightRec(node.getRight());
        double currentImbalance = Math.abs(leftHeight - rightHeight);

        double leftMax = findMaxImbalance(node.getLeft());
        double rightMax = findMaxImbalance(node.getRight());

        return Math.max(currentImbalance, Math.max(leftMax, rightMax));
    }

    public void inorder() 
    {
        System.out.print("Inorder: ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(DSATreeNode curr) 
    {
        if (curr != null) 
        {
            inorderRec(curr.getLeft());
            System.out.print("(" + curr.getKey() + ": " + curr.getValue() + ")");
            inorderRec(curr.getRight());
        }
    }

    public void preorder() 
    {
        System.out.print("Preorder: ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(DSATreeNode curr) 
    {
        if (curr != null) 
        {
            System.out.print("(" + curr.getKey() + ": " + curr.getValue() + ")");
            preorderRec(curr.getLeft());
            preorderRec(curr.getRight());
        }
    }

    public void postorder() 
    {
        System.out.print("Postorder: ");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(DSATreeNode curr) 
    {
        if (curr != null) 
        {
            postorderRec(curr.getLeft());
            postorderRec(curr.getRight());
            System.out.print("(" + curr.getKey() + ": " + curr.getValue() + ")");
        }
    }
}
