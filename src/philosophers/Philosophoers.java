package philosophers;

public class Philosophoers extends Thread {

    SimulationContext simulationContext;
    // each philo has and id
    private int phId;
    // flag to check if someone died
    private volatile boolean isDead;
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
    // volatile guarantees visibility
    private volatile long lastMeal;
    private volatile int completedMeals;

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

            this.logger.displayInfo(this.phId, "is sleeping");
            // faking the sleep hhh
            Thread.sleep(time);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    public void thinking(long time) {
        try {
            this.logger.displayInfo(this.phId, "is thinking");

            Thread.sleep(time);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    public void eating(long time) {
        Fork first = leftFork.getId() < rightFork.getId() ? leftFork : rightFork;
        Fork second = first == leftFork ? rightFork : leftFork;

        try {
            first.acquire();
            try {
                if (this.simulationContext.isStopped()) {
                    return;
                }
                logger.displayInfo(phId, "has taken a fork");
                if (first == second) {
                    long elapsed = System.currentTimeMillis() - lastMeal;
                    Thread.sleep(Math.max(0, simulationContext.getTimeToDie() - elapsed));
                    checkDeath();
                    return;
                }

                second.acquire();
                try {
                    if (this.simulationContext.isStopped() || this.checkDeath()) {
                        return;
                    }
                    logger.displayInfo(phId, "has taken a fork");
                    this.lastMeal = System.currentTimeMillis();
                    logger.displayInfo(phId, "is eating");
                    Thread.sleep(time);
                    if (!this.simulationContext.isStopped()) {
                        this.completedMeals++;
                    }
                } finally {
                    second.release();
                }
            } finally {
                first.release();
            }
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    private boolean checkDeath() {
        if (!this.isDead && System.currentTimeMillis() - this.lastMeal >= this.simulationContext.getTimeToDie()) {
            this.setDied();
        }
        return this.isDead;
    }

    // philosophers routine
    @Override
    public void run()
    {
        while (!this.simulationContext.isStopped())
        {

            if (this.checkDeath()) {
                break;
            }

            this.eating(this.simulationContext.getTimeToEat());
            if (this.simulationContext.isStopped()) {
                break;
            }
            
            this.thinking(this.simulationContext.getTimeToThink());
            if (this.simulationContext.isStopped()) {
                break;
            }
            this.sleeping(this.simulationContext.getTimeToSleep());
        }
    }

    public int getPhId() {
        return this.phId;
    }

    public long getLastMeal() {
        return this.lastMeal;
    }

    public int getCompletedMeals() {
        return this.completedMeals;
    }

    public boolean getIsDead() {
        return this.isDead;
    }

    public synchronized void setDied() {
        if (this.simulationContext.stop()) {
            this.isDead = true;
            this.logger.displayInfo(this.phId, "died");
        }
    }

    public String toString() {
        return "ph[" + this.phId + "]: Left[" + this.leftFork.getId()
                + "] Right[" + this.rightFork.getId() + "]";
    }
}
