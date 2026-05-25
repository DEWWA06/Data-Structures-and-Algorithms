import java.util.Scanner;
import java.util.InputMismatchException;

public class prac2TestHarness
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do
        {
            System.out.println("\n***************Select an operation***************");
            System.out.println("1. Iterative Factorial");
            System.out.println("2. Recursive Factorial");
            System.out.println("3. Iterative Fibonacci");
            System.out.println("4. Recursive Fibonacci");
            System.out.println("5. Find Greatest Common Divisor");
            System.out.println("6. Convert Decimal to Base");
            System.out.println("7. Towers of Hanoi");
            System.out.println("8. Exit");
            System.out.println("****************************************************");

            try 
            {
                System.out.println("\nEnter choice: ");
                choice = sc.nextInt();
                System.out.println("****************************************************");
                
                switch (choice) 
                {
                    case 1:
                        System.out.println("Enter number: ");
                        int num = sc.nextInt();
                        if(num < 0)
                        {
                            throw new IllegalArgumentException("Number must be non-negative.");
                        }
                        if(num > 20)
                        {
                            throw new StackOverFlow("Number must be between 1-21");
                        }
                        
                        System.out.println("Factorial is: " + prac2.calcFactorial(num));
                        break;

                    case 2:
                        System.out.println("Enter number: ");
                        num = sc.nextInt();
                        if(num < 0)
                        {
                            throw new IllegalArgumentException("Number must be non-negative.");
                        }
                        if(num > 20)
                        {
                            throw new StackOverFlow("Number must be between 1-21");
                        }
                        System.out.println("Factorial is: " + prac2.calcFactorialRecursive(num));
                        break;

                    case 3:
                        System.out.println("Enter number: ");
                        num = sc.nextInt();
                        if(num < 0)
                        {
                            throw new IllegalArgumentException("Number must be non-negative.");
                        }
                        if(num > 45)
                        {
                            throw new StackOverFlow("Number must be between 1-46");
                        }
                        System.out.println("Fibonacci is: " + prac2.fibIterative(num));
                        break;

                    case 4:
                        System.out.println("Enter number: ");
                        num = sc.nextInt();
                        if(num < 0)
                        {
                            throw new IllegalArgumentException("Number must be non-negative.");
                        }
                        if(num > 45)
                        {
                            throw new StackOverFlow("Number must be between 1-46");
                        }
                        System.out.println("Fibonacci is: " + prac2.fibRecursive(num));
                        break;

                    case 5:
                        System.out.println("Enter number one: ");
                        int numOne = sc.nextInt();
                        System.out.print("Enter number two: ");
                        int numTwo = sc.nextInt();
                        System.out.println("Greatest Common Divisor: " + prac2.gcd(numOne, numTwo));
                        break;

                    case 6:
                        System.out.println("Enter number: ");
                        num = sc.nextInt();
                        System.out.println("Enter base (2-16): ");
                        int base = sc.nextInt();
                        if(num < 0 || base < 1 || base > 17)
                        {
                            throw new IllegalArgumentException("Invalid number or base.");
                        }
                        System.out.println("Answer is: " + prac2.numberConversion(num, base)); // Corrected the method name to numberConversion
                        break;

                    case 7:
                        System.out.print("Enter the number of disks: ");
                        int n = sc.nextInt();
                        if (n <= 0) 
                        {
                            throw new IllegalArgumentException("Number of disks must be positive.");
                        }

                        System.out.println("Enter the source tower number: ");
                        int src = sc.nextInt();
                        System.out.println("Enter the destination tower number: ");
                        int dest = sc.nextInt();

                        if (src <= 0 || dest <= 0) 
                        {
                            throw new IllegalArgumentException("Tower numbers must be positive.");
                        }

                        // Calculate the auxiliary tower
                        int aux = 6 - src - dest;

                        System.out.println("Solving Tower of Hanoi with " + n + " disks");
                        System.out.println();

                        // Call the Tower of Hanoi function
                        prac2.towerOfHanoi(n, src, dest, aux);
                        
                        // After solving, just output source and destination tower numbers
                        System.out.println("Source Tower: " + src);
                        System.out.println("Destination Tower: " + dest);

                        break;

                    case 8:
                        System.out.println("Exiting. Thank you :)");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again :(.");
                }
            } 
            catch (StackOverFlow e)
            {
            	System.out.println(e.getMessage());
            }
            catch (InputMismatchException e) 
            {
                System.out.println("Invalid input! Please enter a valid number for the choice.");
                sc.nextLine(); 
            }
            catch (IllegalArgumentException e)
            {
                System.out.println(e.getMessage());
            }
            catch (Exception e) 
            {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); 
            }

        } while (choice != 8);

        sc.close();
    }
}

class StackOverFlow extends Exception 
{
	public StackOverFlow(String message) 
	{
		super(message);
	}
}
