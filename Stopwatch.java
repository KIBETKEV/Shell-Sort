public class Stopwatch {
    private long start;

    public void startWatch() {
        start = System.nanoTime();
    }

    public long elapsedTime() {
        return (System.nanoTime() - start) / 1000; // return microseconds
    }
}