import java.util.Arrays;
import java.util.Random;

public class SortComparison {
    private static final Random RANDOM = new Random();

    public static class Counter {
        private long count = 0;
        void inc() { count++; }
        void reset() { count = 0; }
        long get() { return count; }
    }

    private static int[] randomArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = RANDOM.nextInt(1_000_000);
        return a;
    }

    private static void ensureSorted(int[] a, String name) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) throw new IllegalStateException(name + " failed");
        }
    }

    public static void main(String[] args) {
        int[] sizes = {1000, 2000, 5000, 10000};
        int trials = 5;
        Counter c = new Counter();

        for (int n : sizes) {
            long selTime = 0, insTime = 0, bubTime = 0;
            long selComp = 0, insComp = 0, bubComp = 0;

            for (int t = 0; t < trials; t++) {
                int[] base = randomArray(n);
                int[] a = Arrays.copyOf(base, base.length);

                c.reset();
                long start = System.nanoTime();
                SelectionSort.sort(a, c);
                selTime += System.nanoTime() - start;
                selComp += c.get();
                ensureSorted(a, "SelectionSort");

                a = Arrays.copyOf(base, base.length);
                c.reset();
                start = System.nanoTime();
                InsertionSort.sort(a, c);
                insTime += System.nanoTime() - start;
                insComp += c.get();
                ensureSorted(a, "InsertionSort");

                a = Arrays.copyOf(base, base.length);
                c.reset();
                start = System.nanoTime();
                BubbleSort.sort(a, c);
                bubTime += System.nanoTime() - start;
                bubComp += c.get();
                ensureSorted(a, "BubbleSort");
            }

            System.out.println("n = " + n);
            System.out.printf("Selection: time=%.3f ms, comparisons=%.0f%n", selTime / (trials * 1_000_000.0), selComp / (double) trials);
            System.out.printf("Insertion: time=%.3f ms, comparisons=%.0f%n", insTime / (trials * 1_000_000.0), insComp / (double) trials);
            System.out.printf("Bubble:    time=%.3f ms, comparisons=%.0f%n%n", bubTime / (trials * 1_000_000.0), bubComp / (double) trials);
        }
    }
}
