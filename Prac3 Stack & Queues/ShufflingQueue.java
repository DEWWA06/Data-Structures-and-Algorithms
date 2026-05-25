import java.util.Random;

public class ShufflingQueue {
    private Object[] queue;  // Store objects of any type
    private int capacity;     // Maximum capacity of the queue
    private int front;        // Index of the front element
    private int rear;         // Index of the rear element
    private int size;         // Current size of the queue

    // Constructor to initialize the ShufflingQueue with a given capacity
    public ShufflingQueue(int capacity) {
        this.capacity = capacity;
        queue = new Object[capacity];  // Initialize queue to hold objects
        front = -1;
        rear = -1;
        size = 0;
    }

    // Method to enqueue an element
    public void enqueue(Object element) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot enqueue.");
        } else {
            if (front == -1) {
                front = 0;  // First element being inserted
            }
            rear = (rear + 1) % capacity;
            queue[rear] = element;  // Insert element at rear
            size++;
        }
    }

    // Method to dequeue an element
    public Object dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return null;
        } else {
            Object item = queue[front];  // Get the item at the front
            front = (front + 1) % capacity;  // Move front pointer
            size--;
            if (size == 0) {
                front = rear = -1;  // Reset if empty
            }
            return item;
        }
    }

    // Method to peek at the front element of the queue
    public Object peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        } else {
            return queue[front];  // Return the front item
        }
    }

    // Method to get the size of the queue
    public int getSize() {
        return size;
    }

    // Method to check if the queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Method to check if the queue is full
    public boolean isFull() {
        return size == capacity;
    }

    // Method to shuffle the queue randomly
    public void shuffle() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot shuffle.");
            return;
        }

        Random rand = new Random();
        // Use the Fisher-Yates shuffle algorithm
        for (int i = size - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);  // Generate random index between 0 and i
            // Swap elements at indices i and j
            Object temp = queue[(front + i) % capacity];
            queue[(front + i) % capacity] = queue[(front + j) % capacity];
            queue[(front + j) % capacity] = temp;
        }
        System.out.println("Queue shuffled.");
    }

    // Method to display the elements of the queue (for testing purposes)
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.print("Queue: ");
        for (int i = 0; i < size; i++) {
            System.out.print(queue[(front + i) % capacity] + " ");
        }
        System.out.println();
    }
}

