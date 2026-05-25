public class DSAHashEntry 
{
    private String key;
    private Object value;
    private int state; // 0 = free, 1 = used, 2 = previously used
    
    public DSAHashEntry() 
    {
        this.key = "";
        this.value = null;
        this.state = 0; // free
    }
    
    // Getters and setters
    public String getKey() 
    {
        return key; 
    }
    public Object getValue() 
    {
        return value; 
    }
    public int getState() 
    {
        return state; 
    }
    
    public void setKey(String key) 
    {
        this.key = key;
    }
    public void setValue(Object value) 
    {
        this.value = value;
    }
    public void setState(int state)
    {
        this.state = state; 
    }
}
