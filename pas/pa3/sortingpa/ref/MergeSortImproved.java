package pas.sorting;

/**
 * Improved MergeSort class.
 *
 * @author cs
 * @version 10/30/24
 */

public class MergeSortImproved {

  public static int MERGE_SORT_THRESHOLD = 34;

  /**
   * Merge sort the provided array using an improved merge operation.
   */
  public static <T extends Comparable<T>> void mergeSortHalfSpace(ArrayWrapper<T> items) {

    // Create temp first, so that it is only allocated once
    ArrayWrapper<T> temp = new ArrayWrapper<>((items.length() / 2) + 1);
    mergeSortHalfSpace(items, temp, 0, items.length() - 1);
  }

  /**
   * Recursive helper method for the mergeSortHalfSpace algorithm.
   *
   * @param items The array to sort
   * @param temp Temporary array for merge operation
   * @param left Index of the left end of the region to sort
   * @param right Index of the right end of the region to sort.
   */
  private static <T extends Comparable<T>> void mergeSortHalfSpace(ArrayWrapper<T> items, ArrayWrapper<T> temp, int left,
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
  private static <T extends Comparable<T>> void mergeHalfSpace(ArrayWrapper<T> items, ArrayWrapper<T> temp, int left,
      int mid, int right) {

    // Copy subarray to temp
    int leftSize = mid - left + 1;
    for (int i = 0; i < leftSize; i++) {
      temp.set(i, items.get(left + i)); // Copy left subarray to temp
    }

    int i1 = 0;
    int i2 = mid + 1;

    for (int curr = left; curr <= right; curr++) {
      if (i1 >= leftSize) { // Left subarray exhausted
        items.set(curr, items.get(i2++));
      } else if (i2 > right) { // Right subarray exhausted
        items.set(curr, temp.get(i1++));
      } else if (temp.get(i1).compareTo(items.get(i2)) <= 0) { // Get smaller value
        items.set(curr, temp.get(i1++));
      } else {
        items.set(curr, items.get(i2++));
      }
    }
  }

  /**
   * Merge sort the provided array by using an improved merge operation and
   * switching to insertion sort for small sub-arrays.
   */
  public static <T extends Comparable<T>> void mergeSortAdaptive(ArrayWrapper<T> items) {

    ArrayWrapper<T> temp = new ArrayWrapper<>((items.length() / 2) + 1);
    mergeSortAdaptive(items, temp, 0, items.length() - 1);
  }

  /**
   * Mergesort variation that switches to insertion sort when the input size is
   * less than a certain threshold.
   */
  private static <T extends Comparable<T>> void mergeSortAdaptive(ArrayWrapper<T> items, ArrayWrapper<T> temp, int left,
      int right) {

    // If size of input is less than MERGE_SORT_THRESHOLD, insertion sort the subarray
    if (right - left + 1 <= MERGE_SORT_THRESHOLD) {
      BasicSorts.insertionSubsort(items, left, right);
    } else {
      int mid = (left + right) / 2; // Select midpoint

      mergeSortAdaptive(items, temp, left, mid); // Mergesort first half
      mergeSortAdaptive(items, temp, mid + 1, right); // Mergesort second half

      mergeHalfSpace(items, temp, left, mid, right);
    }
  }

  /**
   * Method to change the threshold.
   *
   * @param threshold threshold to be changed to
   */
  public static void setThreshold(int threshold) {
    MergeSortImproved.MERGE_SORT_THRESHOLD = threshold;
  }

  /**
   * Same as mergeSortAdaptive except public for IntrospectiveSort.
   */
  public static <T extends Comparable<T>> void mergeSubsortAdaptive(ArrayWrapper<T> items, int start, int end) {

    ArrayWrapper<T> temp = new ArrayWrapper<>((items.length() / 2) + 1);
    mergeSortAdaptive(items, temp, start, end);
  }

}
