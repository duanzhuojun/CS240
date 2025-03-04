import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Arrays;
import java.util.Random;

public class SortTestUtils {
  
  /**
   * Generate a random sequence of integers to sort. This takes a seed for the
   * random number generator, so it will always produce the same sequence if the
   * same key is provided.
   * 
   */
  protected static Integer[] randomSequence(long seed) {
    Random gen = new Random(seed);
    int size = gen.nextInt(100) + 1;
    Integer[] numbers = new Integer[size];
    for (int i = 0; i < size; i++) {
      numbers[i] = gen.nextInt(size / 2 + 1); // Should be plenty of
                                              // repeats.
      numbers[i] = numbers[i] * 1000 - 500; // important for stability
                                            // tests.
    }
    return numbers;
  }

  /**
   * Helper method to check that a sorting algorithm places the provided keys in
   * the correct order.
   */
  protected static void checkSortOrdering(Integer[] numbers, Sorter<Integer> sorter) {

    Integer[] copy = Arrays.copyOf(numbers, numbers.length);
    Arrays.sort(copy);
    sorter.sort(numbers);
    for (int i = 0; i < numbers.length; i++) {
      assertEquals(copy[i], numbers[i]);
    }
  }
  
  protected static void checkSortStability(Integer[] numbers, Sorter<Integer> sorter) {
    Integer[] copy = Arrays.copyOf(numbers, numbers.length);
    Arrays.sort(copy);
    sorter.sort(numbers);
    for (int i = 0; i < numbers.length; i++) {
      assertTrue(copy[i] == numbers[i]);
    }
  }


}
