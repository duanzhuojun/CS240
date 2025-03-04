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
    mergeSortHalfSpace(items, 0, items.length() - 1);
  }

  /**
   * Recursive helper method for the mergeSortHalfSpace algorithm.
   *
   * @param items The array to sort
   * @param temp Temporary array for merge operation
   * @param left Index of the left end of the region to sort
   * @param right Index of the right end of the region to sort.
   */
  private static <T extends Comparable<T>> void mergeSortHalfSpace(ArrayWrapper<T> items, int left,
      int right) {

    if (left >= right) { // List has one record
      return;
    }

    int mid = (left + right) / 2; // Select midpoint

    mergeSortHalfSpace(items, left, mid); // Mergesort first half
    mergeSortHalfSpace(items, mid + 1, right); // Mergesort second half

    mergeHalfSpace(items, left, mid, right);

  }

  /**
   * Merge two sorted sub-arrays.
   */
  @SuppressWarnings("unchecked")
  private static <T extends Comparable<T>> void mergeHalfSpace(ArrayWrapper<T> items, int left,
      int mid, int right) {

    // Create a temp array half the size of the subarray
    // T[] temp = (T[]) new Comparable[mid - left + 1];
    ArrayWrapper<T> temp = new ArrayWrapper<>(mid - left + 1);

    int j = 0;
    for (int i = left; i <= mid; i++) {
      // temp[j] = items.get(i); // Copy subarray to temp
      temp.set(j, items.get(i));
      j++;
    }

    int i1 = 0;
    int i2 = mid + 1;

    // Orders the subarray
    for (int curr = left; curr <= right; curr++) {
      if (i1 == temp.length()) { // temp array exhausted
        // items[curr] = items[i2++];
        items.set(curr, items.get(i2++));
      } else if (i2 > right) { // Right subarray exhausted
        // items[curr] = temp[i1++];
        items.set(curr, items.get(i1++));
       // } else if (temp[i1].compareTo(items[i2]) <= 0) { // Get smaller value
      } else if (temp.get(i1).compareTo(items.get(i2)) <= 0) { // Get smaller value
        // items[curr] = temp[i1++];
        items.set(curr, items.get(i1++));
      } else {
        // items[curr] = items[i2++];
        items.set(curr, items.get(i2++));
      }
    }
  }




  /**
   * Merge sort the provided array by using an improved merge operation and
   * switching to insertion sort for small sub-arrays.
   */
  public static <T extends Comparable<T>> void mergeSortAdaptive(ArrayWrapper<T> items) {
    mergeSortAdaptive(items, 0, items.length() - 1);
  }

  /**
   * Mergesort variation that switches to insertion sort when the input size is
   * less than a certain threshold.
   */
  private static <T extends Comparable<T>> void mergeSortAdaptive(ArrayWrapper<T> items, int left,
      int right) {

    // If size of input is less than MERGE_SORT_THRESHOLD, insertion sort the subarray
    if (right - left + 1 <= MERGE_SORT_THRESHOLD) {
      BasicSorts.insertionSubsort(items, left, right);
    } else {
      int mid = (left + right) / 2; // Select midpoint

      mergeSortAdaptive(items, left, mid); // Mergesort first half
      mergeSortAdaptive(items, mid + 1, right); // Mergesort second half

      mergeHalfSpace(items, left, mid, right);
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
    // TODO
    // You will need to call the insertion sort method from BasicSorts.java:
    //   insertionSort(T[] items, int start, int end)
    if (end - start + 1 <= MERGE_SORT_THRESHOLD) {
      BasicSorts.insertionSubsort(items, start, end);
    } else {
      int mid = (start + end) / 2; // Select midpoint

      mergeSortAdaptive(items, start, mid); // Mergesort first half
      mergeSortAdaptive(items, mid + 1, end); // Mergesort second half

      mergeHalfSpace(items, start, mid, end);
    }


  }

}
