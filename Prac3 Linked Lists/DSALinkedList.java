public class DSALinkedList 
{
    private DSAListNode head;
    private DSAListNode tail;

    public DSALinkedList() 
    {
        head = null;
        tail = null;
    }

    public boolean isEmpty() 
    {
        return head == null;
    }

    public void insertFirst(Object value) 
    {
        DSAListNode newNode = new DSAListNode(value);

        if (isEmpty()) 
        {
            head = tail = newNode;
        }
        else 
        {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void insertLast(Object value) 
    {
        DSAListNode newNode = new DSAListNode(value);

        if (isEmpty()) 
        {
            head = tail = newNode;
        }
        else 
        {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public Object removeFirst() 
    {
        if (isEmpty()) 
        {
            throw new RuntimeException("List is empty - cannot remove first.");
        }

        Object value = head.value;

        if (head == tail) 
        {
            head = tail = null;
        }
        else 
        {
            head = head.next;
            head.prev = null;
        }

        return value;
    }

    public Object removeLast() 
    {
        if (isEmpty()) 
        {
            throw new RuntimeException("List is empty - cannot remove last.");
        }

        Object value = tail.value;

        if (head == tail) 
        {
            head = tail = null;
        }
        else 
        {
            tail = tail.prev;
            tail.next = null;
        }

        return value;
    }

    public Object peekFirst() 
    {
        if (isEmpty()) 
        {
            throw new RuntimeException("List is empty - nothing at head.");
        }
        return head.value;
    }

    public Object peekLast() 
    {
        if (isEmpty()) 
        {
            throw new RuntimeException("List is empty - nothing at tail.");
        }
        return tail.value;
    }

    public void display() 
    {
        DSAListNode current = head;

        while (current != null) 
        {
            System.out.print(current.value + " ");
            current = current.next;
        }

        
    }

    // === Private inner class for Node ===
    private class DSAListNode 
    {
        private Object value;
        private DSAListNode next;
        private DSAListNode prev;

        public DSAListNode(Object inValue) 
        {
            value = inValue;
            next = null;
            prev = null;
        }
    }
}
