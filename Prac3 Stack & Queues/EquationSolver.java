import java.util.Scanner;
import java.util.EmptyStackException;

public class EquationSolver 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        DSAStack stack = null;
        CircularQueue queue = null;
        ShufflingQueue shufflingQueue = null;

        int size = 0; // Declare 'size' variable here 

        while (true) 
        {
            System.out.println("\nChoose an option:");
            System.out.println("1. Stack Operations");
            System.out.println("2. Shuffling Queue Operations");
            System.out.println("3. Circular Queue Operations");
            System.out.println("4. Solve an Equation");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter number of elements in the stack: ");
                    size = scanner.nextInt(); // Reuse the 'size' variable here
                    stack = new DSAStack(size);

                    for (int i = 0; i < size; i++) 
                    {
                        System.out.print("Enter data " + (i + 1) + ": ");
                        Object value = scanner.next();  // Read any type of input
                        stack.push(value); // Push the value into the stack
                    }
                    stackMenu(scanner, stack);
                break;

                case 2:
                    System.out.print("Enter number of elements in the shuffling queue: ");
                    size = scanner.nextInt();
                    shufflingQueue = new ShufflingQueue(size);

                    // Enqueue elements into the queue
                    for (int i = 0; i < size; i++) 
                    {
                        System.out.print("Enter element " + (i + 1) + ": ");
                        while (!scanner.hasNextDouble()) 
                        {
                            System.out.println("Please enter a valid number.");
                            scanner.next();  // Consume the invalid input
                        }
                        double element = scanner.nextDouble(); // Read the number
                        shufflingQueue.enqueue(element);  // Enqueue the element
                    }
                    ShuffqueueMenu(scanner, shufflingQueue);
                break;
                
                case 3:
                    System.out.print("Enter number of elements in the queue: ");
                    size = scanner.nextInt(); // Reuse the 'size' variable here
                    queue = new CircularQueue(size);

                    
                    for (int i = 0; i < size; i++) 
                    {
                        System.out.print("Enter number for element " + (i + 1) + ": ");
                        while (!scanner.hasNextDouble()) 
                        {
                            System.out.println("Please enter a valid number and try again :(");
                            scanner.next(); // Consume the invalid input
                        }
                        double numValue = scanner.nextDouble(); // Read the number
                        queue.enqueue(numValue); // Enqueue the number
                    }
                    queueMenu(scanner, queue);
                break;
                
                case 4:
                    solveEquation(scanner);
                break;
               
                case 5:
                    System.out.println("Exiting program... Thank You :)");
                    scanner.close();
                return;

                default:
                    System.out.println("Invalid choice. Try again :(");
            }
        }
    }

    public static void stackMenu(Scanner scanner, DSAStack stack) 
    {
        while (true) 
        {
            System.out.println("\n>1. Get the count of stack");
            System.out.println("\t>2. To pop the value");
            System.out.println("\t>3. To get the peek value");
            System.out.println("\t>4. Is empty?");
            System.out.println("\t>5. Is full?");
            System.out.println("\t>6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            switch (choice) 
            {
                case 1:
                    System.out.println("Number of elements in the stack: " + stack.getCount());
                break;
                
                case 2:
                    try 
                    {
                        System.out.println("Popped value: " + stack.pop());
                    }
                    catch (EmptyStackException e) 
                    {
                        System.out.println("Stack is empty.");
                    }
                break;
                
                case 3:
                    try 
                    {
                        System.out.println("Peek value: " + stack.peek());
                    }
                    catch (EmptyStackException e) 
                    {
                        System.out.println("Stack is empty.");
                    }
                break;
                
                case 4:
                    System.out.println(stack.isEmpty() ? "Stack is empty." : "Stack is not empty.");
                break;
                
                case 5:
                    System.out.println(stack.isFull() ? "Stack is full." : "Stack is not full.");
                break;
                
                case 6:
                return;
                
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void ShuffqueueMenu(Scanner scanner, ShufflingQueue queue) 
    {
        while (true) 
        {
            System.out.println("\n>1. Enqueue an element");
            System.out.println("\t>2. Dequeue an element");
            System.out.println("\t>3. Peek the front element");
            System.out.println("\t>4. Get the size of the queue");
            System.out.println("\t>5. Check if the queue is empty");
            System.out.println("\t>6. Check if the queue is full");
            System.out.println("\t>7. Shuffle the queue");
            System.out.println("\t>8. Display the queue");
            System.out.println("\t>9. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            switch (choice) 
            {
                case 1:
                    System.out.print("Enter a number to enqueue: ");
                    while (!scanner.hasNextDouble()) 
                    {
                        System.out.println("Please enter a valid number.");
                        scanner.next();  // Consume the invalid input
                    }
                    double element = scanner.nextDouble();  // Read the number
                    queue.enqueue(element);  // Enqueue the element
                    break;

                case 2:
                    System.out.println("Dequeued element: " + queue.dequeue());  // Dequeue and print
                    break;

                case 3:
                    System.out.println("Front element: " + queue.peek());  // Peek the front element
                    break;

                case 4:
                    System.out.println("Queue size: " + queue.getSize());  // Get the queue size
                    break;

                case 5:
                    System.out.println(queue.isEmpty() ? "Queue is empty." : "Queue is not empty.");
                    break;

                case 6:
                    System.out.println(queue.isFull() ? "Queue is full." : "Queue is not full.");
                    break;

                case 7:
                    queue.shuffle();  // Shuffle the queue
                    break;

                case 8:
                    queue.displayQueue();  // Display the current state of the queue
                    break;

                case 9:
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    
    public static void queueMenu(Scanner scanner, CircularQueue queue) 
    {
        while (true) 
        {
            System.out.println("\n>1. Enqueue an element");
            System.out.println("\t>2. Dequeue an element");
            System.out.println("\t>3. Peek the front element");
            System.out.println("\t>4. Get the size of the queue");
            System.out.println("\t>5. Check if the queue is empty");
            System.out.println("\t>6. Check if the queue is full");
            System.out.println("\t>7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            switch (choice) 
            {
                case 1:
                    System.out.print("Enter a number to enqueue: ");
                    while (!scanner.hasNextDouble()) 
                    {
                        System.out.println("Please enter a valid number.");
                        scanner.next(); // Consume the invalid input
                    }
                    double element = scanner.nextDouble();  // Read the number
                    queue.enqueue(element);  // Enqueue the element
                break;
                
                case 2:
                    System.out.println("Dequeued element: " + queue.dequeue());  // Dequeue and print
                break;
                
                case 3:
                    System.out.println("Front element: " + queue.peek());  // Peek the front element
                break;
                
                case 4:
                    System.out.println("Queue size: " + queue.getSize());  // Get the queue size
                break;
                
                case 5:
                    System.out.println(queue.isEmpty() ? "Queue is empty." : "Queue is not empty.");
                break;
                
                case 6:
                    System.out.println(queue.isFull() ? "Queue is full." : "Queue is not full.");
                break;
                
                case 7:
                return;
                
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
    
    public static void solveEquation(Scanner scanner) 
    {
        System.out.println("Enter an equation :");
        scanner.nextLine();  // Consume the newline
        String expression = scanner.nextLine();

        try 
        {
            // Convert infix expression to postfix and evaluate it
            String postfix = ExpressionSolver.infixToPostfix(expression);
            System.out.println("Postfix expression: " + postfix);

            double result = ExpressionSolver.evaluatePostfix(postfix);
            System.out.println("Result: " + result);
        }
        catch (Exception e) 
        {
            System.out.println("Invalid expression.");
        }
    }
    
}

