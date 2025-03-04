import static org.junit.Assert.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

@TestMethodOrder(OrderAnnotation.class)
class GradescopeIntroSortTest  {
  
  
  protected Sorter<Integer> sorter;
  
  private static int passedCount = 0;
  


  @BeforeEach
  void setUp() throws Exception {
    sorter = (items) -> IntrospectiveSort.introspectiveSort(items);
  }
 

  @Test
  @Order(1)
  public void test50SortTest() {
    Integer[] curSequence;
    for (int i = 0; i < 50; i++) {
      curSequence = SortTestUtils.randomSequence(i);
      SortTestUtils.checkSortOrdering(curSequence, sorter);
    }
    passedCount++; 
  }

  @Test
  @Order(2)
  public void testLengthZero() {
    Integer[] curSequence = new Integer[0];
    sorter.sort(curSequence);
    passedCount++; 
  }

  @Test
  @Order(3)
  public void testLengthOne() {
    Integer[] curSequence = new Integer[1];
    curSequence[0] = 101;
    sorter.sort(curSequence);
    assertEquals(Integer.valueOf(101), curSequence[0]);
    passedCount++; 
  }

  @Test
  @Order(4)
  public void testOrderedArrays() {

    for (int size = 1; size < 20; size++) {
      Integer[] numbers = new Integer[size];
      for (int i = 0; i < size; i++) {
        numbers[i] = i;
      }
      SortTestUtils.checkSortOrdering(numbers, sorter);
    }
    passedCount++; 
  }

  @Test
  @Order(5)
  public void testReverseOrderedArrays() {

    for (int size = 1; size < 20; size++) {
      Integer[] numbers = new Integer[size];
      for (int i = 0; i < size; i++) {
        numbers[i] = -i;
      }

      SortTestUtils.checkSortOrdering(numbers, sorter);
    }
    passedCount++; 

  }

  @Test
  @Order(6)
  public void testAllDuplicates() {

    for (int size = 1; size < 20; size++) {
      Integer[] numbers = new Integer[size];
      for (int i = 0; i < size; i++) {
        numbers[i] = 101;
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
    //sorter = (items) -> QuickSort.quickSort(items);
    Generator gen = (size) -> Generators.generateEvil(size);

    GCountInt[] values = GCountInt.copyIntegerArray(gen.generate(250));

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


    GCountInt[] values1 = GCountInt.copyIntegerArray(gen.generate(100000));
    GCountInt[] values2 = Arrays.copyOf(values1, values1.length);

    GCountInt.resetComparisonCount();
    iSorter.sort(values1);
    int totalIntro = GCountInt.getComparisonCount();

    GCountInt.resetComparisonCount();

    qSorter.sort(values2);

    int totalQuick = GCountInt.getComparisonCount();
    System.out.println("" + totalIntro + " " + totalQuick );

    assertTrue(Math.abs(totalIntro - totalQuick) < (.1 * totalIntro));
    passedCount++; 

  }
  private static int SORT_SIZE = 1000;
  
  private static Integer[] getNumbers() {
  Integer[] numbers = new Integer[SORT_SIZE];
  for (int i = 0; i < SORT_SIZE; i++) {
    numbers[i] = SORT_SIZE - i - 1;
  }
  return numbers;
  }
  
  @Test
  @Order(9)
  public void testmergeSubsortAdaptiveSortWholeArrayReverseOrder() {
    Integer[] numbers = getNumbers();
    Integer[] copy = Arrays.copyOf(numbers, numbers.length);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 0, numbers.length - 1);
    Arrays.sort(copy, 0, numbers.length);
    assertArrayEquals(copy, numbers);
    passedCount++; 
  }

  @Test
  @Order(10)
  public void testmergeSubsortAdaptiveSortAllButLastReverseOrder() {
    Integer[] numbers = getNumbers();
    Integer[] copy = Arrays.copyOf(numbers, numbers.length);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 0, numbers.length - 2);
    Arrays.sort(copy, 0, numbers.length - 1);
    assertArrayEquals(copy, numbers);
    passedCount++; 
  }

  @Test
  @Order(11)
  public void testmergeSubsortAdaptiveSortAllButFirstReverseOrder() {
    Integer[] numbers = getNumbers();
    Integer[] copy = Arrays.copyOf(numbers, numbers.length);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 1, numbers.length - 1);
    Arrays.sort(copy, 1, numbers.length);
    assertArrayEquals(copy, numbers);
    passedCount++; 
  }


  @Test
  @Order(12)
  public void testmergeSubsortAdaptiveSortAllButFirstAndLastReverseOrder() {
    Integer[] numbers = getNumbers();
    Integer[] copy = Arrays.copyOf(numbers, numbers.length);
    MergeSortImproved.mergeSubsortAdaptive(numbers, 1, numbers.length - 2);
    Arrays.sort(copy, 1, numbers.length - 1);
    assertArrayEquals(copy, numbers);
    passedCount++; 
  }
 

 
  @Test
  @Order(13)
  @Grading(points = "20")
  public void testPassedAll() {
   assertEquals(12, passedCount, "It looks like introSpectiveSort is failing at least one test. 0/20 for Part 3 Gradescope Functionality.");
  }
  


}
