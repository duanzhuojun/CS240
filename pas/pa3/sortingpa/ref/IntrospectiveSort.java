package pas.sorting;


/**
 * IntrospectiveSort class.
 *
 * @author cs
 * @version 11/1/24
 */

public class IntrospectiveSort {

  /**
   * Sort the provided items using introspective sort.
   */
  public static <T extends Comparable<T>> void introspectiveSort(ArrayWrapper<T> items) {
    introspectiveSort(items, 2 * (int) Math.floor(Math.log(items.length()) / Math.log(2)),
        0, items.length() - 1);
  }

  /**
   * Sort the provided items using introspective sort.
   *
   * @param <T> t
   * @param items array
   * @param depthLimit maximum depth limit
   * @param left leftmost index of sub-array
   * @param right rightmost index of sub-array
   */
  public static <T extends Comparable<T>> void introspectiveSort(ArrayWrapper<T> items, int depthLimit,
      int left, int right) {


    if (depthLimit == 0) {
      MergeSortImproved.mergeSubsortAdaptive(items, left, right);
    } else {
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


}
