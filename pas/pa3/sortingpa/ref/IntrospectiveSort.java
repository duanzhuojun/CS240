package pas.sorting;

/**
 * IntrospectiveSort class.
 */

public class IntrospectiveSort {

  /**
   * Sort the provided items using introspective sort.
   */
  public static <T extends Comparable<T>> void introspectiveSort(T[] items) {
    introspectiveSort(items, (int)(2 * Math.floor(Math.log(items.length) / Math.log(2))), 0, items.length - 1);
  }

  /**
   * Recursive helper method for introSort.
   *
   * @param items The items to sort
   * @param left The starting index of the region to sort
   * @param right The ending index of the region to sort.
   */
  private static <T extends Comparable<T>> void introspectiveSort(T[] items, int depthLimit, int left, int right) {
    if (depthLimit <= 0) {
      MergeSortImproved.mergeSubsortAdaptive(items, left, right);
      return;
    }

    int pivotindex = QuickSort.findPivot(items, left, right);

    // curr will be the final position of the pivot item.
    int curr = QuickSort.partition(items, left, right, pivotindex);

    if ((curr - left) > 1) {
      introspectiveSort(items, depthLimit - 1, left, curr - 1); // Sort left partition
    }
    if ((right - curr) > 1) {
      introspectiveSort(items, depthLimit - 1, curr + 1, right); // Sort right partition
    }
  }
}
