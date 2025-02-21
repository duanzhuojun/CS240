import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.junit.jupiter.api.TestMethodOrder;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;

/**
 * Grading Tests for Hybrid Deque PA remove methods.
 *
 * @author Nathan Sprague and Isaac Wang
 * @version Spring 2025
 *
 */
@TestMethodOrder(OrderAnnotation.class)
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
public class HybridDequeTestRemoval {

  public static int BLOCK_SIZE = 64;
  private HybridDeque<String> sDeque;
  private HybridDeque<Integer> iDeque;

  private void assertAllTestsPassed(String display, int passed, int total) {
    String results = display + " | " + passed + "/" + total + " tests passed.";
    System.out.println(results);
    assertEquals(total, passed, "-----  " + results + "  -----\t");
  }

  @BeforeEach
  public void setUp() throws Exception {
    HybridDeque.setBlockSize(64);
    sDeque = new HybridDeque<>();
    iDeque = new HybridDeque<>();
  }

  // -----------------------------------
  // Regression Tests
  // -----------------------------------

  @Order(Integer.MIN_VALUE)
  @Test
  @Grading(points = "2")
  public void testAllPreviousDequeMethods() {
    HybridDeque.setBlockSize(64);

    Deque<Integer> deque = new HybridDeque<>();

    int num = 500;

    for (int i = 0; i < num; i++) {
      deque.offerLast(i);
    }
    for (int i = 0; i < num; i++) {
      deque.offerFirst(i);
    }

    for (int i = 0; i < num; i++) {
      assertEquals(num - i - 1, deque.pollLast());

    }
    for (int i = 0; i < num; i++) {
      assertEquals(num - i - 1, deque.pollFirst());
    }

    for (int i = 0; i < num; i++) {
      deque.offerFirst(i);
      assertEquals(deque.peekFirst(), i);
      deque.offerLast(i);
      assertEquals(deque.peekLast(), i);
    }

    Iterator<Integer> it = deque.iterator();
    for (int i = 0; i < num; i++) {
      assertEquals(num - i - 1, it.next());
    }
    for (int i = 0; i < num; i++) {
      assertEquals(i, it.next());
    }

    it = deque.descendingIterator();
    for (int i = 0; i < num; i++) {
      assertEquals(num - i - 1, it.next());
    }
    for (int i = 0; i < num; i++) {
      assertEquals(i, it.next());
    }

    Deque<Integer> deque1 = new HybridDeque<>();
    deque.clear();
    for (int i = 0; i < num; i++) {
      deque.offerFirst(i);
      deque1.offerFirst(i);
    }
    assertTrue(deque1.equals(deque));
    assertTrue(deque.equals(deque1));
    deque1.pollFirst();
    deque1.offerFirst(712);
    assertFalse(deque1.equals(deque));
    assertFalse(deque.equals(deque1));
  }

  // -----------------------------------
  // TESTS FOR removeFirstOccurrence
  // -----------------------------------

  @Nested
  @Order(1)
  @TestMethodOrder(OrderAnnotation.class)
  public class RemoveFirstOccurrence {

    private static int passCount = 0;

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedAllTests() {
      assertAllTestsPassed("(4 pts) removeFirstOccurrence()", passCount, 11);
    }

    @Test
    public void testRemoveFirstOccurrenceWithDuplicates() {
      Integer i1 = Integer.valueOf(10000);
      Integer i2 = Integer.valueOf(10000);
      iDeque.offerLast(i1);
      iDeque.offerLast(i2);
      iDeque.removeFirstOccurrence(10000);
      assertTrue(i2 == iDeque.peekLast());
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurrenceReturnsFalseIfElementMissing() {
      Integer i1 = Integer.valueOf(10000);
      iDeque.offerLast(i1);
      assertFalse(iDeque.removeFirstOccurrence(-1));
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurrenceSingleElementInDeque() {
      sDeque.offerFirst("A");
      sDeque.removeFirstOccurrence("A");
      assertEquals(0, sDeque.size());

      sDeque.offerLast("A");
      sDeque.removeFirstOccurrence("A");
      assertEquals(0, sDeque.size());
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurrenceSingleBlockElementInMiddle() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      sDeque.removeFirstOccurrence("B");

      assertEquals(2, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurrenceSingleBlockElementAtLeft() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      sDeque.removeFirstOccurrence("A");

      assertEquals(2, sDeque.size());
      assertEquals("B", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurrenceSingleBlockElementAtRight() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      sDeque.removeFirstOccurrence("C");

      assertEquals(2, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("B", sDeque.peekLast());
      passCount++;
    }


    @Test
    public void testRemoveFirstOccurrenceFirstElementInSingleBlock() {

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = BLOCK_SIZE / 2 - 1; i >= 0; i--) {

        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
        assertEquals(Integer.valueOf(0), iDeque.peekLast());

        iDeque.removeFirstOccurrence(i);

        assertEquals(i, iDeque.size());

      }
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurrenceLastElementInSingleBlock() {

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerLast(i);
      }

      int expectedSize = BLOCK_SIZE / 2;
      for (int i = 0; i < BLOCK_SIZE / 2; i++) {

        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
        assertEquals(Integer.valueOf(BLOCK_SIZE / 2 - 1), iDeque.peekLast());

        iDeque.removeFirstOccurrence(i);
        expectedSize--;

        assertEquals(expectedSize, iDeque.size());

      }
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurranceMiddleOfMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = 0; i < BLOCK_SIZE; i++) {
        iDeque.offerLast(i);
      }

      int expectedSize = BLOCK_SIZE * 2;

      for (int i = 0; i < BLOCK_SIZE - 1; i++) {

        iDeque.removeFirstOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekFirst());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekLast());

        iDeque.removeFirstOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekFirst());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekLast());

      }

      iDeque.removeFirstOccurrence(BLOCK_SIZE - 1);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
      assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekFirst());
      assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekLast());

      iDeque.removeFirstOccurrence(BLOCK_SIZE - 1);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
      passCount++;
    }


    @Test
    public void testRemoveFirstOccurranceLastElementMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      int expectedSize = BLOCK_SIZE * 3;
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        assertEquals(Integer.valueOf(BLOCK_SIZE * 3 - 1), iDeque.peekFirst());
        assertEquals(Integer.valueOf(i), iDeque.peekLast());
        iDeque.removeFirstOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
      }
      passCount++;
    }

    @Test
    public void testRemoveFirstOccurranceFirstElementMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      int expectedSize = BLOCK_SIZE * 3;
      for (int i = BLOCK_SIZE * 3 - 1; i >= 0; i--) {
        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
        assertEquals(Integer.valueOf(0), iDeque.peekLast());
        iDeque.removeFirstOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
      }
      passCount++;
    }

  }

  // -----------------------------------
  // TESTS FOR removeLastOccurrence
  // -----------------------------------

  @Nested
  @Order(2)
  @TestMethodOrder(OrderAnnotation.class)
  public class RemoveLastOccurrence {

    private static int passCount = 0;

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedAllTests() {
      assertAllTestsPassed("(4 pts) removeLastOccurrence()", passCount, 11);
    }

    @Test
    public void testRemoveLastOccurrenceReturnsFalseIfElementMissing() {
      Integer i1 = Integer.valueOf(10000);
      iDeque.offerLast(i1);
      assertFalse(iDeque.removeLastOccurrence(-1));
      passCount++;
    }

    @Test
    public void testRemoveLastOccurrenceWithDuplicates() {
      Integer i1 = Integer.valueOf(10000);
      Integer i2 = Integer.valueOf(10000);
      iDeque.offerLast(i1);
      iDeque.offerLast(i2);
      iDeque.removeLastOccurrence(10000);
      assertTrue(i1 == iDeque.peekLast());
      passCount++;
    }


    @Test
    public void testRemoveLastOccurrenceSingleElementInDeque() {
      sDeque.offerFirst("A");
      sDeque.removeLastOccurrence("A");
      assertEquals(0, sDeque.size());

      sDeque.offerLast("A");
      sDeque.removeLastOccurrence("A");
      assertEquals(0, sDeque.size());
      passCount++;
    }

    @Test
    public void testRemoveLastOccurrenceSingleBlockElementInMiddle() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      sDeque.removeLastOccurrence("B");

      assertEquals(2, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());
      passCount++;
    }

    @Test
    public void testRemoveLastOccurrenceSingleBlockElementAtLeft() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      sDeque.removeLastOccurrence("A");

      assertEquals(2, sDeque.size());
      assertEquals("B", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());
      passCount++;
    }

    @Test
    public void testRemoveLastOccurrenceSingleBlockElementAtRight() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      sDeque.removeLastOccurrence("C");

      assertEquals(2, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("B", sDeque.peekLast());
      passCount++;
    }


    @Test
    public void testRemoveLastOccurrenceFirstElementInSingleBlock() {

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = BLOCK_SIZE / 2 - 1; i >= 0; i--) {

        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
        assertEquals(Integer.valueOf(0), iDeque.peekLast());

        iDeque.removeLastOccurrence(i);

        assertEquals(i, iDeque.size());
      }
      passCount++;
    }

    @Test
    public void testRemoveLastOccurrenceLastElementInSingleBlock() {

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerLast(i);
      }

      int expectedSize = BLOCK_SIZE / 2;
      for (int i = 0; i < BLOCK_SIZE / 2; i++) {

        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
        assertEquals(Integer.valueOf(BLOCK_SIZE / 2 - 1), iDeque.peekLast());

        iDeque.removeLastOccurrence(i);
        expectedSize--;

        assertEquals(expectedSize, iDeque.size());
      }
      passCount++;
    }

    @Test
    public void testRemoveLastOccurranceMiddleOfMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = 0; i < BLOCK_SIZE; i++) {
        iDeque.offerLast(i);
      }

      int expectedSize = BLOCK_SIZE * 2;

      for (int i = 0; i < BLOCK_SIZE - 1; i++) {

        iDeque.removeLastOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekFirst());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekLast());

        iDeque.removeLastOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekFirst());
        assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekLast());

      }

      iDeque.removeLastOccurrence(BLOCK_SIZE - 1);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
      assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekFirst());
      assertEquals(Integer.valueOf(BLOCK_SIZE - 1), iDeque.peekLast());

      iDeque.removeLastOccurrence(BLOCK_SIZE - 1);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
      passCount++;
    }


    @Test
    public void testRemoveLastOccurranceLastElementMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      int expectedSize = BLOCK_SIZE * 3;
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        assertEquals(Integer.valueOf(BLOCK_SIZE * 3 - 1), iDeque.peekFirst());
        assertEquals(Integer.valueOf(i), iDeque.peekLast());
        iDeque.removeLastOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
      }
      passCount++;
    }

    @Test
    public void testRemoveLastOccurranceFirstElementMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      int expectedSize = BLOCK_SIZE * 3;
      for (int i = BLOCK_SIZE * 3 - 1; i >= 0; i--) {
        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
        assertEquals(Integer.valueOf(0), iDeque.peekLast());
        iDeque.removeLastOccurrence(i);
        expectedSize--;
        assertEquals(expectedSize, iDeque.size());
      }
      passCount++;
    }
  }

  // -----------------------------------
  // TESTS FOR ascending iterator remove
  // -----------------------------------

  @Nested
  @Order(3)
  @TestMethodOrder(OrderAnnotation.class)
  public class IteratorRemove {

    private static int passCount = 0;

    @Test
    @Grading(points = "5")
    @Order(Integer.MAX_VALUE)
    public void passedAllTests() {
      assertAllTestsPassed("(5 pts) Iterator .remove()", passCount, 6);
    }

    @Test
    public void testIteratorRemoveThrowsExceptionIfNextNotCalled() {
      Iterator<String> it = sDeque.iterator();
      try {
        it.remove();
      } catch (IllegalStateException e) {
        passCount++;
        return; // great!
      }
      fail("Iterator remove must throw IllegalStateException if next has not been called.");
    }

    @Test
    public void testIteratorRemoveThrowsExceptionIfCalledTwiceBeforeNext() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");

      Iterator<String> it = sDeque.iterator();
      try {
        it.next();
        it.remove();
        it.remove();
      } catch (IllegalStateException e) {
        passCount++;
        return; // great!

      }
      fail("Iterator remove must throw IllegalStateException if remove called twice in a row.");
    }


    @Test
    public void testIteratorRemoveRemoveEverythingInSingleBlock() {

      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      Iterator<String> it = sDeque.iterator();

      it.next();
      it.remove();
      assertEquals(2, sDeque.size());
      assertEquals("B", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());

      it.next();
      it.remove();
      assertEquals(1, sDeque.size());
      assertEquals("C", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());

      it.next();
      it.remove();
      assertEquals(0, sDeque.size());
      passCount++;

    }

    @Test
    public void testIteratorRemoveAlternatingSingleBlock() {

      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");
      sDeque.offerLast("D");

      Iterator<String> it = sDeque.iterator();

      it.next();
      it.next();
      it.remove();
      assertEquals(3, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("D", sDeque.peekLast());

      it.next();
      it.next();
      it.remove();
      assertEquals(2, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("C", sDeque.peekLast());
      passCount++;
    }

    @Test
    public void testIteratorRemoveAlternatingMultipleBlocks() {


      for (int i = 0; i < BLOCK_SIZE * 2; i++) {
        iDeque.offerFirst(BLOCK_SIZE * 2 - 1 - i);
      }
      for (int i = 0; i < BLOCK_SIZE * 2; i++) {
        iDeque.offerLast(BLOCK_SIZE * 2 + i);
      }

      Iterator<Integer> it = iDeque.iterator();

      int count = 0;
      while (it.hasNext()) {
        it.next();
        if ((count % 2) == 0) {
          it.remove();
        }
        count++;
      }

      it = iDeque.iterator();

      for (int expected = 1; expected < BLOCK_SIZE * 4; expected += 2) {
        assertEquals(Integer.valueOf(expected), it.next());
      }
      passCount++;


    }

    @Test
    public void testIteratorRemoveRightEndElementSingleBlock() {
      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerLast(i);
      }
      Iterator<Integer> it = iDeque.iterator();

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        it.next();
      }
      it.remove();
      passCount++;
    }
  }

  // -----------------------------------
  // TESTS FOR descending iterator remove
  // -----------------------------------

  @Nested
  @Order(4)
  @TestMethodOrder(OrderAnnotation.class)
  public class DescendingIteratorRemove {

    private static int passCount = 0;

    @Test
    @Grading(points = "5")
    @Order(Integer.MAX_VALUE)
    public void passedAllTests() {
      assertAllTestsPassed("(5 pts) Descending iterator .remove()", passCount, 6);
    }

    @Test
    public void testDescendingIteratorRemoveThrowsExceptionIfNextNotCalled() {
      Iterator<String> it = sDeque.descendingIterator();
      try {
        it.remove();
      } catch (IllegalStateException e) {
        passCount++;
        return; // great!
      }
      fail("Iterator remove must throw IllegalStateException if next has not been called.");
    }

    @Test
    public void testDescendingIteratorRemoveThrowsExceptionIfCalledTwiceBeforeNext() {
      sDeque.offerLast("A");
      sDeque.offerLast("B");

      Iterator<String> it = sDeque.descendingIterator();
      try {
        it.next();
        it.remove();
        it.remove();
      } catch (IllegalStateException e) {
        passCount++;
        return; // great!

      }
      fail("Iterator remove must throw IllegalStateException if remove called twice in a row.");
    }


    @Test
    public void testDescendingIteratorRemoveRemoveEverythingInSingleBlock() {

      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");

      Iterator<String> it = sDeque.descendingIterator();

      it.next();
      it.remove();
      assertEquals(2, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("B", sDeque.peekLast());

      it.next();
      it.remove();
      assertEquals(1, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("A", sDeque.peekLast());

      it.next();
      it.remove();
      assertEquals(0, sDeque.size());
      passCount++;

    }

    @Test
    public void testDescendingIteratorRemoveAlternatingSingleBlock() {

      sDeque.offerLast("A");
      sDeque.offerLast("B");
      sDeque.offerLast("C");
      sDeque.offerLast("D");

      Iterator<String> it = sDeque.descendingIterator();

      it.next();
      it.next();
      it.remove();
      assertEquals(3, sDeque.size());
      assertEquals("A", sDeque.peekFirst());
      assertEquals("D", sDeque.peekLast());

      it.next();
      it.next();
      it.remove();
      assertEquals(2, sDeque.size());
      assertEquals("B", sDeque.peekFirst());
      assertEquals("D", sDeque.peekLast());
      passCount++;
    }

    @Test
    public void testDescendingIteratorRemoveAlternatingMultipleBlocks() {


      for (int i = 0; i < BLOCK_SIZE * 2; i++) {
        iDeque.offerFirst(BLOCK_SIZE * 2 - 1 - i);
      }
      for (int i = 0; i < BLOCK_SIZE * 2; i++) {
        iDeque.offerLast(BLOCK_SIZE * 2 + i);
      }

      Iterator<Integer> it = iDeque.descendingIterator();

      int count = 1;
      while (it.hasNext()) {
        it.next();
        if ((count % 2) == 0) {
          it.remove();
        }
        count++;
      }

      it = iDeque.iterator();

      for (int expected = 1; expected < BLOCK_SIZE * 4; expected += 2) {
        assertEquals(Integer.valueOf(expected), it.next());
      }
      passCount++;

    }

    @Test
    public void testDescendingIteratorRemoveLeftEndElementSingleBlock() {
      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerFirst(i);
      }
      Iterator<Integer> it = iDeque.descendingIterator();

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        it.next();
      }
      it.remove();
      passCount++;
    }
  }
}
