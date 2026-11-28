package src.philosophers;

public class Philosophoers {

    // each philo has and id
    private int id;
    // flag to check if someone died
    private boolean isDead;
    /*
        each philo has two forks
        - each one is shared between him and his friends
        - I guess each time some one will use will decalre that he is usng it
    */
    private Fork leftFork;
    private Fork rightFork;

    public  Philosophoers(int id, Fork lf, Fork rf) {
        this.id = id;
        this.leftFork = lf;
        this.rightFork = rf;
        this.isDead = false;
    }

    public void sleep(long time)
    {
        try {
            System.out.println(time + " " + this.id + " is sleeping");
            //  faking the sleep hhh
            Thread.sleep(time);
        }catch(InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }
    public void think(long time)
    {
        try {
            System.out.println(time + " " + this.id + " is thinking");
            Thread.sleep(time);
        }catch(InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }
    public void eat(long time)
    {
        try {

            if (leftFork.getIsAvailable() && rightFork.getIsAvailable())
            {
                System.out.println(time + " " + this.id + " has taken a fork");
                System.out.println(time + " " + this.id + " has taken a fork");
                System.out.println(time + " " + this.id + " is eating");
                Thread.sleep(time);
            }
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    public int getId() { return  this.id; }
    public boolean getIsDead() { return  this.isDead; }
    public void  setDied() { this.isDead = true; }

    public String toString()
    {
        return "ph[" + this.id + "]: Left[" + this.leftFork.getId() 
        + "] Right[" + this.rightFork.getId() + "]";
    }
}
