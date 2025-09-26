// ShellSort.java
// Author: Kelvin Ngeno
// Date: Sept 25, 2025

public class ShellSort {

    public static void sort(int[] a) {
        int h = 1;
        while (h < a.length / 3) h = 3 * h + 1;
        while (h >= 1) {
            for (int i = h; i < a.length; i++) {
                int temp = a[i];
                int j = i;
                while (j >= h && temp < a[j - h]) {
                    a[j] = a[j - h];
                    j -= h;
                }
                a[j] = temp;
            }
            h /= 3;
        }
    }

    public static void sort(long[] a) {
        int h = 1;
        while (h < a.length / 3) h = 3 * h + 1;
        while (h >= 1) {
            for (int i = h; i < a.length; i++) {
                long temp = a[i];
                int j = i;
                while (j >= h && temp < a[j - h]) {
                    a[j] = a[j - h];
                    j -= h;
                }
                a[j] = temp;
            }
            h /= 3;
        }
    }

    public static void sort(double[] a) {
        int h = 1;
        while (h < a.length / 3) h = 3 * h + 1;
        while (h >= 1) {
            for (int i = h; i < a.length; i++) {
                double temp = a[i];
                int j = i;
                while (j >= h && temp < a[j - h]) {
                    a[j] = a[j - h];
                    j -= h;
                }
                a[j] = temp;
            }
            h /= 3;
        }
    }

    public static <T extends Comparable<T>> void sort(T[] a) {
        int h = 1;
        while (h < a.length / 3) h = 3 * h + 1;
        while (h >= 1) {
            for (int i = h; i < a.length; i++) {
                T temp = a[i];
                int j = i;
                while (j >= h && temp.compareTo(a[j - h]) < 0) {
                    a[j] = a[j - h];
                    j -= h;
                }
                a[j] = temp;
            }
            h /= 3;
        }
    }
}