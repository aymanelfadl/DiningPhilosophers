package src.dekker;

class Task {
    static int turn = 0;
    static boolean[] flags = { false, false };

    // our Critical Section
    static int counter = 0;

    static public Thread creatThread(int id) {
        return new Thread(() -> {
            int other = 1 - id;

            flags[id] = true;
            while (flags[other]) {
                // if it's my turn i should step back.
                if (turn == other) {
                    flags[id] = false;

                    while (turn == id) {
                        // should wiat for my fiend
                    }
                    // now it's my turn.
                    flags[id] = true;
                }
            }
            // Critical Section.
            System.out.println(id + " :: kan hna");
            counter++;

            turn = other;
            flags[id] = false;
        });
    }
}

public class Main {

    public static void main(String[] args) {
        try {
            Thread t1 = Task.creatThread(0);
            Thread t2 = Task.creatThread(1);
            t1.start();
            t2.start();
            t1.join();
            t2.join();
            System.out.println(Task.counter);
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

}
