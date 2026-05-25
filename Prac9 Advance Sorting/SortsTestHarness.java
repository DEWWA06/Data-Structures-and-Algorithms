import java.util.Arrays;

/**
** Testharness to generate various different types of arrays of integers
** and then sort them using various sorts.
**
** Each sort is run REPEATS times, with the first result discarded, 
** and the last REPEATS-1 runs averaged to give the running time.
**
** Author: Andrew Turpin (andrew@cs.curtin.edu.au)
** Date:    August 2004
** Modified: Patrick Peursum
** Date:     Sep 2009
** Updated:  [Current Date]
** Changes: Removed support for QuickSort (middle pivot).
*/
class SortsTestHarness 
{
    /** Number of times to run sorts to get mean time */
    private static final int REPEATS = 4;

    /** Percentage of array elements moved in nearly sorted array */
    private static final double NEARLY_PERCENT = 0.10;

    /** Number of times * n to randomly swap elements for random array */
    private static final int RANDOM_TIMES = 100;

    /**
    ** Prints usage instructions if command line arguments are invalid
    */
    private static void usage() 
    {
        System.out.println(" Usage: java TestHarness n xy [xy ...]");
        System.out.println("        where");
        System.out.println("        n is number of integers to sort");
        System.out.println("        x is one of");
        System.out.println("           b - bubblesort");
        System.out.println("           i - insertion sort");
        System.out.println("           s - selection sort");
        System.out.println("           l - quicksort (left-most pivot)");
        System.out.println("           t - quicksort (median-of-three pivot)");
        System.out.println("           r - quicksort (random pivot)");
        System.out.println("           m - mergesort");
        System.out.println("        y is one of");
        System.out.println("           a - 1..n ascending");
        System.out.println("           d - 1..n descending");
        System.out.println("           r - 1..n in random order");
        System.out.println("           n - 1..n nearly sorted (10% moved)");
    }

    /**
    ** Main method: processes command line arguments, generates arrays,
    ** runs selected sorting algorithms multiple times and outputs average time.
    */
    public static void main(String[] args) 
    {
        if (args.length < 2) {
            usage();
            System.exit(-1);
        }

        // Number of elements to sort
        int n = Integer.parseInt(args[0]);

        // Process each sorting type/array type pair given on command line
        for (int i = 1; i < args.length; i++) 
        {
            String arg = args[i];
            if (arg.length() != 2) {
                usage();
                System.exit(-1);
            }

            char sortType = arg.charAt(0);
            char arrayType = arg.charAt(1);

            System.out.print("Sorting " + n + " elements using ");
      
            // Print selected sort method
            switch(sortType) 
            {
                case 'b': System.out.print("BubbleSort"); break;
                case 's': System.out.print("SelectionSort"); break;
                case 'i': System.out.print("InsertionSort"); break;
                // Removed 'q' case here
                case 'l': System.out.print("QuickSort (left-most pivot)"); break;
                case 't': System.out.print("QuickSort (median-of-three pivot)"); break;
                case 'r': System.out.print("QuickSort (random pivot)"); break;
                case 'm': System.out.print("MergeSort"); break;
                default: 
                    System.out.println("Unsupported sort type " + sortType);
                    usage();
                    System.exit(-1);
            }

            System.out.print(" on ");

            // Print selected array type
            switch(arrayType) 
            {
                case 'a': System.out.println("ascending order array"); break;
                case 'd': System.out.println("descending order array"); break;
                case 'r': System.out.println("random order array"); break;
                case 'n': System.out.println("nearly sorted array"); break;
                default: 
                    System.out.println("Unsupported array type " + arrayType);
                    usage();
                    System.exit(-1);
            }

            // Generate the array based on chosen type
            int[] A = generateArray(n, arrayType);

            double averageTime = 0.0;

            // Repeat the sort REPEATS times (discard first for warm-up/cache)
            for (int repeat = 0; repeat < REPEATS; repeat++) 
            {
                // Clone original array to preserve order for each repeat
                int[] B = A.clone();

                long startTime = System.currentTimeMillis();

                // Call appropriate sorting method
                switch (sortType) 
                {
                    case 'b': Sorts.bubbleSort(B); break;
                    case 's': Sorts.selectionSort(B); break;
                    case 'i': Sorts.insertionSort(B); break;
                    // Removed 'q' case here
                    case 'l': Sorts.quickSortLeftPivot(B); break;
                    case 't': Sorts.quickSortMedianOfThree(B); break;
                    case 'r': Sorts.quickSortRandomPivot(B); break;
                    case 'm': Sorts.mergeSort(B); break;
                    default:
                        // This should never happen due to earlier checks
                        System.out.println("Unsupported sort type " + sortType);
                        System.exit(-1);
                }

                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;

                if (repeat != 0)  // ignore first run to avoid caching effects
                    averageTime += duration;
            }

            averageTime /= (REPEATS - 1);

            System.out.println("Average time: " + averageTime + " ms");
            System.out.println();
        }
    }

    /**
    ** Generates an integer array of size n with elements in the order specified by type
    ** 'a' - ascending, 'd' - descending, 'r' - random, 'n' - nearly sorted (10% moved)
    */
    private static int[] generateArray(int n, char type)
    {
        int[] A = new int[n];

        switch (type) 
        {
            case 'a': // ascending order 1..n
                for (int i = 0; i < n; i++)
                    A[i] = i + 1;
                break;

            case 'd': // descending order n..1
                for (int i = 0; i < n; i++)
                    A[i] = n - i;
                break;

            case 'r': // random order
                for (int i = 0; i < n; i++)
                    A[i] = i + 1;

                // Perform many random swaps to shuffle the array well
                for (int i = 0; i < RANDOM_TIMES * n; i++) 
                {
                    int idx1 = (int)(Math.random() * n);
                    int idx2 = (int)(Math.random() * n);
                    int temp = A[idx1];
                    A[idx1] = A[idx2];
                    A[idx2] = temp;
                }
                break;

            case 'n': // nearly sorted: move about 10% of elements by swapping
                for (int i = 0; i < n; i++)
                    A[i] = i + 1;

                int numMoved = (int)(n * NEARLY_PERCENT);

                for (int i = 0; i < numMoved; i++) 
                {
                    int idx1 = (int)(Math.random() * n);
                    int idx2 = (int)(Math.random() * n);
                    int temp = A[idx1];
                    A[idx1] = A[idx2];
                    A[idx2] = temp;
                }
                break;

            default:
                System.out.println("Unsupported array type " + type);
                usage();
                System.exit(-1);
        }
        return A;
    }
}

