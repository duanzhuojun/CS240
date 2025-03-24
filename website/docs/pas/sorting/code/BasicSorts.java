package pas.sorting;

/*
 * OpenDSA Project Distributed under the MIT License
 *
 * Copyright (c) 2011-2016 - Ville Karavirta and Cliff Shaffer
 */

/**
 * Basic n^2 sorting algorithms.
 * 
 * @author CS 240 Instructors and YOUR NAME
 * @version Spring 2025
 */
public class BasicSorts {

  /**
   * Insertion sort the array.
   * 
   * @param items The array to sort
   */
  public static <T extends Comparable<T>> void insertionSort(ArrayWrapper<T> items) {

    for (int i = 1; i < items.length(); i++) { // Insert i'th record
      T cur = items.get(i);
      int j = i;
      for (; (j > 0) && (cur.compareTo(items.get(j - 1)) < 0); j--) {
        items.set(j, items.get(j - 1));
      }

      items.set(j, cur);
    }
  }

  /**
   * Insertion sort just the indicated region of the array.
   * 
   * @param items The array to sort
   * @param start The first index of the region to sort
   * @param end The last index of the region to sort (inclusive)
   */
  public static <T extends Comparable<T>> void insertionSubsort(ArrayWrapper<T> items,
      int start, int end) {

    // TODO Part 2
  }

  /**
   * Selection sort the provided array.
   * 
   * @param items The array to sort
   */
  public static <T extends Comparable<T>> void selectionSort(ArrayWrapper<T> items) {

    for (int i = 0; i < items.length() - 1; i++) { // Select i'th biggest record
      int bigindex = 0; // Current biggest index
      for (int j = 1; j < items.length() - i; j++) { // Find the max value
        if (items.get(j).compareTo(items.get(bigindex)) > 0) { // Found something bigger
          bigindex = j; // Remember bigger index
        }
      }

      items.swap(bigindex, items.length() - i - 1);
    }
  }
}
