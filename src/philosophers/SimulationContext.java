package philosophers;

public class SimulationContext {

    private final long timeToEat;
    private final long timeToSleep;
    private final long timeToThink;
    private final long timeToDie;
    private final int minMeals;
    private volatile boolean stopped;

    public boolean isStopped() {
        return this.stopped;
    }

    public synchronized boolean stop() {
        if (this.stopped) {
            return false;
        }
        this.stopped = true;
        return true;
    }

    public SimulationContext(
            final long timeToDie,
            final long timeToEat,
            final long timeToSleep,
            final int minMeals) {
        this.timeToDie = timeToDie;

        this.timeToEat = timeToEat;
        this.timeToSleep = timeToSleep;
        this.timeToThink = timeToSleep;

        this.minMeals = minMeals;
    }

    public long getTimeToEat() {
        return this.timeToEat;
    }

    public long getTimeToSleep() {
        return this.timeToSleep;
    }

    public long getTimeToThink() {
        return this.timeToThink;
    }

    public long getTimeToDie() {
        return this.timeToDie;
    }

    public int getMinMeals() {
        return this.minMeals;
    }

}
