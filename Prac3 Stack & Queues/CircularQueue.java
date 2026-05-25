public class CircularQueue 
{
    private Object[] queue;   // Store objects of any type (e.g., Integer, String)
    private int front, rear, size, capacity;

    // Constructor to initialize the CircularQueue with a given capacity
    public CircularQueue(int capacity) 
    {
        this.capacity = capacity;
        queue = new Object[capacity];   // Initialize queue to hold objects
        front = -1;
        rear = -1;
        size = 0;
    }

    // Method to enqueue an element
    public void enqueue(Object element) 
    {
        if (isFull()) 
        {
            System.out.println("Queue is full. Cannot enqueue.");
        }
        else 
        {
            if (front == -1) 
            {
                front = 0;  // First element being inserted
            }
            rear = (rear + 1) % capacity;
            queue[rear] = element;  // Insert element at rear
            size++;
        }
    }

    // Method to dequeue an element
    public Object dequeue() 
    {
        if (isEmpty()) 
        {
            System.out.println("Queue is empty. Cannot dequeue.");
            return null;
        }
        else 
        {
            Object item = queue[front];  // Get the item at the front
            front = (front + 1) % capacity;  // Move front pointer
            size--;
            if (size == 0) 
            {
                front = rear = -1;  // Reset if empty
            }
            return item;
        }
    }

    // Method to peek at the front element of the queue
    public Object peek() 
    {
        if (isEmpty()) 
        {
            System.out.println("Queue is empty.");
            return null;
        }
        else 
        {
            return queue[front];  // Return the front item
        }
    }

    // Method to get the size of the queue
    public int getSize() 
    {
        return size;
    }

    // Method to check if the queue is empty
    public boolean isEmpty() 
    {
        return size == 0;
    }

    // Method to check if the queue is full
    public boolean isFull() 
    {
        return size == capacity;
    }
}

