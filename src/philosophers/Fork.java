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
        this.lock.lock();
    }

    boolean isHeld() {
        return this.lock.isLocked();
    }

    public void release() {
        this.lock.unlock();
    }
}
