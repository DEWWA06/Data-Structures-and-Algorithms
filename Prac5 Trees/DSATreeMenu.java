import java.util.Scanner;
import java.util.NoSuchElementException;

public class DSATreeMenu 
{
    public static void main(String[] args) 
    {
        DSABinarySearchTree tree = new DSABinarySearchTree();
        Scanner sc = new Scanner(System.in);
        boolean done = false;

        while (!done) 
        {
            System.out.println("\n--- DSABinarySearchTree Menu ---");
            System.out.println("1. Add Node");
            System.out.println("2. Search for a Key");
            System.out.println("3. Remove a Key");
            System.out.println("4. Display Inorder");
            System.out.println("5. Display Preorder");
            System.out.println("6. Display Postorder");
            System.out.println("7. Tree Height");
            System.out.println("8. Maximum Key");
            System.out.println("9. Minimum Key");
            System.out.println("10. Display Tree Balance");
            System.out.println("11. Exit");
            System.out.print("Choose option (1-11): ");

            try 
            {
                int option = Integer.parseInt(sc.nextLine());

                switch (option) 
                {
                    case 1:
                        System.out.print("Enter key to insert: ");
                        String key = sc.nextLine();
                        if (key.isEmpty()) throw new IllegalArgumentException("Key cannot be empty.");
                        System.out.print("Enter value: ");
                        String value = sc.nextLine();
                        tree.insert(key, value);
                        System.out.println("Inserted successfully.");
                        break;

                    case 2:
                        System.out.print("Enter key to search: ");
                        String findKey = sc.nextLine();
                        if (findKey.isEmpty()) throw new IllegalArgumentException("Key cannot be empty.");
                        Object found = tree.find(findKey);
                        System.out.println("Found value: " + found);
                        break;

                    case 3:
                        System.out.print("Enter key to delete: ");
                        String delKey = sc.nextLine();
                        if (delKey.isEmpty()) throw new IllegalArgumentException("Key cannot be empty.");
                        tree.delete(delKey);
                        System.out.println("Deleted successfully.");
                        break;

                    case 4:
                        tree.inorder();
                        break;

                    case 5:
                        tree.preorder();
                        break;

                    case 6:
                        tree.postorder();
                        break;

                    case 7:
                        System.out.println("Tree height: " + tree.height());
                        break;

                    case 8:
                        System.out.println("Maximum key: " + tree.max());
                        break;

                    case 9:
                        System.out.println("Minimum key: " + tree.min());
                        break;

                    case 10:
                        // Display tree balance percentage
                        System.out.println("Tree balance: " + tree.balance() + "%");
                        break;

                    case 11:
                        done = true;
                        System.out.println("Exiting. Bye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose between 1-11.");
                }
            } 
            catch (NumberFormatException e) 
            {
                System.out.println("Invalid input. Please enter a valid number.");
            } 
            catch (IllegalArgumentException | NoSuchElementException e) 
            {
                System.out.println("Error: " + e.getMessage());
            } 
            catch (Exception e) 
            {
                System.out.println("Unexpected error occurred.");
            }
        }

        sc.close();
    }
}

