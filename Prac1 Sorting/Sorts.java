/*
22714671 - D M Dewasinghe
22713746 - M J Rishon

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
    }//mergeSort()
    private static void mergeSortRecurse(int[] A, int leftIdx, int rightIdx)
    {
    }//mergeSortRecurse()
    private static void merge(int[] A, int leftIdx, int midIdx, int rightIdx)
    {
    }//merge()


    // quickSort - front-end for kick-starting the recursive algorithm
    public static void quickSort(int[] A)
    {
    }//quickSort()
    private static void quickSortRecurse(int[] A, int leftIdx, int rightIdx)
    {
    }//quickSortRecurse()
    private static int doPartitioning(int[] A, int leftIdx, int rightIdx, int pivotIdx)
    {
		return 0;	// TEMP - Replace this when you implement QuickSort
    }//doPartitioning


}//end Sorts calss
