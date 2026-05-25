import java.util.InputMismatchException;
import java.util.Scanner;

public class DSAHashTableMenu 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        DSAHashTable table = new DSAHashTable(11); // Starting with a small prime

        int choice = -1;
        do 
        {
            try 
            {
                System.out.println("\n****** DSA Hash Table Menu ******");
                System.out.println("1. Load from file");
                System.out.println("2. Put (Insert key-value)");
                System.out.println("3. Get (Retrieve value by key)");
                System.out.println("4. HasKey (Check if key exists)");
                System.out.println("5. Remove key");
                System.out.println("6. Save to file");
                System.out.println("7. Display Hash Table");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine();  // consume newline

                switch (choice) 
                {
                    case 1:
                        System.out.print("Enter filename to load: ");
                        String loadFile = sc.nextLine();
                        table.loadFromFile(loadFile);
                        System.out.println("Loaded from " + loadFile);
                        break;

                    case 2:
                        System.out.print("Enter key: ");
                        String putKey = sc.nextLine();
                        System.out.print("Enter value: ");
                        String putValue = sc.nextLine();
                        table.put(putKey, putValue);
                        System.out.println("Inserted successfully.");
                        break;

                    case 3:
                        System.out.print("Enter key: ");
                        String getKey = sc.nextLine();
                        Object value = table.get(getKey);
                        if (value != null) 
                        {
                            System.out.println("Value: " + value);
                        }
                        else 
                        {
                            System.out.println("Key not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter key: ");
                        String hasKey = sc.nextLine();
                        System.out.println(table.hasKey(hasKey) ? "Key exists." : "Key does not exist.");
                        break;

                    case 5:
                        System.out.print("Enter key to remove: ");
                        String remKey = sc.nextLine();
                        table.remove(remKey);
                        System.out.println("Removed if existed.");
                        break;

                    case 6:
                        System.out.print("Enter filename to save: ");
                        String saveFile = sc.nextLine();
                        table.saveToFile(saveFile);
                        System.out.println("Saved to " + saveFile);
                        break;
                        
                    case 7:
		        table.displayHashTable();
		        break;
                        
                    case 0:
                        System.out.println("Exiting.");
                        break;

                    default:
                        System.out.println("Invalid option.");
                        break;
                }

            }
            catch (InputMismatchException e) 
            {
                System.out.println("Invalid input. Please enter a number.");
                sc.nextLine();  // clear invalid input
                choice = -1;    // reset choice
            }
            catch (IllegalStateException e) 
            {
                System.out.println("Error: " + e.getMessage());
            }
            catch (Exception e) 
            {
                System.out.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }

        }
        while (choice != 0);

        sc.close();
    }
}
