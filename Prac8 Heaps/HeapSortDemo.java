import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class HeapSortDemo {
    private static DSAHeap heap;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Heap and HeapSort Implementation ===");
        System.out.println("Data Structures and Algorithms - Practical 8");

        initializeHeap();
        runMenuSystem();

        scanner.close();
    }

    private static void initializeHeap() {
        heap = new DSAHeap(7000); // Initialize with capacity for 7000 entries
    }

    private static void runMenuSystem() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = getValidatedIntegerInput("Enter your choice (1-6): ", 1, 6);

            switch (choice) {
                case 1:
                    loadDataFromCSV();
                    break;
                case 2:
                    displaySortedData();
                    break;
                case 3:
                    addNewElement();
                    break;
                case 4:
                    removeTopElement();
                    break;
                case 5:
                    displayCurrentHeap();
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting program...");
                    break;
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Load data from CSV file");
        System.out.println("2. Display sorted data (HeapSort)");
        System.out.println("3. Add new element to heap");
        System.out.println("4. Remove top element from heap");
        System.out.println("5. Display current heap contents");
        System.out.println("6. Exit program");
        System.out.println("==============================");
    }

    private static int getValidatedIntegerInput(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.printf("Please enter a number between %d and %d.\n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static void loadDataFromCSV() {
        System.out.print("\nEnter CSV filename [Default: RandomNames7000.csv]: ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) {
            filename = "RandomNames7000.csv";
        }

        loadDataFromCSV(filename);
    }

    private static int countValidLines(File file) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(file));
        int count = 0;
        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(",", 2);
            if (parts.length >= 2) {
                try {
                    Integer.parseInt(parts[0].trim());
                    count++;
                } catch (NumberFormatException e) {
                    // Skip invalid lines
                }
            }
        }
        reader.close();
        return count;
    }

    private static void displaySortedData() {
        if (heap == null || heap.getCount() == 0) {
            System.out.println("Heap is empty. Please load data first.");
            return;
        }

        DSAHeapEntry[] entries = new DSAHeapEntry[heap.getCount()];
        System.arraycopy(heap.getHeapArray(), 0, entries, 0, heap.getCount());

        DSAHeap tempHeap = new DSAHeap(entries.length);
        tempHeap.heapify(entries);
        tempHeap.heapSort();
        DSAHeapEntry[] sortedArray = tempHeap.getHeapArray();

        System.out.println("\n===== Sorted Data (Ascending Order) =====");
        System.out.printf("Total elements: %d\n", sortedArray.length);
        System.out.println("\nFirst 10 entries (lowest priority):");
        printEntries(sortedArray, 0, Math.min(10, sortedArray.length));

        System.out.println("\nLast 10 entries (highest priority):");
        printEntries(sortedArray, Math.max(0, sortedArray.length - 10), sortedArray.length);
    }

    private static void printEntries(DSAHeapEntry[] entries, int start, int end) {
        for (int i = start; i < end; i++) {
            System.out.printf("%6d: %-20s (Priority: %d)\n",
                i + 1, entries[i].getValue(), entries[i].getPriority());
        }
    }

    private static void addNewElement() {
        System.out.println("\n=== Add New Element ===");

        System.out.print("Enter value: ");
        String value = scanner.nextLine();

        int priority = getValidatedIntegerInput("Enter priority (integer): ", Integer.MIN_VALUE, Integer.MAX_VALUE);

        try {
            heap.add(priority, value);
            System.out.println("Element added successfully.");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeTopElement() {
        try {
            DSAHeapEntry removed = heap.remove();
            System.out.println("\nRemoved top element:");
            System.out.printf("Value: %s (Priority: %d)\n", removed.getValue(), removed.getPriority());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayCurrentHeap() {
        if (heap == null || heap.getCount() == 0) {
            System.out.println("Heap is empty.");
            return;
        }

        System.out.println("\n===== Current Heap Contents =====");
        System.out.printf("Total elements: %d\n", heap.getCount());
        System.out.println("(Displaying first 20 elements)");

        DSAHeapEntry[] entries = heap.getHeapArray();
        int displayCount = Math.min(20, heap.getCount());

        for (int i = 0; i < displayCount; i++) {
            System.out.printf("%6d: %-20s (Priority: %d)\n",
                i + 1, entries[i].getValue(), entries[i].getPriority());
        }

        if (heap.getCount() > displayCount) {
            System.out.printf("... and %d more elements\n", heap.getCount() - displayCount);
        }
    }

    // Method to get the current heap (for testing or external access)
    public static DSAHeap getHeap() {
        return heap;
    }

    // Overloaded method to load CSV by filename (for testing)
    public static void loadDataFromCSV(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Error: File not found at " + file.getAbsolutePath());
            return;
        }

        try {
            int validEntries = countValidLines(file);
            if (validEntries == 0) {
                System.out.println("No valid data found in the file.");
                return;
            }

            DSAHeapEntry[] entries = new DSAHeapEntry[validEntries];
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            int index = 0;

            while ((line = reader.readLine()) != null && index < entries.length) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",", 2);
                if (parts.length >= 2) {
                    try {
                        int priority = Integer.parseInt(parts[0].trim());
                        String value = parts[1].trim();
                        entries[index++] = new DSAHeapEntry(priority, value);
                    } catch (NumberFormatException e) {
                        // Skip invalid lines
                    }
                }
            }
            reader.close();

            heap = new DSAHeap(entries.length);
            heap.heapify(entries);

            System.out.printf("Successfully loaded %d entries from %s\n", index, file.getName());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

