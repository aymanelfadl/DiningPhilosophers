package philosophers;

public class Logger {

    private long startTime;

    public Logger() {
        this.startTime = System.currentTimeMillis();

    }

    public void displayInfo(int id, String msg) {
        System.out.println(
            System.currentTimeMillis() - this.startTime + " " + id + " " + msg
        );
    }

    public long getStartTime() {
        return this.startTime;
    }
}