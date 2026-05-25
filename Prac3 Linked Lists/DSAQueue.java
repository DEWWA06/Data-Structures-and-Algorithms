public class DSAQueue 
{
    private DSALinkedList list;

    public DSAQueue() 
    {
        list = new DSALinkedList();
    }

    public boolean isEmpty() 
    {
        return list.isEmpty();
    }

    public void enqueue(Object item) 
    {
        list.insertLast(item);
    }

    public Object dequeue() 
    {
        return list.removeFirst();
    }

    public Object peek() 
    {
        return list.peekFirst();
    }

    public void display() 
    {
        list.display(); // list is your internal DSALinkedList
    }
    
}
