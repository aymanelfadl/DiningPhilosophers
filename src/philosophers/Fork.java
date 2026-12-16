package philosophers;

import java.util.concurrent.locks.ReentrantLock;

public class Fork {
    private final int id;
    private final ReentrantLock lock = new ReentrantLock();

    public  Fork(int id)
    {
        this.id = id;
    }

    public int getId() {
        return  this.id;
    }

    public void acquire() {
        lock.lock();
    }

    public void release() {
        lock.unlock();
    }
}
