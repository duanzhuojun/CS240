import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Arrays;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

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
  public void testStableRandomSequences() {
    Integer[] curSequence;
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
      Integer[] numbers = new Integer[size];
      for (int i = 0; i < size; i++) {
        numbers[i] = 10100021;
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


    GCountInt[] values1 = GCountInt.copyIntegerArray(gen.generate(100000));
    GCountInt[] values2 = Arrays.copyOf(values1, values1.length);


    mSorter.sort(values1);
    int totalMerge = GCountInt.getComparisonCount();

    GCountInt.resetComparisonCount();

    mSorterNew.sort(values2);

    int totalMergeNew = GCountInt.getComparisonCount();
    System.out.println("" + totalMerge + " " + totalMergeNew );

    assertTrue(Math.abs(totalMerge - totalMergeNew) < (.05 * totalMerge), "mergeSortHalfSpace (" + totalMergeNew + ") should perform the same number of comparisons as mergeSort (" + totalMerge + ").");
    passedCount++; 
  }
  
  
  
 
  @Test
  @Order(10)
  @Grading(points = "20")
  public void testPassedAll() {
   assertEquals(9, passedCount, "It looks like mergeSortHalfSpace is failing at least one test. 0/20 for Part 1 Gradescope Functionality.");
  }
  

}
