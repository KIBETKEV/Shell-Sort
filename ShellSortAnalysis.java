import java.time.LocalDateTime;
import java.util.Random;

public class ShellSortAnalysis {

    public static void main(String[] args) {
        System.out.println("Shell Sort - Time Analysis s2d by Kelvin Ngeno");
        System.out.println("Date and Time: " + LocalDateTime.now());

        // --- S2a: First test for long[]
        //printMeanExecutionTimeGrowthTableLongs(5, 100, 100, 500, 1, 1000);

        // --- S2b: Second run for long[] (comparison)
        // printMeanExecutionTimeGrowthTableLongs(5, 100, 100, 500, 1, 1000);

        // --- S2c: Different sample count or size
        //printMeanExecutionTimeGrowthTableLongs(10, 50, 100, 300, 1, 1000);

        // --- S2d: Larger step increments
         printMeanExecutionTimeGrowthTableLongs(3, 200, 200, 1000, 1, 1000);
    }

    public static void printMeanExecutionTimeGrowthTableLongs(int repetitions, int startSize, int stepSize, int endSize, int min, int max) {
        System.out.printf("%-10s %-15s %-15s %-15s\n", "n", "Mean (ms)", "Min (ms)", "Max (ms)");
        System.out.println("---------------------------------------------------------");

        for (int size = startSize; size <= endSize; size += stepSize) {
            long totalTime = 0;
            long minTime = Long.MAX_VALUE;
            long maxTime = Long.MIN_VALUE;

            for (int r = 0; r < repetitions; r++) {
                long[] data = generateRandomLongArray(size, min, max);

                Stopwatch timer = new Stopwatch();
                shellSort(data);
                long elapsed = timer.elapsedTimeMillis();

                totalTime += elapsed;
                if (elapsed < minTime) minTime = elapsed;
                if (elapsed > maxTime) maxTime = elapsed;
            }

            double meanTime = totalTime / (double) repetitions;
            System.out.printf("%-10d %-15.3f %-15d %-15d\n", size, meanTime, minTime, maxTime);
        }

        System.out.println("---------------------------------------------------------\n");
    }

    public static void shellSort(long[] array) {
        int n = array.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                long temp = array[i];
                int j;
                for (j = i; j >= gap && array[j - gap] > temp; j -= gap) {
                    array[j] = array[j - gap];
                }
                array[j] = temp;
            }
        }
    }

    public static long[] generateRandomLongArray(int size, int min, int max) {
        long[] array = new long[size];
        Random rand = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = rand.nextInt(max - min + 1) + min;
        }
        return array;
    }

    static class Stopwatch {
        private long start;

        public Stopwatch() {
            start = System.currentTimeMillis();
        }

        public long elapsedTimeMillis() {
            return System.currentTimeMillis() - start;
        }
    }
}