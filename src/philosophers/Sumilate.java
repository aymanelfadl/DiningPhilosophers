package src.philosophers;

import java.util.ArrayList;
import java.util.List;

public class Sumilate {

    final long timeToEat;
    final long timeToSleep;
    final long timeToThink;
    final long timeToDie;
    final int minMeals;
    // so this is our table right ?
    // but now for each one we should give him a Two Forks
    List<Philosophoers> philosophoers;

    public Sumilate(
            final long timeToDie,
            final long timeToEat,
            final long timeToSleep,
            final int minMeals) {
        this.timeToDie = timeToDie;
        this.timeToEat = timeToEat;
        this.timeToSleep = timeToSleep;
        this.timeToThink = timeToSleep;
        this.minMeals = minMeals;
        

        this.philosophoers = new ArrayList<Philosophoers>();
    }

    public void init(final int nPhilo) {

        Fork[] forks = new Fork[nPhilo - 1];
        // here i will create just the forks than i will assign them
        for (int i = 0; i < nPhilo - 1; i++) {
            forks[i] = new Fork(i);
        }

        // so here we install the acctual philos but we need Forks;
        int i = 0;
        while (i < nPhilo) {
            int lFork = i;
            int rtFork = i + 1;
            
            // setting face to face
            Philosophoers ph1 = new Philosophoers(
                    i,
                    forks[lFork],
                    forks[rtFork]);

            Philosophoers ph2 = new Philosophoers(
                    i,
                    forks[rtFork],
                    forks[lFork]);

            this.philosophoers.add(ph1);
            this.philosophoers.add(ph2);
        }
        for (Philosophoers p : this.philosophoers)
        {
            System.out.println(p);
        }
    }
}
