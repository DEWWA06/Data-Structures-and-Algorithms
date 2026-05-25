import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class HeapTestHarness {
    private static final String TEST_CSV = "test_data.csv";
    private static final int TEST_SIZE = 20;

    public static void main(String[] args) {
        System.out.println("=== Heap Implementation Test Harness ===");
        System.out.println("Running comprehensive tests...\n");

        try {
            // 1. Prepare test data
            createTestCSV();
            
            // 2. Test Heap Operations
            testHeapOperations();
            
            // 3. Test CSV Loading
            testCSVLoading();
            
            // 4. Test HeapSort
            testHeapSort();
            
            // 5. Test Edge Cases
            testEdgeCases();
            
            System.out.println("\nAll tests completed successfully!");
        } catch (Exception e) {
            System.out.println("\nTEST FAILED: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Clean up
            new File(TEST_CSV).delete();
        }
    }

    private static void createTestCSV() throws IOException {
        System.out.println("1. Creating test CSV file...");
        FileWriter writer = new FileWriter(TEST_CSV);
        
        // Create test data with random priorities
        for (int i = 0; i < TEST_SIZE; i++) {
            int priority = (int)(Math.random() * 1000);
            writer.write(priority + ",TestValue" + i + "\n");
        }
        writer.close();
        System.out.println("   Created " + TEST_CSV + " with " + TEST_SIZE + " entries");
    }

    private static void testHeapOperations() {
        System.out.println("\n2. Testing Basic Heap Operations...");
        DSAHeap heap = new DSAHeap(10);
        
        // Test add
        System.out.print("   Testing add()... ");
        heap.add(5, "A");
        heap.add(10, "B");
        heap.add(3, "C");
        assert heap.getCount() == 3 : "Add failed - wrong count";
        assert heap.remove().getPriority() == 10 : "Max priority not at root";
        System.out.println("PASSED");
        
        // Test remove
        System.out.print("   Testing remove()... ");
        heap = new DSAHeap(10);
        heap.add(8, "D");
        heap.add(12, "E");
        DSAHeapEntry removed = heap.remove();
        assert removed.getPriority() == 12 : "Remove failed - wrong priority";
        assert heap.getCount() == 1 : "Remove failed - count not decremented";
        System.out.println("PASSED");
        
        // Test heap property
        System.out.print("   Testing heap property... ");
        heap = new DSAHeap(10);
        heap.add(5, "A");
        heap.add(10, "B");
        heap.add(3, "C");
        heap.add(15, "D");
        assert heap.remove().getPriority() == 15 : "Heap property violated";
        System.out.println("PASSED");
    }

    private static void testCSVLoading() {
        System.out.println("\n3. Testing CSV Loading...");
        HeapSortDemo demo = new HeapSortDemo();
        
        System.out.print("   Testing valid CSV load... ");
        demo.loadDataFromCSV(TEST_CSV);
        assert demo.getHeap().getCount() == TEST_SIZE : "CSV load failed - wrong count";
        System.out.println("PASSED");
        
        System.out.print("   Testing invalid file handling... ");
        try {
            demo.loadDataFromCSV("nonexistent.csv");
            System.out.println("FAILED - should throw error");
        } catch (Exception e) {
            System.out.println("PASSED");
        }
    }

    private static void testHeapSort() {
        System.out.println("\n4. Testing HeapSort...");
        DSAHeap heap = new DSAHeap(TEST_SIZE);
        
        // Create test data
        DSAHeapEntry[] testData = new DSAHeapEntry[TEST_SIZE];
        for (int i = 0; i < TEST_SIZE; i++) {
            testData[i] = new DSAHeapEntry((int)(Math.random() * 1000), "Item" + i);
        }
        
        System.out.print("   Testing heapify... ");
        heap.heapify(testData);
        assert heap.getCount() == TEST_SIZE : "Heapify failed - wrong count";
        System.out.println("PASSED");
        
        System.out.print("   Testing heapSort... ");
        heap.heapSort();
        DSAHeapEntry[] sorted = heap.getHeapArray();
        
        // Verify sorted order
        for (int i = 1; i < sorted.length; i++) {
            assert sorted[i-1].getPriority() <= sorted[i].getPriority() : 
                "Sort failed at position " + i;
        }
        System.out.println("PASSED");
    }

    private static void testEdgeCases() {
        System.out.println("\n5. Testing Edge Cases...");
        
        System.out.print("   Testing empty heap... ");
        DSAHeap heap = new DSAHeap(5);
        try {
            heap.remove();
            System.out.println("FAILED - should throw exception");
        } catch (IllegalStateException e) {
            System.out.println("PASSED");
        }
        
        System.out.print("   Testing full heap... ");
        heap = new DSAHeap(2);
        heap.add(1, "A");
        heap.add(2, "B");
        try {
            heap.add(3, "C");
            System.out.println("FAILED - should throw exception");
        } catch (IllegalStateException e) {
            System.out.println("PASSED");
        }
        
        System.out.print("   Testing single element heap... ");
        heap = new DSAHeap(1);
        heap.add(5, "Single");
        assert heap.remove().getValue().equals("Single") : "Single element failed";
        System.out.println("PASSED");
    }
}
