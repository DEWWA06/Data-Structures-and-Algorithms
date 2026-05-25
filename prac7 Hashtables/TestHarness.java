public class TestHarness {
    public static void main(String[] args) {
        // Create a new hash table with initial size 5
        DSAHashTable table = new DSAHashTable(5);

        System.out.println("=== DSAHashTable Test Harness ===");

        // -------------------------------------------------
        // Test 1: Insert key-value pairs and retrieve them
        // -------------------------------------------------
        try {
            table.put("apple", "red");
            table.put("banana", "yellow");
            table.put("grape", "purple");

            System.out.println("\nTest 1 - Put and Get:");
            System.out.println("Expect 'red'   => apple:  " + table.get("apple"));
            System.out.println("Expect 'yellow'=> banana: " + table.get("banana"));
            System.out.println("Expect 'purple'=> grape:  " + table.get("grape"));
        } catch (Exception e) {
            System.out.println("Test 1 failed: " + e.getMessage());
        }

        // -------------------------------------------------
        // Test 2: Check if keys exist
        // -------------------------------------------------
        System.out.println("\nTest 2 - hasKey:");
        System.out.println("Expect true  => Has 'apple'?  " + table.hasKey("apple"));
        System.out.println("Expect false => Has 'orange'? " + table.hasKey("orange"));

        // -------------------------------------------------
        // Test 3: Remove a key and verify
        // -------------------------------------------------
        System.out.println("\nTest 3 - Remove:");
        table.remove("banana");
        System.out.println("Removed 'banana' from the table.");
        System.out.println("Expect null  => Get 'banana': " + table.get("banana"));
        System.out.println("Expect false => Has 'banana'? " + table.hasKey("banana"));

        // -------------------------------------------------
        // Test 4: Insert enough keys to trigger resize
        // -------------------------------------------------
        System.out.println("\nTest 4 - Resizing Up:");
        try {
            for (int i = 0; i < 20; i++) {
                table.put("key" + i, "val" + i);
            }
            System.out.println("Inserted 20 items. Hash table resized internally.");
            System.out.println("Expect 'val15' => Get 'key15': " + table.get("key15"));
        } catch (Exception e) {
            System.out.println("Resize test failed: " + e.getMessage());
        }

        // -------------------------------------------------
        // Test 5: Save table to file and reload it
        // -------------------------------------------------
        System.out.println("\nTest 5 - Save and Load from File:");
        String filename = "testHashTable.csv";

        // Save current table to a CSV file
        table.saveToFile(filename);
        System.out.println("Hash table saved to '" + filename + "'.");

        // Load into a new table
        DSAHashTable loadedTable = new DSAHashTable(5);
        loadedTable.loadFromFile(filename);
        System.out.println("Hash table loaded from file.");

        // Check if values were correctly loaded
        System.out.println("Expect 'val5'  => Loaded 'key5':   " + loadedTable.get("key5"));
        System.out.println("Expect 'val0'  => Loaded 'key0':   " + loadedTable.get("key0"));
        System.out.println("Expect 'red'   => Loaded 'apple':  " + loadedTable.get("apple"));
        
        //Display HashTable
        System.out.println("\nLoaded Hash Table:");
        loadedTable.displayHashTable();

        System.out.println("\n=== Test Harness Complete ===");
    }
}

