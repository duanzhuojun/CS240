package pas.sorting;

import java.util.Random;

/**
 * Sequence generators for testing sort algorithms.
 *
 * @author CS 240 Instructors
 * @version 3/2024
 *
 */
public class Generators {

  private static Random gen;

  /**
   * Generate a random sequence of Integers with the indicated size. The entries in the resulting
   * sequence will be drawn from all possible integers with equal probability.
   */
  public static ArrayWrapper<Integer> generateRandom(int size) {
    if (gen == null) {
      gen = new Random();
    }
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);

    for (int i = 0; i < size; i++) {
      result.set(i, gen.nextInt());
    }
    return result;
  }

  /**
   * Generate a sequence of Integers with the indicated size. The entries in the resulting sequence
   * will be in the range 0 to size-1.
   */
  public static ArrayWrapper<Integer> generateOrdered(int size) {
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);
    for (int i = 0; i < size; ++i) {
      result.set(i, i);
    }
    return result;
  }

  /**
   * Generate a worst-case input array for quicksort.
   */
  public static ArrayWrapper<Integer> generateEvil(int size) {

    // Space for the result
    ArrayWrapper<Integer> result = new ArrayWrapper<>(size);

    ArrayWrapper<Integer> indices = new ArrayWrapper<>(size);
    for (int i = 0; i < size; i++) {
      indices.set(i, i);
    }

    for (int k = size - 1; k >= 0; k--) {

      // quicksort would select this pivot index.
      int mid = k / 2;

      // so we want to make the value that originated at this index the
      // largest remaining.
      result.set(indices.get(mid), k);

      // quicksort would then perform this swap to move whatever was
      // at mid to the end.
      indices.swap(mid, k);
    }

    return result;
  }
}
