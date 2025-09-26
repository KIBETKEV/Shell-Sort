import java.util.Random;

public class ArrayUtility {
    private static final Random random = new Random();

    public static int[] generateIntArray(int size, int min, int max) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt((max - min) + 1) + min;
        }
        return array;
    }

    public static long[] generateLongArray(int size, long min, long max) {
        long[] array = new long[size];
        for (int i = 0; i < size; i++) {
            array[i] = min + (long)(random.nextDouble() * (max - min));
        }
        return array;
    }

    public static double[] generateDoubleArray(int size, double min, double max) {
        double[] array = new double[size];
        for (int i = 0; i < size; i++) {
            array[i] = min + (random.nextDouble() * (max - min));
        }
        return array;
    }

    public static String[] generateStringArray(int size, int minLen, int maxLen) {
        String[] array = new String[size];
        for (int i = 0; i < size; i++) {
            array[i] = randomString(minLen, maxLen);
        }
        return array;
    }

    private static String randomString(int minLen, int maxLen) {
        int len = minLen + random.nextInt(maxLen - minLen + 1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            char c = (char) ('a' + random.nextInt(26));
            sb.append(c);
        }
        return sb.toString();
    }
}