package src.philosophers;

public class Philosophoers extends Thread {

    SimulationContext simulationContext;
    // each philo has and id
    private int phId;
    // flag to check if someone died
    private boolean isDead;
    /*
     * each philo has two forks
     * - each one is shared between him and his friends
     * - I guess each time some one will use will decalre that he is usng it
     */
    private Fork leftFork;
    private Fork rightFork;

    // jarida rasmiya 
    private Logger logger;

    // how to check if someone is dead ?? 
    private long lastMeal;

    public Philosophoers(int id, Fork lf, Fork rf, SimulationContext simulationContext) {
        this.phId = id;
        this.leftFork = lf;
        this.rightFork = rf;
        this.isDead = false;
        this.simulationContext = simulationContext;
        this.logger = new Logger();
        this.lastMeal = System.currentTimeMillis();
    }

    public void sleeping(long time) {
        try {

            logger.displayInfo(phId, "is sleeping");
            // faking the sleep hhh
            Thread.sleep(time);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    public void thinking(long time) {
        try {
            logger.displayInfo(phId, "is thinking");

            Thread.sleep(time);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    public void eating(long time) {
        try {
            leftFork.setIsAvailable(false);
            rightFork.setIsAvailable(false);

            logger.displayInfo(phId, "has taken a fork");
            logger.displayInfo(phId, "has taken a fork");
            logger.displayInfo(phId, "is eating");

            Thread.sleep(time);
            this.lastMeal = System.currentTimeMillis();
            leftFork.setIsAvailable(true);
            rightFork.setIsAvailable(true);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    // philosophers routine
    @Override
    public void run()
    {
        while (!this.isDead)
        {

            if ((System.currentTimeMillis() - this.lastMeal) > this.simulationContext.getTimeToDie())
            {
                logger.displayInfo(phId, "is dead !");
                this.isDead = true;
                continue;
            }
            
            if (leftFork.getIsAvailable() && rightFork.getIsAvailable())
            {
                this.eating(this.simulationContext.getTimeToEat());
            }
            
            this.thinking(this.simulationContext.getTimeToThink());
            this.sleeping(this.simulationContext.getTimeToSleep());
        }
    }

    public int getPhId() {
        return this.phId;
    }

    public boolean getIsDead() {
        return this.isDead;
    }

    public void setDied() {
        this.isDead = true;
    }

    public String toString() {
        return "ph[" + this.phId + "]: Left[" + this.leftFork.getId()
                + "] Right[" + this.rightFork.getId() + "]";
    }
}
