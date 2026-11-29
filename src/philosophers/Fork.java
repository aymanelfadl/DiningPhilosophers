package src.philosophers;

public class Fork {
    private int id;
    private  boolean isAvailable;

    public  Fork(int id)
    {
        this.id = id;
        this.isAvailable = true;
    }

    public int getId() {
        return  this.id;
    }

    public void setIsAvailable(boolean isAvailable)
    {
        this.isAvailable = isAvailable;
    }
    public boolean getIsAvailable()
    {
        return this.isAvailable;
    }
}
