package pas.sorting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;

@TestMethodOrder(OrderAnnotation.class)
public class GradescopeImprovedMergeTest {
  protected Sorter<Integer> sorter;

  private static int passedCount = 0;

  @BeforeEach
  void setUp() throws Exception {
    sorter = (items) -> MergeSortImproved.mergeSortHalfSpace(items);
  }

  @Test
  @Order(1)
  public void test50RandomInputs() {
    ArrayWrapper<Integer> curSequence;
    for (int i = 0; i < 50; i++) {
      curSequence = SortTestUtils.randomSequence(i);
      SortTestUtils.checkSortOrdering(curSequence, sorter);
    }
    passedCount++;
  }

  @Test
  @Order(2)
  public void testLengthZero() {
    ArrayWrapper<Integer> curSequence = new ArrayWrapper<>(0);
    sorter.sort(curSequence);
    passedCount++;
  }

  @Test
  @Order(3)
  public void testLengthOne() {
    ArrayWrapper<Integer> curSequence = new ArrayWrapper<>(1);
    curSequence.set(0, 101);
    sorter.sort(curSequence);
    assertEquals(Integer.valueOf(101), curSequence.get(0));
    passedCount++;
  }

  @Test
  @Order(4)
  public void testOrderedArrays() {

    for (int size = 1; size < 20; size++) {
      ArrayWrapper<Integer> numbers = new ArrayWrapper<>(size);
      for (int i = 0; i < size; i++) {
        numbers.set(i, i);
      }
      SortTestUtils.checkSortOrdering(numbers, sorter);
    }
    passedCount++;
  }

  @Test
  @Order(5)
  public void testReverseOrderedArrays() {

    for (int size = 1; size < 20; size++) {
      ArrayWrapper<Integer> numbers = new ArrayWrapper<>(size);
      for (int i = 0; i < size; i++) {
        numbers.set(i, -i);
      }

      SortTestUtils.checkSortOrdering(numbers, sorter);
    }
    passedCount++;

  }

  @Test
  @Order(6)
  public void testAllDuplicates() {

    for (int size = 1; size < 20; size++) {
      ArrayWrapper<Integer> numbers = new ArrayWrapper<>(size);
      for (int i = 0; i < size; i++) {
        numbers.set(i, 101);
      }
      SortTestUtils.checkSortOrdering(numbers, sorter);
    }
    passedCount++;
  }

  @Test
  @Order(7)
  public void testStableRandomSequences() {
    ArrayWrapper<Integer> curSequence;
    for (int i = 0; i < 50; i++) {
      curSequence = SortTestUtils.randomSequence(i);
      SortTestUtils.checkSortStability(curSequence, sorter);
    }
    passedCount++;
  }

  @Test
  @Order(8)
  public void testStableAllEqual() {
    for (int size = 1; size < 20; size++) {
      ArrayWrapper<Integer> numbers = new ArrayWrapper<>(size);
      for (int i = 0; i < size; i++) {
        numbers.set(i, 10100021);
      }
      SortTestUtils.checkSortStability(numbers, sorter);
    }
    passedCount++;
  }

  @Test
  @Order(9)
  public void testNoExtraComparions() {
    Generator gen = (size) -> Generators.generateRandom(size);

    Sorter<GCountInt> mSorter = (items) -> MergeSort.mergeSort(items);
    Sorter<GCountInt> mSorterNew = (items) -> MergeSortImproved.mergeSortHalfSpace(items);

    ArrayWrapper<GCountInt> values1 = new ArrayWrapper<>(GCountInt.copyIntegerArray(gen.generate(100000)));
    ArrayWrapper<GCountInt> values2 = ArrayWrapper.copyOf(values1);

    mSorter.sort(values1);
    int totalMerge = GCountInt.getComparisonCount();

    GCountInt.resetComparisonCount();

    mSorterNew.sort(values2);

    int totalMergeNew = GCountInt.getComparisonCount();
    System.out.println("" + totalMerge + " " + totalMergeNew);

    assertTrue(Math.abs(totalMerge - totalMergeNew) < (.05 * totalMerge),
        "mergeSortHalfSpace (" + totalMergeNew
            + ") should perform the same number of comparisons as mergeSort (" + totalMerge + ").");
    passedCount++;
  }

  @Test
  @Order(Integer.MAX_VALUE)
  @Grading(points = "20")
  public void testsPassed() {
    assertEquals(9, passedCount, "=== mergeSortHalfSpace: Passed " + passedCount + "/9 tests; must pass all to receive credit ===");
  }
}
