import java.util.NoSuchElementException;

class DSAQueue 
{
    protected Object[] queue;
    protected int front, rear, count, capacity;

    public DSAQueue(int size) 
    {
        capacity = size;
        queue = new Object[capacity];
        front = rear = count = 0;
    }

    public boolean isEmpty() 
    {
        return count == 0;
    }

    public boolean isFull() 
    {
        return count == capacity;
    }

    public void enqueue(Object item) 
    {
        if (isFull()) throw new IllegalStateException("Queue is full");
        queue[rear] = item;
        rear = (rear + 1) % capacity;
        count++;
    }

    public Object dequeue() 
    {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty");
        Object item = queue[front];
        front = (front + 1) % capacity;
        count--;
        return item;
    }

    public Object peek() 
    {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty");
        return queue[front];
    }
}

