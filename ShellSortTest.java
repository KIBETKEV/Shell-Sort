import java.util.Arrays;

public class ShellSortTest {

    public static void main(String[] args) {
        System.out.println("--- S1a: int[] Test ---");
        int[] intArray = {34, 7, 23, 32, 5, 62};
        shellSort(intArray);
        System.out.println(Arrays.toString(intArray));

        System.out.println("\n--- S1b: long[] Test ---");
        long[] longArray = {103L, 12L, 55L, 98L, 1L, 77L};
        shellSort(longArray);
        System.out.println(Arrays.toString(longArray));

        System.out.println("\n--- S1c: double[] Test ---");
        double[] doubleArray = {9.2, 4.4, 5.5, 3.3, 8.8};
        shellSort(doubleArray);
        System.out.println(Arrays.toString(doubleArray));

        System.out.println("\n--- S1d: String[] Test ---");
        String[] stringArray = {"pear", "apple", "orange", "banana", "kiwi"};
        shellSort(stringArray);
        System.out.println(Arrays.toString(stringArray));
    }

    // Overloaded ShellSort methods
    public static void shellSort(int[] array) {
        int n = array.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = array[i];
                int j;
                for (j = i; j >= gap && array[j - gap] > temp; j -= gap) {
                    array[j] = array[j - gap];
                }
                array[j] = temp;
            }
        }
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

    public static void shellSort(double[] array) {
        int n = array.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                double temp = array[i];
                int j;
                for (j = i; j >= gap && array[j - gap] > temp; j -= gap) {
                    array[j] = array[j - gap];
                }
                array[j] = temp;
            }
        }
    }

    public static void shellSort(String[] array) {
        int n = array.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                String temp = array[i];
                int j;
                for (j = i; j >= gap && array[j - gap].compareTo(temp) > 0; j -= gap) {
                    array[j] = array[j - gap];
                }
                array[j] = temp;
            }
        }
    }
}