package pas.sorting;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;

@TestMethodOrder(OrderAnnotation.class)
class GradescopeMergeSortAdaptiveTest {

  protected Sorter<Integer> sorter;

  private static int passedCount = 0;

  @BeforeEach
  void setUp() throws Exception {
    sorter = (items) -> MergeSortImproved.mergeSortAdaptive(items);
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
        numbers.set(i, size - 1 - i);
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
    Sorter<GCountInt> mSorterNew = (items) -> MergeSortImproved.mergeSortAdaptive(items);

    ArrayWrapper<GCountInt> values1 = new ArrayWrapper<>(GCountInt.copyIntegerArray(gen.generate(100000)));
    ArrayWrapper<GCountInt> values2 = ArrayWrapper.copyOf(values1);

    mSorter.sort(values1);
    int totalMerge = GCountInt.getComparisonCount();

    GCountInt.resetComparisonCount();

    mSorterNew.sort(values2);

    int totalMergeNew = GCountInt.getComparisonCount();

    assertTrue(((float) totalMergeNew) / totalMerge < 3.5, "mergeSortAdaptive is performaing "
        + String.format("%.1f", ((float) totalMergeNew) / totalMerge)
        + " times as many comparisons as mergeSort.  This will almost certainly result in a slower sort.");
    passedCount++;
  }


  @Test
  @Order(10)
  public void testInsertionSubSortWholeArrayReverseOrder() {
    ArrayWrapper<Integer> curSequence = new ArrayWrapper<>(new Integer[] {5, 4, 3, 2, 1, 0});
    BasicSorts.insertionSubsort(curSequence, 0, curSequence.length() - 1);
    SortTestUtils.assertArrayEquals(new Integer[] {0, 1, 2, 3, 4, 5}, curSequence);
    passedCount++;
  }

  @Test
  @Order(11)
  public void testInsertionSubSortAllButLastReverseOrder() {
    ArrayWrapper<Integer> curSequence = new ArrayWrapper<>(new Integer[] {5, 4, 3, 2, 1, 0});
    BasicSorts.insertionSubsort(curSequence, 0, curSequence.length() - 2);
    SortTestUtils.assertArrayEquals(new Integer[] {1, 2, 3, 4, 5, 0}, curSequence);
    passedCount++;
  }

  @Test
  @Order(12)
  public void testInsertionSubSortAllButFirstReverseOrder() {
    ArrayWrapper<Integer> curSequence = new ArrayWrapper<>(new Integer[] {5, 4, 3, 2, 1, 0});
    BasicSorts.insertionSubsort(curSequence, 1, curSequence.length() - 1);
    SortTestUtils.assertArrayEquals(new Integer[] {5, 0, 1, 2, 3, 4}, curSequence);
    passedCount++;
  }

  @Test
  @Order(13)
  public void testInsertionSubSortAllButFirstAndLastReverseOrder() {
    ArrayWrapper<Integer> curSequence = new ArrayWrapper<>(new Integer[] {5, 4, 3, 2, 1, 0});
    BasicSorts.insertionSubsort(curSequence, 1, curSequence.length() - 2);
    SortTestUtils.assertArrayEquals(new Integer[] {5, 1, 2, 3, 4, 0}, curSequence);
    passedCount++;
  }

  @Test
  @Order(Integer.MAX_VALUE)
  @Grading(points = "20")
  public void testsPassed() {
    assertEquals(13, passedCount, "=== mergeSortAdaptive: Passed " + passedCount + "/13 tests; must pass all to receive credit ===");
  }
}
