public class prac2
{
    public static long calcFactorial(int n) 
    {
        long nFact = 1;
        for (int i = n; i >= 2; i--)
        {
            nFact *= i;
        }
        return nFact;
    }
    
    public static long calcFactorialRecursive(int n)
    {
        if (n == 0)
            return 1;
        else
            return n * calcFactorialRecursive(n - 1);
    }
    
    public static int fibIterative(int n)
    {
        int fibVal = 0;
        int currVal = 1;
        int lastVal = 0;
        
        if (n == 0)
            fibVal = 0;
        else if (n == 1)
            fibVal = 1;
        else 
        {
            for (int i = 1; i < n; i++)
            {
                fibVal = currVal + lastVal;
                lastVal = currVal;
                currVal = fibVal;
            }
        }
        return fibVal;
    }
    
    public static int fibRecursive(int n)
    {
        int fibVal = 0;
        
        if (n == 0)
            fibVal = 0;
        else if (n == 1)
            fibVal = 1;
        else 
        {
            fibVal = fibRecursive(n - 1) + fibRecursive(n - 2);
        }
        return fibVal;
    }
    
    //"Greatest Common Divisor" - https://www.baeldung.com/java-greatest-common-divisor
    public static int gcd(int numOne, int numTwo)
    {
        int gcdVal;
        if (numTwo == 0)
            gcdVal = numOne;
        else
        {
            gcdVal = gcd(numTwo, numOne % numTwo); 
        }
        return gcdVal;
    }
    
    //“Converting an Integer to Any Base.” n.d. Bradfieldcs.com. https://bradfieldcs.com/algos/recursion/converting-an-integer-to-a-string/.
    public static String numberConversion(int n, int base)
    {
        // initializing a string to look up for appropriate characters when converting to bases
        String convert = "0123456789ABCDEF";
        String val;

        if (n < base)
        {
            // to pass the value in the string
            return Character.toString(convert.charAt(n));
        }
        else
        {
            // recursively call the function
            val = numberConversion(n / base, base) + convert.charAt(n % base);
        }
        return val;
    }
    
    //"https://stackoverflow.com/questions/10328038/towers-of-hanoi-java-recursion"
    public static void moveDisk(int n, int src, int dest, int level) 
    { 
        String indentation = " ".repeat(level * 4);
        System.out.println(indentation + "Recursion level = " + level); 
        System.out.println(indentation + "Moving disk " + n + " from source " + src + " to destination " + dest );
        System.out.println(indentation + "n = " + n + "," + "src = " + src + "," + "dest = " + dest); 
        System.out.println();
    } 
    
    public static void towerOfHanoi(int n, int src, int dest, int level) 
    { 
        if (n == 1) 
        { 
            moveDisk(n, src, dest, level); 
        } 
        else 
        {
            int temp = 6 - src - dest; // Compute the auxiliary peg (temp)
            towerOfHanoi(n - 1, src, temp, level + 1); // Move n-1 disks from src to temp
            moveDisk(n, src, dest, level); // Move the n'th disk from src to dest
            towerOfHanoi(n - 1, temp, dest, level + 1); // Move n-1 disks from temp to dest
        } 
    }
}

