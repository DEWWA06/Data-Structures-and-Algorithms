import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        DSALinkedList linkedList = new DSALinkedList();
        DSAStack stack = new DSAStack();
        DSAQueue queue = new DSAQueue();

        int mainChoice = -1;

        while (mainChoice != 0) 
        {
            System.out.println("\n========== Main Menu ==========");
            System.out.println("\t1. Linked List Operations");
            System.out.println("\t2. Stack Operations");
            System.out.println("\t3. Queue Operations");
            System.out.println("\t0. Exit");
            System.out.print("Enter your choice: ");

            try 
            {
                mainChoice = sc.nextInt();
                sc.nextLine();

                switch (mainChoice) 
                {
                    case 1:
                        runLinkedListMenu(sc, linkedList);
                        break;
                    case 2:
                        runStackMenu(sc, stack);
                        break;
                    case 3:
                        runQueueMenu(sc, queue);
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose 0–3.");
                }
            }
            catch (InputMismatchException e) 
            {
                System.out.println("Invalid input! Enter a number.");
                sc.nextLine();
            }
        }

        sc.close();
    }

    // ------------------ Linked List Menu ------------------
    private static void runLinkedListMenu(Scanner sc, DSALinkedList list) 
    {
        int choice = -1;

        while (choice != 0) 
        {
            System.out.println("\n--- Linked List Menu ---");
            System.out.println("\t1. Insert at beginning");
            System.out.println("\t2. Insert at end");
            System.out.println("\t3. Remove from beginning");
            System.out.println("\t4. Remove from end");
            System.out.println("\t5. Get first Peak");
            System.out.println("\t6. Get last Peak");
            System.out.println("\t7. Display list");
            System.out.println("\t0. Return to main menu");
            System.out.print("Enter your choice: ");

            try 
            {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) 
                {
                    case 1:
                        System.out.print("Enter value to insert at beginning: ");
                        list.insertFirst(sc.nextLine());
                        break;
                    case 2:
                        System.out.print("Enter value to insert at end: ");
                        list.insertLast(sc.nextLine());
                        break;
                    case 3:
                        System.out.println("Removed: " + list.removeFirst());
                        break;
                    case 4:
                        System.out.println("Removed: " + list.removeLast());
                        break;
                    case 5:
                        System.out.println("First Peak: " + list.peekFirst());
                        break;
                    case 6:
                        System.out.println("Last Peak: " + list.peekLast());
                        break;
                    case 7:
                        System.out.print("List contents: ");
                        list.display();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Invalid option. Choose 0–7.");
                }
            }
            catch (Exception e) 
            {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }

    // ------------------ Stack Menu ------------------
    private static void runStackMenu(Scanner sc, DSAStack stack) 
    {
        int choice = -1;

        while (choice != 0) 
        {
            System.out.println("\n--- Stack Menu ---");
            System.out.println("\t1. Push");
            System.out.println("\t2. Pop");
            System.out.println("\t3. Peek");
            System.out.println("\t4. Check if empty");
            System.out.println("\t5. Display stack");
            System.out.println("\t0. Return to main menu");
            System.out.print("Enter your choice: ");

            try 
            {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) 
                {
                    case 1:
                        System.out.print("Enter value to push: ");
                        stack.push(sc.nextLine());
                        break;
                    case 2:
                        System.out.println("Popped: " + stack.pop());
                        break;
                    case 3:
                        System.out.println("Top element: " + stack.peek());
                        break;
                    case 4:
                        System.out.println("Is empty? " + stack.isEmpty());
                        break;
                    case 5:
                        System.out.print("Stack (top to bottom): ");
                        stack.display();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Invalid option. Choose 0–5.");
                }
            }
            catch (Exception e) 
            {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }

    // ------------------ Queue Menu ------------------
    private static void runQueueMenu(Scanner sc, DSAQueue queue) 
    {
        int choice = -1;

        while (choice != 0) 
        {
            System.out.println("\n--- Queue Menu ---");
            System.out.println("\t1. Enqueue");
            System.out.println("\t2. Dequeue");
            System.out.println("\t3. Peek");
            System.out.println("\t4. Check if empty");
            System.out.println("\t5. Display queue");
            System.out.println("\t0. Return to main menu");
            System.out.print("Enter your choice: ");

            try 
            {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) 
                {
                    case 1:
                        System.out.print("Enter value to enqueue: ");
                        queue.enqueue(sc.nextLine());
                        break;
                    case 2:
                        System.out.println("Dequeued: " + queue.dequeue());
                        break;
                    case 3:
                        System.out.println("Front element: " + queue.peek());
                        break;
                    case 4:
                        System.out.println("Is empty? " + queue.isEmpty());
                        break;
                    case 5:
                        System.out.print("Queue (front to rear): ");
                        queue.display();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Invalid option. Choose 0–5.");
                }
            }
            catch (Exception e) 
            {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        }
    }
}
