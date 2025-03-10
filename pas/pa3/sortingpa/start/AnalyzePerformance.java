package pas.sorting;

import java.util.Random;

/**
 * A class to analyze the performance of sorting algorithms.
 *
 * @author CS 240 Instructors and YOUR NAME
 * @version Spring 2025
 */
public class AnalyzePerformance {

  ////////////////////////////////////////////////////////////////////////////////////////
  // Code to generate arrays for testing (DO NOT MODIFY)

  private static final int SEED = 1234; // Seed for random number generator

  /**
   * Generate an array of the given size, with random values between 0 and size-1.
   *
   * @param size The size of the array to generate
   * @return The generated array
   */
  private static ArrayWrapper<Integer> generateRandom(int size) {
    Random gen = new Random(SEED);
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);

    for (int i = 0; i < size; i++) {
      result.set(i, gen.nextInt(size));
    }

    return result;
  }

  /**
   * Generate an array of the given size, with values in ascending order from 0 to size-1.
   *
   * @param size The size of the array to generate
   * @return The generated array
   */
  private static ArrayWrapper<Integer> generateOrdered(int size) {
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);

    for (int i = 0; i < size; i++) {
      result.set(i, i);
    }

    return result;
  }

  /**
   * Generate an array of the given size, with values in descending order from size-1 to 0.
   *
   * @param size The size of the array to generate
   * @return The generated array
   */
  private static ArrayWrapper<Integer> generateReverse(int size) {
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);

    for (int i = 0; i < size; i++) {
      result.set(i, size - i - 1);
    }

    return result;
  }

  /**
   * Generate an array of the given size, with values in a "worst-case" order for quicksort.
   *
   * @param size The size of the array to generate
   * @return The generated array
   */
  private static ArrayWrapper<Integer> generateEvil(int size) {
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);
    ArrayWrapper<Integer> indices = new ArrayWrapper<>(size);

    for (int i = 0; i < size; i++) {
      indices.set(i, i);
    }

    for (int k = size - 1; k >= 0; k--) {

      // quicksort would select this pivot index.
      int mid = k / 2;

      // so we want to make the value that originated at this index the largest remaining.
      result.set(indices.get(mid), k);

      // quicksort would then perform this swap to move whatever was at mid to the end.
      indices.swap(mid, k);
    }

    return result;
  }

  // End of code to generate arrays for testing
  ////////////////////////////////////////////////////////////////////////////////////////

  private static final int N = 100; // Maximum size of array to test

  /**
   * Example of how to analyze the performance of basic sorts.
   */
  public static void analyzeBasicSorts() {
    System.out.println("n,insertion,selection,merge,quick"); // Print the header

    for (int n = 1; n <= N; n++) {
      ArrayWrapper<Integer> originalData = generateRandom(n); // Keep consistent for all sorts
      ArrayWrapper<Integer> testData;

      // Insertion sort
      testData = ArrayWrapper.copyOf(originalData); // 1. Copy the data
      ArrayWrapper.resetTotalOperations(); // 2. Reset the operation count
      BasicSorts.insertionSort(testData); // 3. Sort the data
      int insertionOperations = ArrayWrapper.getTotalOperations(); // 4. Get the operation count

      // Selection sort
      testData = ArrayWrapper.copyOf(originalData);
      ArrayWrapper.resetTotalOperations();
      BasicSorts.selectionSort(testData);
      int selectionOperations = ArrayWrapper.getTotalOperations();

      // Merge sort
      testData = ArrayWrapper.copyOf(originalData);
      ArrayWrapper.resetTotalOperations();
      MergeSort.mergeSort(testData);
      int mergeOperations = ArrayWrapper.getTotalOperations();

      // Quick sort
      testData = ArrayWrapper.copyOf(originalData);
      ArrayWrapper.resetTotalOperations();
      QuickSort.quickSort(testData);
      int quickOperations = ArrayWrapper.getTotalOperations();

      // Finally, print the results!
      System.out.printf("%d,%d,%d,%d,%d\n",
        n, insertionOperations, selectionOperations, mergeOperations, quickOperations);
    }
  }

  // TODO Write additional methods as needed

  /**
   * Main method to analyze the performance of sorting algorithms.
   *
   * @param args Command-line arguments (unused)
   */
  public static void main(String[] args) {
    analyzeBasicSorts(); // Example; feel free to comment out

    // TODO Put your own code here!
  }
}
