public class TimeAnalysis {
    private String label;
    private long[] times;
    private int count;

    public TimeAnalysis(String label, int maxSamples) {
        this.label = label;
        this.times = new long[maxSamples];
        this.count = 0;
    }

    public void add(long time) {
        if (count < times.length) {
            times[count++] = time;
        }
    }

    public double getMeanTime() {
        if (count == 0) return 0;
        long sum = 0;
        for (int i = 0; i < count; i++) {
            sum += times[i];
        }
        return ((double) sum) / count;
    }

    public long getMinTime() {
        if (count == 0) return 0;
        long min = times[0];
        for (int i = 1; i < count; i++) {
            if (times[i] < min) min = times[i];
        }
        return min;
    }

    public long getMaxTime() {
        if (count == 0) return 0;
        long max = times[0];
        for (int i = 1; i < count; i++) {
            if (times[i] > max) max = times[i];
        }
        return max;
    }

    public double getMinMean999Confidence() {
        double mean = getMeanTime();
        double stdDev = getStdDev();
        return mean - 4.0 * stdDev / Math.sqrt(count);
    }

    public double getMaxMean999Confidence() {
        double mean = getMeanTime();
        double stdDev = getStdDev();
        return mean + 4.0 * stdDev / Math.sqrt(count);
    }

    private double getStdDev() {
        double mean = getMeanTime();
        double sumSq = 0;
        for (int i = 0; i < count; i++) {
            sumSq += Math.pow(times[i] - mean, 2);
        }
        return Math.sqrt(sumSq / count);
    }

    public String getLabel() {
        return label;
    }
}