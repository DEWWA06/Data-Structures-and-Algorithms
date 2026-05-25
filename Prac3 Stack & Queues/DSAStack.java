import java.util.EmptyStackException;

public class DSAStack 
{
    private Object[] stack;
    private int top;
    private int capacity;

    public DSAStack(int size) 
    {
        capacity = size;
        stack = new Object[capacity];
        top = -1;
    }

    public boolean isEmpty() 
    {
        return top == -1;
    }

    public boolean isFull() 
    {
        return top == capacity - 1;
    }

    public void push(Object item) 
    {
        if (isFull()) throw new StackOverflowError("Stack is full");
        stack[++top] = item;
    }

    public Object pop() 
    {
        if (isEmpty()) throw new EmptyStackException();
        return stack[top--];
    }

    public Object peek() 
    {
        if (isEmpty()) throw new EmptyStackException();
        return stack[top];
    }

    public int getCount() 
    {  // Fixing the missing method issue
        return top + 1;
    }
}

