package pas.sorting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Random;

public class SortTestUtils {

  protected static <T> void assertArrayEquals(ArrayWrapper<T> expected,
      ArrayWrapper<T> actual) {

    assertEquals(expected.length(), actual.length(), "Array lengths differ");
    for (int i = 0; i < expected.length(); i++) {
      assertEquals(expected.get(i), actual.get(i));
    }
  }

  protected static <T> void assertArrayEquals(T[] expected, ArrayWrapper<T> actual) {

    assertEquals(expected.length, actual.length(), "Array lengths differ");
    for (int i = 0; i < expected.length; i++) {
      assertEquals(expected[i], actual.get(i));
    }
  }

  protected static <T> ArrayWrapper<T> copyOf(ArrayWrapper<T> original) {

    ArrayWrapper<T> copy = new ArrayWrapper<>(original.length());
    for (int i = 0; i < original.length(); i++) {
      copy.set(i, original.get(i));
    }
    return copy;
  }

  protected static <T> ArrayWrapper<T> copyOf(T[] original) {

    ArrayWrapper<T> copy = new ArrayWrapper<>(original.length);
    for (int i = 0; i < original.length; i++) {
      copy.set(i, original[i]);
    }
    return copy;
  }

  protected static <T extends Comparable<T>> void sort(ArrayWrapper<T> array) {

    insertionSort(array, 0, array.length() - 1);
  }

  protected static <T extends Comparable<T>> void sort(ArrayWrapper<T> array, int fromIndex,
      int toIndex) {

    insertionSort(array, fromIndex, toIndex - 1);
  }

  protected static <T extends Comparable<T>> void insertionSort(ArrayWrapper<T> array, int fromIndex, int toIndex) {
    for (int i = fromIndex + 1; i <= toIndex; i++) {
      T key = array.get(i);
      int j = i - 1;
      while (j >= fromIndex && array.get(j).compareTo(key) > 0) {
        array.set(j + 1, array.get(j));
        j--;
      }
      array.set(j + 1, key);
    }
  }

  /**
   * Generate a random sequence of integers to sort. This takes a seed for the random number
   * generator, so it will always produce the same sequence if the same key is provided.
   *
   */
  protected static ArrayWrapper<Integer> randomSequence(long seed) {

    Random gen = new Random(seed);
    int size = gen.nextInt(100) + 1;

    ArrayWrapper<Integer> numbers = new ArrayWrapper<>(size);
    for (int i = 0; i < size; i++) {
      numbers.set(i, gen.nextInt(size / 2 + 1)); // Should be plenty of
                                                 // repeats.
      numbers.set(i, numbers.get(i) * 1000 - 500); // important for stability
                                                   // tests.
    }
    return numbers;
  }

  /**
   * Helper method to check that a sorting algorithm places the provided keys in the correct order.
   */
  protected static void checkSortOrdering(ArrayWrapper<Integer> numbers, Sorter<Integer> sorter) {

    ArrayWrapper<Integer> copy = copyOf(numbers);
    sort(copy);
    sorter.sort(numbers);
    for (int i = 0; i < numbers.length(); i++) {
      assertEquals(copy.get(i), numbers.get(i));
    }
  }

  protected static void checkSortStability(ArrayWrapper<Integer> numbers, Sorter<Integer> sorter) {

    ArrayWrapper<Integer> copy = copyOf(numbers);
    sort(copy);
    sorter.sort(numbers);
    for (int i = 0; i < numbers.length(); i++) {
      assertTrue(copy.get(i) == numbers.get(i));
    }
  }
}
