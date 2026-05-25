import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DSAHashTable 
{
    private DSAHashEntry[] hashArray;
    private int count;
    private static final double UPPER_LOAD_FACTOR = 0.75;
    private static final double LOWER_LOAD_FACTOR = 0.25;
    private int elementCount;
    
    public DSAHashTable(int initialSize) 
    {
        if (!isPrime(initialSize)) 
        {
            initialSize = getNextPrime(initialSize);
        }
        hashArray = new DSAHashEntry[initialSize];
        for (int i = 0; i < initialSize; i++) 
        {
            hashArray[i] = new DSAHashEntry();
        }
        count = 0;
    }
    
    // Hash function - simple string hash
    private int hash(String key) 
    {
        int hashVal = 0;
        for (int i = 0; i < key.length(); i++) 
        {
            hashVal = (31 * hashVal) + key.charAt(i);
        }
        hashVal %= hashArray.length;
        if (hashVal < 0) 
        {
            hashVal += hashArray.length;
        }
        return hashVal;
    }
    
    // Second hash function for double hashing
    private int hash2(String key) 
    {
        int prime = getPreviousPrime(hashArray.length);
        int hashVal = 0;
        for (int i = 0; i < key.length(); i++) 
        {
            hashVal = (37 * hashVal) + key.charAt(i);
        }
        hashVal = prime - (hashVal % prime);
        return hashVal;
    }
    
    // Find index for a key using double hashing
    private int find(String key) 
    {
        int hashVal = hash(key);
        int stepSize = hash2(key);
        int originalHash = hashVal;
        
        while (hashArray[hashVal].getState() != 0 && !hashArray[hashVal].getKey().equals(key)) 
        {
            hashVal += stepSize;
            hashVal %= hashArray.length;
            
            if (hashVal == originalHash) 
            {
                return -1; // Key not found and table is full
            }
        }
        
        if (hashArray[hashVal].getState() == 0) 
        {
            return -1; // Key not found
        }
        return hashVal; // Key found
    }
    
    // Put a key-value pair into the hash table
    public void put(String key, Object value) 
    {
    if (getLoadFactor() > UPPER_LOAD_FACTOR)
        {
        resize(getNextPrime(hashArray.length * 2));
        }

    int hashVal = hash(key);
    int stepSize = hash2(key);
    int originalHash = hashVal;
    boolean resized = false;

    while (hashArray[hashVal].getState() == 1 && !hashArray[hashVal].getKey().equals(key)) 
    {
        hashVal += stepSize;
        hashVal %= hashArray.length;

        // If we've come full circle, resize and retry
        if (hashVal == originalHash) 
        {
            if (resized) 
            {
                throw new IllegalStateException("Hash table insert failed after resize");
            }
            resize(getNextPrime(hashArray.length * 2));
            put(key, value); // retry after resizing
            return;
        }
    }

    if (hashArray[hashVal].getState() != 1) 
    {
        count++;
    }

    hashArray[hashVal].setKey(key);
    hashArray[hashVal].setValue(value);
    hashArray[hashVal].setState(1);
}
    
    // Get a value by key
    public Object get(String key) 
    {
        int hashVal = find(key);
        if (hashVal == -1) 
        {
            return null;
        }
        return hashArray[hashVal].getValue();
    }
    
    // Check if key exists
    public boolean hasKey(String key) 
    {
        return find(key) != -1;
    }
    
    // Remove a key-value pair
    public void remove(String key) 
    {
        int hashVal = find(key);
        if (hashVal != -1) 
        {
            hashArray[hashVal].setState(2); // previously used
            hashArray[hashVal].setKey("");
            hashArray[hashVal].setValue(null);
            count--;
            
            if (getLoadFactor() < LOWER_LOAD_FACTOR && hashArray.length > 10) 
            {
                resize(getNextPrime(hashArray.length / 2));
            }
        }
    }
    
    // Resize the hash table
    private void resize(int newSize) 
    {
        DSAHashEntry[] oldArray = hashArray;
        hashArray = new DSAHashEntry[newSize];
        
        for (int i = 0; i < newSize; i++) 
        {
            hashArray[i] = new DSAHashEntry();
        }
        
        count = 0;
        
        for (DSAHashEntry entry : oldArray) 
        {
            if (entry.getState() == 1) 
            {
                put(entry.getKey(), entry.getValue());
            }
        }
    }
    
    // Helper methods for prime numbers
    private boolean isPrime(int num) 
    {
        if (num <= 1) return false;
        if (num <= 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;
        for (int i = 5; i * i <= num; i += 6) 
        {
            if (num % i == 0 || num % (i + 2) == 0) 
            {
                return false;
            }
        }
        return true;
    }
    
    private int getNextPrime(int num) 
    {
        while (!isPrime(num)) 
        {
            num++;
        }
        return num;
    }
    
    private int getPreviousPrime(int num) 
    {
        if (num <= 2) return 2;
        num--;
        while (!isPrime(num)) 
        {
            num--;
        }
        return num;
    }
    
    // Calculate current load factor
    private double getLoadFactor() 
    {
        return (double) count / hashArray.length;
    }
    
    // Save to file
    public void saveToFile(String filename) 
    {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) 
        {
            for (DSAHashEntry entry : hashArray) 
            {
                if (entry.getState() == 1) 
                {
                    writer.println(entry.getKey() + "," + entry.getValue().toString());
                }
            }
        }
        catch (IOException e) 
        {
            System.err.println("Error saving hash table to file: " + e.getMessage());
        }
    }
    
    // Load from file
    public void loadFromFile(String filename) 
    {
    try (BufferedReader reader = new BufferedReader(new FileReader(filename)))
    {
        String line;
        while ((line = reader.readLine()) != null) 
        {
            String[] parts = line.split(",", 2);
            if (parts.length == 2) 
            {
                put(parts[0], parts[1]); // put will now resize if needed
            }
        }
    }
    catch (IOException e) 
    {
        System.err.println("Error loading hash table from file: " + e.getMessage());
    }
    }

    // Display the current state of the hash table
	public void displayHashTable() 
	{
	    System.out.println("Index\tState\tKey\tValue");
	    for (int i = 0; i < hashArray.length; i++) 
	    {
		DSAHashEntry entry = hashArray[i];
		String stateStr;
		switch (entry.getState()) 
		{
		    case 0: 
		        stateStr = "EMPTY"; 
		        break;
		    case 1: 
		        stateStr = "USED"; 
		        break;
		    case 2: 
		        stateStr = "DELETED"; 
		        break;
		    default:   
		        stateStr = "UNKNOWN"; 
		        break;
		}

		System.out.printf("%d\t%s\t%s\t%s%n", i, stateStr, entry.getKey() != null ? entry.getKey() : "", entry.getValue() != null ? entry.getValue().toString() : "");
	    }
	}


    
}
