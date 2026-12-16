package philosophers;

import java.util.ArrayDeque;
import java.util.Queue;

public class SimulationContext {

    private final long timeToEat;
    private final long timeToSleep;
    private final long timeToThink;
    private final long timeToDie;
    private final int minMeals;
    private volatile boolean stopped;
    private final Queue<Object> forkRequests = new ArrayDeque<>();

    public boolean isStopped() {
        return this.stopped;
    }

    public synchronized boolean stop() {
        if (this.stopped) {
            return false;
        }
        this.stopped = true;
        this.notifyAll();
        return true;
    }

    synchronized boolean takeForks(Fork left, Fork right) throws InterruptedException {
        Object request = new Object();
        this.forkRequests.add(request);
        try {
            // Every fork acquisition goes through this monitor.
            while (!this.stopped
                    && (this.forkRequests.peek() != request || left.isHeld() || right.isHeld())) {
                this.wait();
            }
            if (this.stopped) {
                return false;
            }
            left.acquire();
            if (left != right) {
                right.acquire();
            }
            return true;
        } finally {
            this.forkRequests.remove(request);
            this.notifyAll();
        }
    }

    synchronized void releaseForks(Fork left, Fork right) {
        if (left != right) {
            right.release();
        }
        left.release();
        this.notifyAll();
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
