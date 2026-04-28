import java.util.Arrays;

public class Experiment {
    private final Sorter sorter;
    private final Searcher searcher;

    public Experiment(Sorter sorter, Searcher searcher) {
        this.sorter = sorter;
        this.searcher = searcher;
    }

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);

        long startTime = System.nanoTime();

        if (type.equalsIgnoreCase("basic")) {
            sorter.basicSort(copy);
        } else if (type.equalsIgnoreCase("advanced")) {
            sorter.advancedSort(copy);
        } else {
            System.out.println("Unknown sorting type: " + type);
        }

        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public long measureSearchTime(int[] arr, int target) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        sorter.advancedSort(copy);

        long startTime = System.nanoTime();
        searcher.search(copy, target);
        long endTime = System.nanoTime();

        return endTime - startTime;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};

        System.out.println("Sorting and Searching Algorithm Analysis");
        System.out.println("----------------------------------------");

        for (int size : sizes) {
            int[] randomArray = sorter.generateRandomArray(size);
            int[] sortedArray = sorter.generateSortedArray(size);

            int target = size / 2;

            System.out.println("\nArray size: " + size);

            System.out.println("Random array:");
            long bubbleRandomTime = measureSortTime(randomArray, "basic");
            long quickRandomTime = measureSortTime(randomArray, "advanced");
            long binaryRandomTime = measureSearchTime(randomArray, target);

            System.out.println("Bubble Sort time: " + bubbleRandomTime + " ns");
            System.out.println("Quick Sort time: " + quickRandomTime + " ns");
            System.out.println("Binary Search time: " + binaryRandomTime + " ns");

            System.out.println("\nSorted array:");
            long bubbleSortedTime = measureSortTime(sortedArray, "basic");
            long quickSortedTime = measureSortTime(sortedArray, "advanced");
            long binarySortedTime = measureSearchTime(sortedArray, target);

            System.out.println("Bubble Sort time: " + bubbleSortedTime + " ns");
            System.out.println("Quick Sort time: " + quickSortedTime + " ns");
            System.out.println("Binary Search time: " + binarySortedTime + " ns");

            if (quickRandomTime < bubbleRandomTime) {
                System.out.println("Result: Quick Sort was faster on random data.");
            } else {
                System.out.println("Result: Bubble Sort was faster on random data.");
            }
        }
    }
}