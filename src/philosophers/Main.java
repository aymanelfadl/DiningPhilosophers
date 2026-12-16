package philosophers;

public class Main {
    /*
     * - args[0] -> number of philosophers
     * - args[1] -> time to die (ms)
     * - args[2] -> time to eat (ms)
     * - args[3] -> time to sleep (ms)
     * - args[4] -> min meals they need to eat (optional)
     */
    public static void main(String[] args) throws InterruptedException {
        int len = args.length;
        if (len >= 4 && len <= 5) {
            int nPhilo = Integer.parseInt(args[0]);

            SimulationContext configContext = new SimulationContext(
                    Long.parseLong(args[1]),
                    Long.parseLong(args[2]),
                    Long.parseLong(args[3]),
                    len == 5 ? Integer.parseInt(args[4]) : -1);

            Sumilate  sumilate = new Sumilate(configContext);
            sumilate.init(nPhilo);
            sumilate.start();

        } else {
            System.out.println("Err: wrong args");
        }
    }
}
