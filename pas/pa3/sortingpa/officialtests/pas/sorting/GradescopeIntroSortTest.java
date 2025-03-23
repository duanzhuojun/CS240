package pas.sorting;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;

@TestMethodOrder(OrderAnnotation.class)
class GradescopeIntroSortTest {

  protected Sorter<Integer> sorter;

  private static int passedCount = 0;

  @BeforeEach
  void setUp() throws Exception {
    sorter = (items) -> IntrospectiveSort.introspectiveSort(items);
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
        numbers.set(i, size - i - 1);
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
  public void testIntroSorterHandlesWorstCaseInput() {
    Sorter<GCountInt> sorter;
    sorter = (items) -> IntrospectiveSort.introspectiveSort(items);
    // sorter = (items) -> QuickSort.quickSort(items);
    Generator gen = (size) -> Generators.generateEvil(size);

    ArrayWrapper<GCountInt> values = new ArrayWrapper<>(GCountInt.copyIntegerArray(gen.generate(250)));

    GCountInt.resetComparisonCount();
    sorter.sort(values);
    int total = GCountInt.getComparisonCount();

    // Reference implementation performs 3150 comparisons
    System.out.println(total);
    assertTrue(total < 6500);

    passedCount++;
  }


  @Test
  @Order(8)
  public void testIntroSortActsLikeQuickSortOnRandomInputs() {
    Generator gen = (size) -> Generators.generateRandom(size);

    Sorter<GCountInt> iSorter = (items) -> IntrospectiveSort.introspectiveSort(items);
    Sorter<GCountInt> qSorter = (items) -> QuickSort.quickSort(items);


    ArrayWrapper<GCountInt> values1 = new ArrayWrapper<>(GCountInt.copyIntegerArray(gen.generate(100000)));
    ArrayWrapper<GCountInt> values2 = ArrayWrapper.copyOf(values1);

    GCountInt.resetComparisonCount();
    iSorter.sort(values1);
    int totalIntro = GCountInt.getComparisonCount();

    GCountInt.resetComparisonCount();

    qSorter.sort(values2);

    int totalQuick = GCountInt.getComparisonCount();
    System.out.println("" + totalIntro + " " + totalQuick);

    assertTrue(Math.abs(totalIntro - totalQuick) < (.1 * totalIntro));
    passedCount++;

  }

  private static int SORT_SIZE = 1000;

  private static ArrayWrapper<Integer> getNumbers() {
    Integer[] numbers = new Integer[SORT_SIZE];
    for (int i = 0; i < SORT_SIZE; i++) {
      numbers[i] = SORT_SIZE - i - 1;
    }
    return new ArrayWrapper<>(numbers);
  }

  @Test
  @Order(9)
  public void testmergeSubsortAdaptiveSortWholeArrayReverseOrder() {
    ArrayWrapper<Integer> numbers = getNumbers();
    ArrayWrapper<Integer> copy = ArrayWrapper.copyOf(numbers);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 0, numbers.length() - 1);
    SortTestUtils.sort(copy, 0, numbers.length());
    SortTestUtils.assertArrayEquals(copy, numbers);
    passedCount++;
  }

  @Test
  @Order(10)
  public void testmergeSubsortAdaptiveSortAllButLastReverseOrder() {
    ArrayWrapper<Integer> numbers = getNumbers();
    ArrayWrapper<Integer> copy = ArrayWrapper.copyOf(numbers);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 0, numbers.length() - 2);
    SortTestUtils.sort(copy, 0, numbers.length() - 1);
    SortTestUtils.assertArrayEquals(copy, numbers);
    passedCount++;
  }

  @Test
  @Order(11)
  public void testmergeSubsortAdaptiveSortAllButFirstReverseOrder() {
    ArrayWrapper<Integer> numbers = getNumbers();
    ArrayWrapper<Integer> copy = ArrayWrapper.copyOf(numbers);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 1, numbers.length() - 1);
    SortTestUtils.sort(copy, 1, numbers.length());
    SortTestUtils.assertArrayEquals(copy, numbers);
    passedCount++;
  }


  @Test
  @Order(12)
  public void testmergeSubsortAdaptiveSortAllButFirstAndLastReverseOrder() {
    ArrayWrapper<Integer> numbers = getNumbers();
    ArrayWrapper<Integer> copy = ArrayWrapper.copyOf(numbers);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 1, numbers.length() - 2);
    SortTestUtils.sort(copy, 1, numbers.length() - 1);
    SortTestUtils.assertArrayEquals(copy, numbers);
    passedCount++;
  }

  @Test
  @Order(Integer.MAX_VALUE)
  @Grading(points = "20")
  public void testsPassed() {
    assertEquals(12, passedCount, "=== introspectiveSort: Passed " + passedCount + "/12 tests; must pass all to receive credit ===");
  }
}
