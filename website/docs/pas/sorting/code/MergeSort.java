package pas.sorting;

/*
 * OpenDSA Project Distributed under the MIT License
 *
 * Copyright (c) 2011-2016 - Ville Karavirta and Cliff Shaffer
 *
 * Modifications by Nathan Sprague 2016 and Isaac Wang 2025.
 */

/**
 * Merge sort class.
 * 
 * @author CS 240 Instructors and YOUR NAME
 * @version Spring 2025
 */
public class MergeSort {

  /**
   * Merge sort the provided array.
   */
  public static <T extends Comparable<T>> void mergeSort(ArrayWrapper<T> items) {

    // Create the temporary array first, THEN start the recursive process.
    ArrayWrapper<T> temp = new ArrayWrapper<>(items.length());
    mergeSort(items, temp, 0, items.length() - 1);
  }

  /**
   * Recursive helper method for the merge sort algorithm.
   *
   * @param items The array to sort
   * @param temp Temporary array for merge operation
   * @param left Index of the left end of the region to sort
   * @param right Index of the right end of the region to sort. (inclusive)
   */
  private static <T extends Comparable<T>> void mergeSort(ArrayWrapper<T> items,
      ArrayWrapper<T> temp, int left, int right) {

    if (left >= right) { // List has one record
      return;
    }

    int mid = (left + right) / 2; // Select midpoint

    mergeSort(items, temp, left, mid); // Mergesort first half
    mergeSort(items, temp, mid + 1, right); // Mergesort second half

    merge(items, temp, left, mid, right);
  }

  /**
   * Merge two sorted sub-arrays.
   * 
   * @param items The array to sort
   * @param temp Temporary array for merge operation
   * @param left Index of the left end of the region to sort
   * @param mid Index of the midpoint
   * @param right Index of the right end of the region to sort. (inclusive)
   */
  private static <T extends Comparable<T>> void merge(ArrayWrapper<T> items, ArrayWrapper<T> temp,
      int left, int mid, int right) {

    for (int i = left; i <= right; i++) {
      temp.set(i, items.get(i)); // Copy subarray to temp
    }

    int i1 = left;
    int i2 = mid + 1;
    for (int curr = left; curr <= right; curr++) {
      if (i1 == mid + 1) { // Left subarray exhausted
        items.set(curr, temp.get(i2++));
      } else if (i2 > right) { // Right subarray exhausted
        items.set(curr, temp.get(i1++));
      } else if (temp.get(i1).compareTo(temp.get(i2)) <= 0) { // Get smaller value
        items.set(curr, temp.get(i1++));
      } else {
        items.set(curr, temp.get(i2++));
      }
    }
  }
}
