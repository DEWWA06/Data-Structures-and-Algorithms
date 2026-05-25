public class DSAStack 
{
    private DSALinkedList list;

    public DSAStack() 
    {
        list = new DSALinkedList();
    }

    public boolean isEmpty() 
    {
        return list.isEmpty();
    }

    public void push(Object item) 
    {
        list.insertFirst(item);
    }

    public Object pop() 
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
