/*
22714671 - D M Dewasinghe
22713746 - M J N R Fernando

** Software Technology 152
** Class to hold various static sort methods.
*/
class Sorts
{
    // bubble sort
    public static void bubbleSort(int[] A)
    {
        int temp=0;
        //initializing a for loop to to through each iterations
        for(int i=0; i<A.length; i++)
        {
           //initializing a for loop to check the conditions    
            for(int j=0; j<A.length-1-i;j++)
            {
                if(A[j] > A[j+1])
                {
                    temp=A[j];
                    A[j]=A[j+1];
                    A[j+1]=temp;
                }
            }
        }
    }//bubbleSort()

    // selection sort
    public static void selectionSort(int[] A)
    {
        int temp = 0;
        int minIndex = -1;
        //initializing a for loop to go through each iteration
        for(int i=0; i<A.length-1; i++){  
            minIndex=i;
            //initializinng a for loop to check the conditons
            for(int j=i+1; j<A.length; j++){
                if(A[minIndex]>A[j]){
                    minIndex=j;
                }
            }
            temp=A[minIndex];
            A[minIndex]=A[i];
            A[i]=temp;
        }
    }// selectionSort()

    // insertion sort
    public static void insertionSort(int[] A)
    {
        //initializing a for loop to go through each iteration
        for(int i=1; i<A.length; i++){

            int keyIndex = A[i];
            int j=i-1;
            //initializing a while to check whether it satisfies the conditions
            while(j>=0 && A[j]>keyIndex){ 
                A[j+1] = A[j];         
                j--;
            }
            A[j+1]=keyIndex;
        }
    }// insertionSort()


    // mergeSort - front-end for kick-starting the recursive algorithm
    public static void mergeSort(int[] A)
    {
        // call recursive helper with full array bounds
        mergeSortRecurse(A, 0, A.length - 1);
    }//mergeSort()

    private static void mergeSortRecurse(int[] A, int leftIdx, int rightIdx)
    {
        // base case: single element
        if(leftIdx < rightIdx) 
        {
            int mid = leftIdx + (rightIdx - leftIdx) / 2;
            // recursively sort left half
            mergeSortRecurse(A, leftIdx, mid);
            // recursively sort right half
            mergeSortRecurse(A, mid + 1, rightIdx);
            // merge sorted halves
            merge(A, leftIdx, mid, rightIdx);
        }
    }//mergeSortRecurse()

    private static void merge(int[] A, int leftIdx, int midIdx, int rightIdx)
    {
        // sizes of subarrays
        int n1 = midIdx - leftIdx + 1;
        int n2 = rightIdx - midIdx;

        // temp arrays for merging
        int[] left = new int[n1];
        int[] right = new int[n2];

        // copy data to temp arrays
        for(int i = 0; i < n1; i++) left[i] = A[leftIdx + i];
        for(int j = 0; j < n2; j++) right[j] = A[midIdx + 1 + j];

        int i = 0, j = 0;
        int k = leftIdx;

        // merge temp arrays back into A
        while(i < n1 && j < n2)
        {
            if(left[i] <= right[j])
            {
                A[k] = left[i];
                i++;
            }
            else
            {
                A[k] = right[j];
                j++;
            }
            k++;
        }

        // copy remaining elements of left[], if any
        while(i < n1)
        {
            A[k] = left[i];
            i++;
            k++;
        }
        // copy remaining elements of right[], if any
        while(j < n2)
        {
            A[k] = right[j];
            j++;
            k++;
        }
    }//merge()


    // quickSortLeftPivot - leftmost element as pivot
    public static void quickSortLeftPivot(int[] A)
    {
        quickSortLeftPivotHelper(A, 0, A.length - 1);
    }

    private static void quickSortLeftPivotHelper(int[] A, int low, int high)
    {
        if(low < high)
        {
            int p = partitionLeftPivot(A, low, high);
            quickSortLeftPivotHelper(A, low, p - 1);
            quickSortLeftPivotHelper(A, p + 1, high);
        }
    }

    private static int partitionLeftPivot(int[] A, int low, int high)
    {
        int pivot = A[low]; // leftmost pivot
        int i = low + 1;
        int j = high;

        while(true)
        {
            while(i <= j && A[i] <= pivot) i++;
            while(i <= j && A[j] > pivot) j--;

            if(i > j) break;

            swap(A, i, j);
        }

        swap(A, low, j);
        return j;
    }


    // quickSortMedianOfThree - pivot is median of left, mid, right
    public static void quickSortMedianOfThree(int[] A)
    {
        quickSortMedianHelper(A, 0, A.length - 1);
    }

    private static void quickSortMedianHelper(int[] A, int low, int high)
    {
        if(low < high)
        {
            int p = partitionMedianOfThree(A, low, high);
            quickSortMedianHelper(A, low, p - 1);
            quickSortMedianHelper(A, p + 1, high);
        }
    }

    private static int partitionMedianOfThree(int[] A, int low, int high)
    {
        int mid = low + (high - low) / 2;

        // sort low, mid, high to find median
        if(A[low] > A[mid]) swap(A, low, mid);
        if(A[low] > A[high]) swap(A, low, high);
        if(A[mid] > A[high]) swap(A, mid, high);

        // use median as pivot by swapping to end
        swap(A, mid, high);

        int pivot = A[high];
        int i = low - 1;

        for(int j = low; j < high; j++)
        {
            if(A[j] <= pivot)
            {
                i++;
                swap(A, i, j);
            }
        }

        swap(A, i + 1, high);
        return i + 1;
    }


    // quickSortRandomPivot - pivot chosen randomly
    public static void quickSortRandomPivot(int[] A)
    {
        quickSortRandomHelper(A, 0, A.length - 1);
    }

    private static void quickSortRandomHelper(int[] A, int low, int high)
    {
        if(low < high)
        {
            int p = partitionRandomPivot(A, low, high);
            quickSortRandomHelper(A, low, p - 1);
            quickSortRandomHelper(A, p + 1, high);
        }
    }

    private static int partitionRandomPivot(int[] A, int low, int high)
    {
        // pick random pivot index
        int pivotIdx = low + (int)(Math.random() * (high - low + 1));
        // move pivot to end
        swap(A, pivotIdx, high);

        int pivot = A[high];
        int i = low - 1;

        for(int j = low; j < high; j++)
        {
            if(A[j] <= pivot)
            {
                i++;
                swap(A, i, j);
            }
        }

        swap(A, i + 1, high);
        return i + 1;
    }

    // utility swap method used in all quick sorts
    private static void swap(int[] A, int i, int j)
    {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }

}// end class Sorts

