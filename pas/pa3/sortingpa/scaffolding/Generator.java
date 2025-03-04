package pas.sorting;

/**
 * Functional interface for methods that generate arrays of Integers.
 *
 * @author CS 240 Instructors
 * @version Spring 2025
 *
 */
@FunctionalInterface
public interface Generator {

  /**
   * Generate an array of integers.
   *
   * @param size The length of the resulting array
   * @return The populated array
   */
  ArrayWrapper<Integer> generate(int size);
}
