package philosophers;

import java.util.ArrayList;
import java.util.List;

public class Sumilate {

    // so this is our table right ?
    // but now for each one we should give him a Two Forks
    SimulationContext simulationContext;
    List<Philosophoers> philosophoers;

    public Sumilate(SimulationContext simulationContext) {
        this.simulationContext = simulationContext;
        this.philosophoers = new ArrayList<Philosophoers>();
    }

    public void init(final int nPhilo) {

        Fork[] forks = new Fork[nPhilo];
        // here i will create just the forks than i will assign them
        for (int i = 0; i < nPhilo; i++) {
            forks[i] = new Fork(i);
        }

        // so here we install the acctual philos but we need Forks;
        int i = 0;
        while (i < nPhilo) {

            int lFork = (i % forks.length);
            int rtFork = ((i + 1) % forks.length);

            Philosophoers ph = new Philosophoers(
                    i,
                    forks[lFork],
                    forks[rtFork],
                    this.simulationContext);

            this.philosophoers.add(ph);
            i += 1;
        }
        // now we have each philosophoers has its own forks,
        // next we should start sumilation but from where ??
        for (Philosophoers p : this.philosophoers) {
            System.out.println(p);
        }
    }

    private Philosophoers findExpiredPhilosopher() {
        long now = System.currentTimeMillis();
        for (Philosophoers philosopher : this.philosophoers) {
            if (now - philosopher.getLastMeal() >= this.simulationContext.getTimeToDie()) {
                return philosopher;
            }
        }
        return null;
    }

    public void start() throws InterruptedException {
        for (Philosophoers ph : this.philosophoers) {
                ph.start();
        }
        this.monitorDeadlines();
        for (Philosophoers ph : this.philosophoers) {
            ph.join();
        }
    }

    private void monitorDeadlines() throws InterruptedException {
        while (!this.philosophoers.isEmpty() && !this.simulationContext.isStopped()) {
            if (this.allPhilosophersHaveEnoughMeals()) {
                this.simulationContext.stop();
                return;
            }
            Philosophoers expired = this.findExpiredPhilosopher();
            if (expired != null) {
                expired.setDied();
                return;
            }

            Thread.sleep(1);
        }
    }

    private boolean allPhilosophersHaveEnoughMeals() {
        int minMeals = this.simulationContext.getMinMeals();
        if (minMeals < 0) {
            return false;
        }
        for (Philosophoers philosopher : this.philosophoers) {
            if (philosopher.getCompletedMeals() < minMeals) {
                return false;
            }
        }
        return true;
    }
}
