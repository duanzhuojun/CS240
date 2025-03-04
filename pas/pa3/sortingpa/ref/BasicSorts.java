package pas.sorting;

/*
 * OpenDSA Project Distributed under the MIT License
 *
 * Copyright (c) 2011-2016 - Ville Karavirta and Cliff Shaffer
 */

/**
 * Basic n^2 sorting algorithms.
 *
 */
public class BasicSorts {

  /**
   * Insertion sort the array.
   */
  public static <T extends Comparable<T>> void insertionSort(ArrayWrapper<T> items) {

    for (int i = 1; i < items.length(); i++) { // Insert i'th record
      T cur = items.get(i);
      int j = i;
      for (; (j > 0) && (cur.compareTo(items.get(j - 1)) < 0); j--) {
        // items[j] = items[j - 1];
        items.set(j, items.get(j - 1));

      }
      // items[j] = cur;
      items.set(j, cur);
    }
  }

  /**
   * Insertion sort just the indicated region of the array.
   */
  public static <T extends Comparable<T>> void insertionSubsort(ArrayWrapper<T> items, int start, int end) {
    for (int i = start + 1; i < end + 1; i++) {
      T cur = items.get(i);
      int j = i;
      for (; (j > start) && (cur.compareTo(items.get(j - 1)) < 0); j--) {
        // items[j] = items[j - 1];
        items.set(j, items.get(j - 1));
      }
      // items[j] = cur;
      items.set(j, cur);
    }
  }


  /**
   * Selection sort the provided array.
   */
  public static <T extends Comparable<T>> void selectionSort(ArrayWrapper<T> items) {

    for (int i = 0; i < items.length() - 1; i++) { // Select i'th biggest record
      int bigindex = 0; // Current biggest index
      for (int j = 1; j < items.length() - i; j++) { // Find the max value
        if (items.get(j).compareTo(items.get(bigindex)) > 0) { // Found something bigger
          bigindex = j; // Remember bigger index
        }
      }
      // swap(items, bigindex, items.length() - i - 1); // Put it into place
      items.swap(bigindex, items.length() - i - 1);
    }
  }


  /**
   * Swap items i and j in the provided array.
   */
  public static <T extends Comparable<T>> void swap(T[] items, int i, int j) {
    T tmp = items[i];
    items[i] = items[j];
    items[j] = tmp;
  }

}
