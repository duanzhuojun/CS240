package pas.sorting;

/**
 * Improved MergeSort class.
 */

public class MergeSortImproved {

  public static int MERGE_SORT_THRESHOLD = 100;

  /**
   * Merge sort the provided array using an improved merge operation.
   */
  public static <T extends Comparable<T>> void mergeSortHalfSpace(T[] items) {
    @SuppressWarnings("unchecked")
    T[] temp = (T[]) new Comparable[(items.length + 1) / 2];
    mergeSortHalfSpace(items, temp, 0, items.length - 1);
  }

  /**
   * Recursive helper method for the merge sort algorithm.
   *
   * @param items The array to sort
   * @param temp Temporary array for merge operation
   * @param left Index of the left end of the region to sort
   * @param right Index of the right end of the region to sort.
   */
  private static <T extends Comparable<T>> void mergeSortHalfSpace(T[] items, T[] temp, int left,
      int right) {

    if (left >= right) { // List has one record
      return;
    }

    int mid = (left + right) / 2; // Select midpoint

    mergeSortHalfSpace(items, temp, left, mid); // Mergesort first half
    mergeSortHalfSpace(items, temp, mid + 1, right); // Mergesort second half

    mergeHalfSpace(items, temp, left, mid, right);
  }

  /**
   * Merge two sorted sub-arrays.
   */
  private static <T extends Comparable<T>> void mergeHalfSpace(T[] items, T[] temp, int left,
      int mid, int right) {

    int leftSize = mid - left + 1;
    for (int i = 0; i < leftSize; i++) {
      temp[i] = items[left + i]; // Copy left subarray to temp
    }

    int i1 = 0;
    int i2 = mid + 1;

    for (int curr = left; curr <= right; curr++) {
      if (i1 >= leftSize) { // Left subarray exhausted
        items[curr] = items[i2++];
      } else if (i2 > right) { // Right subarray exhausted
        items[curr] = temp[i1++];
      } else if (temp[i1].compareTo(items[i2]) <= 0) { // Get smaller value
        items[curr] = temp[i1++];
      } else {
        items[curr] = items[i2++];
      }
    }
  }

  /**
   * Merge sort the provided array by using an improved merge operation and switching to insertion
   * sort for small sub-arrays.
   */
  public static <T extends Comparable<T>> void mergeSortAdaptive(T[] items) {
    @SuppressWarnings("unchecked")
    T[] temp = (T[]) new Comparable[(items.length + 1) / 2];
    mergeSortAdaptive(items, temp, 0, items.length - 1);
  }

  /**
   * Recursive helper method for the merge sort algorithm.
   *
   * @param items The array to sort
   * @param temp Temporary array for merge operation
   * @param left Index of the left end of the region to sort
   * @param right Index of the right end of the region to sort.
   */
  private static <T extends Comparable<T>> void mergeSortAdaptive(T[] items, T[] temp, int left,
      int right) {

    int size = right - left + 1;
    if (size <= MERGE_SORT_THRESHOLD) {
      BasicSorts.insertionSubsort(items, left, right);
      return;
    }

    int mid = (left + right) / 2; // Select midpoint

    mergeSortAdaptive(items, temp, left, mid); // Mergesort first half
    mergeSortAdaptive(items, temp, mid + 1, right); // Mergesort second half

    mergeHalfSpace(items, temp, left, mid, right);
  }

  /**
   * Merge sort the provided sub-array using our improved merge sort. This is the fallback method
   * used by introspective sort.
   */
  public static <T extends Comparable<T>> void mergeSubsortAdaptive(T[] items, int start, int end) {
    @SuppressWarnings("unchecked")
    T[] temp = (T[]) new Comparable[(items.length + 1) / 2];
    mergeSortAdaptive(items, temp, start, end);
  }

}
