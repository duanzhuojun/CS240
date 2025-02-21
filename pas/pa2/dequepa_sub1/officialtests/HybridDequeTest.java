import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestClassOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;


/**
 * Grading Tests for Hybrid Deque PA (without tests for remove methods.)
 *
 * @author Nathan Sprague
 * @version 10/5/17
 *
 */
@TestMethodOrder(OrderAnnotation.class)
@TestClassOrder(ClassOrderer.OrderAnnotation.class)
public class HybridDequeTest {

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
    HybridDeque.setBlockSize(BLOCK_SIZE);
    sDeque = new HybridDeque<>();
    iDeque = new HybridDeque<>();
  }

  // -----------------------------------
  // Empty Deque Tests
  // -----------------------------------

  @Nested
  @Order(1)
  @TestMethodOrder(OrderAnnotation.class)
  public class EmptyDequeTests {

    private static int emptyDequeCount = 0;

    @Test
    public void testPeekFirstOnEmptyDequeReturnsNull() {
      assertEquals(null, iDeque.peekFirst(), "peekFirst should return null for an empty deque.");
      emptyDequeCount++;
    }

    @Test
    public void testPeekLastOnEmptyDequeReturnsNull() {
      assertEquals(null, iDeque.peekLast(), "peekLast should return null for an empty deque.");
      emptyDequeCount++;
    }

    @Test
    public void testSizeOfEmptyDeque() {
      assertEquals(0, iDeque.size(), "Size should be 0 for an empty deque.");
      emptyDequeCount++;
    }

    @Test
    @Grading(points = "2")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForEmptyDeque() {
      assertAllTestsPassed("(2 pts) Empty deque tests", emptyDequeCount, 3);
    }
  }

  // -----------------------------------
  // TESTS FOR CLEAR
  // -----------------------------------

  @Nested
  @Order(2)
  @TestMethodOrder(OrderAnnotation.class)
  public class ClearTests {

    private static int clearCount = 0;

    @Test
    public void testClearAfterOfferLastSingleBlock() {
      sDeque.offerLast("A");
      sDeque.clear();
      assertEquals(0, sDeque.size());

      clearCount++;
    }

    @Test
    public void testClearAfterOfferLastMultipleBlock() {
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
      }
      iDeque.clear();
      assertEquals(0, iDeque.size());

      clearCount++;
    }

    @Test
    @Grading(points = "3")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForClear() {
      assertAllTestsPassed("(3 pts) clear()", clearCount, 2);
    }
  }

  // -----------------------------------
  // TESTS FOR OFFER LAST (NO REMOVAL)
  // -----------------------------------

  @Nested
  @Order(3)
  @TestMethodOrder(OrderAnnotation.class)
  public class OfferLastTests {

    private static int offerLastCount = 0;

    @Test
    public void testOfferLastIncrementsSize() {
      sDeque.offerLast("A");
      assertEquals(1, sDeque.size());
      sDeque.offerLast("A");
      assertEquals(2, sDeque.size());

      offerLastCount++;
    }

    @Test
    public void testOfferLastReturnsTrue() {
      assertTrue(sDeque.offerLast("A"));

      offerLastCount++;
    }

    @Test
    public void testOfferLastThenPeekLastInsideFirstBlock() {
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(i), iDeque.peekLast());
      }
      offerLastCount++;
    }

    @Test
    public void testOfferLastThenPeekLastMultipleBlocks() {
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(i), iDeque.peekLast());
      }
      offerLastCount++;
    }

    @Test
    public void testOfferLastThenPeekFirstInsideFirstBlock() {
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(0), iDeque.peekFirst());
      }
      offerLastCount++;
    }

    @Test
    public void testOfferLastThenPeekFirstMultipleBlocks() {
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(0), iDeque.peekFirst());
      }
      offerLastCount++;
    }

    @Test
    public void testOfferLastNullThrowsException() {
      try {
        iDeque.offerLast(null);
      } catch (NullPointerException e) {
        // Great!
        offerLastCount++;
        return;
      }
      fail("offerLast should throw an exception when passed null.");
    }

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForOfferLast() {
      assertAllTestsPassed("(4 pts) offerLast()", offerLastCount, 7);
    }
  }

  // -----------------------------------
  // TESTS FOR OFFER FIRST (NO REMOVAL)
  // -----------------------------------

  @Nested
  @Order(4)
  @TestMethodOrder(OrderAnnotation.class)
  public class OfferFirstTests {

    private static int offerFirstCount = 0;

    @Test
    public void testOfferFirstIncrementsSize() {

      sDeque.offerFirst("A");
      assertEquals(1, sDeque.size());
      sDeque.offerFirst("A");
      assertEquals(2, sDeque.size());
      offerFirstCount++;
    }

    @Test
    public void testOfferFirstReturnsTrue() {

      assertTrue(sDeque.offerFirst("A"));
      offerFirstCount++;
    }

    @Test
    public void testOfferFirstThenPeekLastInsideFirstBlock() {

      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(0), iDeque.peekLast());
      }
      offerFirstCount++;
    }

    @Test
    public void testOfferFirstThenPeekLastMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(0), iDeque.peekLast());
      }
      offerFirstCount++;
    }

    @Test
    public void testOfferFirstThenPeekFirstInsideFirstBlock() {

      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
      }
      offerFirstCount++;
    }

    @Test
    public void testOfferFirstThenPeekFirstMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(i), iDeque.peekFirst());
      }
      offerFirstCount++;
    }

    @Test
    public void testOfferFirstNullThrowsException() {

      try {
        iDeque.offerFirst(null);
      } catch (NullPointerException e) {
        // Great!
        offerFirstCount++;
        return;
      }
      fail("offerFirst should throw an exception when passed null.");
    }

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForOfferFirst() {
      assertAllTestsPassed("(4 pts) offerFirst()", offerFirstCount, 7);
    }
  }

  // -----------------------------------
  // TESTS FOR POLL FIRST
  // -----------------------------------

  @Nested
  @Order(5)
  @TestMethodOrder(OrderAnnotation.class)
  public class PollFirstTests {

    private static int pollFirstCount = 0;

    @Test
    public void testPollFirstDecrementsSize() {

      iDeque.offerFirst(-100);
      iDeque.offerFirst(-100);
      iDeque.pollFirst();
      assertEquals(1, iDeque.size());
      iDeque.pollFirst();
      assertEquals(0, iDeque.size());
      pollFirstCount++;
    }

    @Test
    public void testPollFirstReturnsNullOnEmptyDeque() {

      assertEquals(null, iDeque.pollFirst());
      pollFirstCount++;
    }

    @Test
    public void testPollFirstReturnsNullOnEmptyDequeAfterItemRemoved() {

      iDeque.offerFirst(1);
      iDeque.pollFirst();
      assertEquals(null, iDeque.pollFirst());
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferLastSingleBlockAlternating() {

      iDeque.offerLast(-1);

      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(i - 1), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferLastSingleBlock() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerLast(i);
      }

      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferFirstSingleBlockAlternating() {

      iDeque.offerFirst(-100);

      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferFirstSingleBlock() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = BLOCK_SIZE / 2 - 2; i >= 0; i--) {
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferLastMultipleBlocksAlternating() {

      iDeque.offerLast(-1);


      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(i - 1), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferLastMultipleBlocks() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
      }

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      pollFirstCount++;
    }


    @Test
    public void testPollFirstAfterOfferFirstMultipleBlocksAlternating() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(-100);
      }

      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstAfterOfferFirstMultipleBlocks() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = BLOCK_SIZE * 3 - 1; i >= 0; i--) {
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      pollFirstCount++;
    }

    @Test
    public void testPollFirstRemovesLastElement() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerLast(i);
      }

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        assertEquals(Integer.valueOf(i), iDeque.pollFirst());
      }
      assertEquals(0, iDeque.size());
      pollFirstCount++;
    }

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForPollFirst() {
      assertAllTestsPassed("(4 pts) pollFirst()", pollFirstCount, 12);
    }
  }

  // -----------------------------------
  // TESTS FOR POLL LAST
  // -----------------------------------

  @Nested
  @Order(6)
  @TestMethodOrder(OrderAnnotation.class)
  public class PollLastTests {

    private static int pollLastCount = 0;

    @Test
    public void testPollLastDecrementsSize() {

      iDeque.offerLast(-100);
      iDeque.offerLast(-100);
      iDeque.pollLast();
      assertEquals(1, iDeque.size());
      iDeque.pollLast();
      assertEquals(0, iDeque.size());
      pollLastCount++;
    }

    @Test
    public void testPollLastReturnsNullOnEmptyDeque() {

      assertEquals(null, iDeque.pollLast());
      pollLastCount++;
    }

    @Test
    public void testPollLastReturnsNullOnEmptyDequeAfterItemRemoved() {

      iDeque.offerLast(1);
      iDeque.pollLast();
      assertEquals(null, iDeque.pollLast());
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferFirstSingleBlockAlternating() {

      iDeque.offerFirst(-1);

      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(i - 1), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferFirstSingleBlock() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferLastSingleBlockAlternating() {

      iDeque.offerLast(-100);

      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferLastSingleBlock() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerLast(i);
      }

      for (int i = BLOCK_SIZE / 2 - 2; i >= 0; i--) {
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferFirstMultipleBlocksAlternating() {

      iDeque.offerFirst(-1);


      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
        assertEquals(Integer.valueOf(i - 1), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferFirstMultipleBlocks() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      pollLastCount++;
    }


    @Test
    public void testPollLastAfterOfferLastMultipleBlocksAlternating() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(-100);
      }

      // offer then poll one at a time
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastAfterOfferLastMultipleBlocks() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
      }

      for (int i = BLOCK_SIZE * 3 - 1; i >= 0; i--) {
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      pollLastCount++;
    }

    @Test
    public void testPollLastRemovesLastElement() {


      // offer a bunch, then poll them all.
      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        iDeque.offerFirst(i);
      }

      for (int i = 0; i < BLOCK_SIZE / 2; i++) {
        assertEquals(Integer.valueOf(i), iDeque.pollLast());
      }
      assertEquals(0, iDeque.size());
      pollLastCount++;
    }

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForPollLast() {
      assertAllTestsPassed("(4 pts) pollLast()", pollLastCount, 12);
    }
  }

  // -----------------------------------
  // TESTS FOR FORWARD ITERATION (NO REMOVAL)
  // -----------------------------------

  @Nested
  @Order(7)
  @TestMethodOrder(OrderAnnotation.class)
  public class ForwardIteratorTests {
    private static int forwardIteratorCount = 0;

    @Test
    public void testEmptyForwardIteratorNextThrowsException() {

      Iterator<Integer> it = iDeque.iterator();
      try {
        it.next();

      } catch (NoSuchElementException e) {
        forwardIteratorCount++;
        return;
      }
      fail("Iterator should throw NoSuchElementException "
          + "when next is called and the collection is empty");
    }

    @Test
    public void testForwardIteratorEmptyDequeHasNextFalse() {
      Iterator<Integer> it = iDeque.iterator();
      assertFalse(it.hasNext());
      forwardIteratorCount++;
    }

    @Test
    public void testForwardIteratorForEachLoopSingleBlock() {
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerLast(i);
      }

      int count = 0;
      for (int i : iDeque) {
        assertEquals(count, i);
        count++;
      }
      assertEquals(BLOCK_SIZE / 2 - 1, count);
      forwardIteratorCount++;
    }

    @Test
    public void testForwardIteratorForEachLoopMultipleBlocks() {

      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
      }

      int count = 0;
      for (int i : iDeque) {
        assertEquals(count, i);
        count++;
      }
      assertEquals(BLOCK_SIZE * 3, count);
      forwardIteratorCount++;
    }

    @Test
    @Grading(points = "5")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForIterator() {
      assertAllTestsPassed("(5 pts) Forward iterator tests", forwardIteratorCount, 4);
    }
  }

  // -----------------------------------
  // TESTS FOR Descending (NO REMOVAL)
  // -----------------------------------

  @Nested
  @Order(8)
  @TestMethodOrder(OrderAnnotation.class)
  public class ReverseIteratorTests {
    private static int reverseIteratorCount = 0;

    @Test
    public void testEmptyReverseIteratorNextThrowsException() {

      Iterator<Integer> it = iDeque.descendingIterator();
      try {
        it.next();

      } catch (NoSuchElementException e) {
        reverseIteratorCount++;
        return;
      }
      fail("Iterator should throw NoSuchElementException "
          + "when next is called and the collection is empty");
    }

    @Test
    public void testReverseIteratorEmptyDequeHasNextFalse() {
      Iterator<Integer> it = iDeque.descendingIterator();
      assertFalse(it.hasNext());
      reverseIteratorCount++;
    }

    @Test
    public void testReverseIteratorSingleBlock() {
      for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
        iDeque.offerFirst(i);
      }

      int count = 0;
      Iterator<Integer> it = iDeque.descendingIterator();
      while (it.hasNext()) {
        assertEquals(Integer.valueOf(count), it.next());
        count++;
      }
      assertEquals(BLOCK_SIZE / 2 - 1, count);
      reverseIteratorCount++;
    }

    @Test
    public void testReverseIteratorMultipleBlocks() {
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerFirst(i);
      }

      int count = 0;
      Iterator<Integer> it = iDeque.descendingIterator();
      while (it.hasNext()) {
        assertEquals(Integer.valueOf(count), it.next());
        count++;
      }
      assertEquals(BLOCK_SIZE * 3, count);
      reverseIteratorCount++;

    }

    @Test
    @Grading(points = "5")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForDescendingIterator() {
      assertAllTestsPassed("(5 pts) Descending iterator tests", reverseIteratorCount, 4);
    }
  }

  // -----------------------------------
  // TESTS FOR Equals
  // -----------------------------------

  @Nested
  @Order(9)
  @TestMethodOrder(OrderAnnotation.class)
  public class EqualsTests {

    private static int equalsCount = 0;

    @Test
    public void testEqualsNotEqualToNull() {
      assertFalse(sDeque.equals(null));
      equalsCount++;
    }

    @Test
    public void testEqualsTwoEmptyDeques() {
      Deque<String> deque = new HybridDeque<>();
      assertTrue(deque.equals(sDeque));
      equalsCount++;
    }

    @Test
    public void testEqualsEmptyDequeDoesNotEqualArrayList() {
      ArrayList<String> list = new ArrayList<>();
      assertFalse(sDeque.equals(list));
      equalsCount++;
    }

    @Test
    public void testEqualsSingleBlockDequeEqualToSelf() {
      sDeque.offerFirst("A");
      sDeque.offerFirst("B");
      sDeque.offerFirst("C");
      assertTrue(sDeque.equals(sDeque));
      equalsCount++;
    }

    @Test
    public void testEqualsEqualSingleBlockDequesDifferentBlockPositions() {
      Deque<String> deque = new HybridDeque<>();
      deque.offerFirst("A");
      deque.offerFirst("B");
      deque.offerFirst("C");
      sDeque.offerLast("C");
      sDeque.offerLast("B");
      sDeque.offerLast("A");
      assertTrue(deque.equals(sDeque));
      equalsCount++;
    }

    @Test
    public void testEqualsEqualSingleBlockDeques() {
      Deque<String> deque = new HybridDeque<>();
      deque.offerFirst("A");
      deque.offerFirst("B");
      deque.offerFirst("C");
      sDeque.offerFirst("A");
      sDeque.offerFirst("B");
      sDeque.offerFirst("C");
      assertTrue(deque.equals(sDeque));
      equalsCount++;
    }

    @Test
    public void testEqualsEqualMultipleBlockDeques() {
      Deque<Integer> deque = new HybridDeque<>();
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
        deque.offerLast(i);
      }
      assertTrue(deque.equals(iDeque));
      equalsCount++;
    }

    @Test
    public void testEqualsNotEqualDifferentSizes() {
      Deque<Integer> deque = new HybridDeque<>();
      for (int i = 0; i < BLOCK_SIZE * 3; i++) {
        iDeque.offerLast(i);
        deque.offerLast(i);
      }
      deque.offerLast(-1);
      assertFalse(deque.equals(iDeque));
      assertFalse(iDeque.equals(deque));
      equalsCount++;
    }

    @Test
    public void testEqualsNotEqualDifferentContents() {
      Deque<String> deque = new HybridDeque<>();
      deque.offerFirst("A");
      deque.offerFirst("B");
      deque.offerFirst("C");
      sDeque.offerFirst("A");
      sDeque.offerFirst("C");
      sDeque.offerFirst("C");
      assertFalse(deque.equals(sDeque));
      assertFalse(sDeque.equals(deque));
      equalsCount++;
    }

    @Test
    @Grading(points = "5")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForEquals() {
      assertAllTestsPassed("(5 pts) equals()", equalsCount, 9);
    }
  }

  // -----------------------------------
  // Test Alternate Block Sizes
  // -----------------------------------

  @Nested
  @Order(10)
  @TestMethodOrder(OrderAnnotation.class)
  public class AlternateBlockSizesTests {

    private static int alternateBlockSizesCount = 0;

    @Test
    public void testAllMethodsBlockSize64() {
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

      alternateBlockSizesCount++;
    }

    @Test
    public void testAllMethodsAlternateBlockSizes() {
      HybridDeque.setBlockSize(8);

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


      HybridDeque.setBlockSize(128);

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

      alternateBlockSizesCount++;
    }

    @Test
    @Grading(points = "4")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForBlockSize() {
      assertAllTestsPassed("(4 pts) Alternate block size tests", alternateBlockSizesCount, 2);
    }
  }

  // -----------------------------------
  // TESTS FOR EFFICIENCY
  // -----------------------------------

  @Nested
  @Order(11)
  @TestMethodOrder(OrderAnnotation.class)
  public class EfficiencyTests {

    private static int efficiencyCount = 0;

    private double sizeEfficiency() {
      Deque<Integer> deque = new HybridDeque<>();
      long startTime;
      long endTime;


      for (int i = 0; i < 2000; i++) {
        deque.add(i);
      }

      startTime = System.nanoTime();
      for (int i = 0; i < 500; i++) {
        deque.size();
      }
      endTime = System.nanoTime();

      double secondsSmall = (endTime - startTime) / 1000000000.0;

      // increase size to 20000
      for (int i = 0; i < 18000; i++) {
        deque.add(i);
      }
      startTime = System.nanoTime();
      for (int i = 0; i < 500; i++) {
        deque.size();
      }
      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;

      System.out.println("size() | small: " + secondsSmall + " vs big: " + secondsBig + " | ratio: "
          + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testSizeEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += sizeEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 3, "It looks like you don't have an O(1) size method." + " (Instructor: "
          + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double clearEfficiency() {
      Deque<Integer> deque = new HybridDeque<>();
      long startTime;
      long endTime;
      long totalTimeSmall = 0;
      long totalTimeBig = 0;

      for (int i = 0; i < 1000; i++) {
        for (int j = 0; j < 100; j++) {
          deque.add(i);
        }
        startTime = System.nanoTime();
        deque.clear();
        endTime = System.nanoTime();
        totalTimeSmall += endTime - startTime;
      }

      double secondsSmall = (totalTimeSmall) / 1000000000.0;


      for (int i = 0; i < 1000; i++) {
        for (int j = 0; j < 1000; j++) {
          deque.add(i);
        }
        startTime = System.nanoTime();
        deque.clear();
        endTime = System.nanoTime();
        totalTimeBig += endTime - startTime;
      }

      double secondsBig = (totalTimeBig) / 1000000000.0;

      System.out.println("clear() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testClearEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += clearEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 3, "It looks like you don't have an O(1) clear method." + " (Instructor: "
          + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double offerLastEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;

      startTime = System.nanoTime();
      for (int i = 0; i < 2000; i++) {
        deque1.offerLast(i);
      }
      endTime = System.nanoTime();

      double secondsSmall = (endTime - startTime) / 1000000000.0;

      startTime = System.nanoTime();
      for (int i = 0; i < 20000; i++) {
        deque2.offerLast(i);
      }
      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("offerLast() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testOfferLastEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += offerLastEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30, "It looks like you don't have an O(1) offerLast method."
          + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double offerFirstEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;

      startTime = System.nanoTime();
      for (int i = 0; i < 2000; i++) {
        deque1.offerFirst(i);
      }
      endTime = System.nanoTime();

      double secondsSmall = (endTime - startTime) / 1000000000.0;

      startTime = System.nanoTime();
      for (int i = 0; i < 20000; i++) {
        deque2.offerFirst(i);
      }
      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("offerFirst() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testOfferFirstEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += offerFirstEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30,
          "It looks like you don't have an O(1) offerFirst method." + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double pollLastEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;


      for (int i = 0; i < 2000; i++) {
        deque1.offerLast(i);
      }

      startTime = System.nanoTime();
      for (int i = 0; i < 2000; i++) {
        deque1.pollLast();
      }
      endTime = System.nanoTime();

      double secondsSmall = (endTime - startTime) / 1000000000.0;

      for (int i = 0; i < 20000; i++) {
        deque2.offerLast(i);
      }


      startTime = System.nanoTime();
      for (int i = 0; i < 20000; i++) {
        deque2.pollLast();
      }
      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("pollLast() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testPollLastEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += pollLastEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30,
          "It looks like you don't have an O(1) pollLast method." + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double pollFirstEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;


      for (int i = 0; i < 2000; i++) {
        deque1.offerLast(i);
      }

      startTime = System.nanoTime();
      for (int i = 0; i < 2000; i++) {
        deque1.pollFirst();
      }
      endTime = System.nanoTime();

      double secondsSmall = (endTime - startTime) / 1000000000.0;

      for (int i = 0; i < 20000; i++) {
        deque2.offerLast(i);
      }


      startTime = System.nanoTime();
      for (int i = 0; i < 20000; i++) {
        deque2.pollFirst();
      }
      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("pollFirst | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testPollFirstEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += pollFirstEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30,
          "It looks like you don't have an O(1) pollFirst method." + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double forwardIteratorEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;
      int total = 0;

      for (int i = 0; i < 1000; i++) {
        deque1.offerFirst(i);
      }

      startTime = System.nanoTime();
      for (Integer i : deque1) {
        total += i;
      }

      endTime = System.nanoTime();
      double secondsSmall = (endTime - startTime) / 1000000000.0;

      for (int i = 0; i < 10000; i++) {
        deque2.offerFirst(i);
      }

      startTime = System.nanoTime();
      for (Integer i : deque2) {
        total += i;
      }

      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("iterator | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testForwardIteratorEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += forwardIteratorEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30,
          "It looks like there is an efficiency problem with your forward iterator. Make sure you are not performing unnecessary operations!"
              + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double forwardIteratorNextEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;
      int total = 0;

      for (int i = 0; i < 1000; i++) {
        deque1.offerFirst(i);
      }
      Iterator<Integer> it;

      startTime = System.nanoTime();
      for (int trial = 0; trial < 100; trial++) {
        it = deque1.iterator();
        it.next();
      }

      endTime = System.nanoTime();
      double secondsSmall = (endTime - startTime) / 1000000000.0;


      for (int i = 0; i < 10000; i++) {
        deque2.offerFirst(i);
      }

      startTime = System.nanoTime();

      for (int trial = 0; trial < 100; trial++) {
        it = deque1.iterator();
        it.next();
      }

      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("iterator.next() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testForwardIteratorNextEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += forwardIteratorNextEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 3,
          "It looks like there is an efficiency problem with your forward iterator. Any single call to next should be O(1)."
              + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double descendingIteratorEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;
      int total = 0;

      for (int i = 0; i < 1000; i++) {
        deque1.offerFirst(i);
      }
      Iterator<Integer> di;

      startTime = System.nanoTime();
      di = deque1.descendingIterator();
      while (di.hasNext()) {
        total += di.next();
      }

      endTime = System.nanoTime();
      double secondsSmall = (endTime - startTime) / 1000000000.0;


      for (int i = 0; i < 10000; i++) {
        deque2.offerFirst(i);
      }

      startTime = System.nanoTime();
      di = deque2.descendingIterator();
      while (di.hasNext()) {
        total += di.next();
      }

      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("desc_iterator | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testDescendingIteratorEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += descendingIteratorEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30,
          "It looks like there is an efficiency problem with your descending iterator. Make sure you are not performing unnecessary operations!"
              + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double descendingIteratorNextEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;
      int total = 0;

      for (int i = 0; i < 1000; i++) {
        deque1.offerFirst(i);
      }
      Iterator<Integer> it;

      startTime = System.nanoTime();
      for (int trial = 0; trial < 100; trial++) {
        it = deque1.descendingIterator();
        it.next();
      }

      endTime = System.nanoTime();
      double secondsSmall = (endTime - startTime) / 1000000000.0;


      for (int i = 0; i < 10000; i++) {
        deque2.offerFirst(i);
      }

      startTime = System.nanoTime();

      for (int trial = 0; trial < 100; trial++) {
        it = deque1.descendingIterator();
        it.next();
      }

      endTime = System.nanoTime();

      double secondsBig = (endTime - startTime) / 1000000000.0;
      System.out.println("desc_iterator.next() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testDescendingIteratorNextEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += descendingIteratorNextEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 3,
          "It looks like there is an efficiency problem with your descending iterator. Any single call to next should be O(1)."
              + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    private double equalsEfficiency() {
      Deque<Integer> deque1 = new HybridDeque<>();
      Deque<Integer> deque2 = new HybridDeque<>();
      long startTime;
      long endTime;


      for (int i = 0; i < 1000; i++) {
        deque1.offerFirst(i);
      }
      for (int i = 0; i < 1000; i++) {
        deque2.offerFirst(i);
      }

      startTime = System.nanoTime();
      for (int trial = 0; trial < 2; trial++) {
        assertTrue(deque1.equals(deque2));
        assertTrue(deque2.equals(deque1));
      }
      endTime = System.nanoTime();
      double secondsSmall = (endTime - startTime) / 1000000000.0;


      for (int i = 0; i < 9000; i++) {
        deque1.offerFirst(i);
      }
      for (int i = 0; i < 9000; i++) {
        deque2.offerFirst(i);
      }

      startTime = System.nanoTime();
      for (int trial = 0; trial < 2; trial++) {
        assertTrue(deque1.equals(deque2));
        assertTrue(deque2.equals(deque1));
      }

      endTime = System.nanoTime();
      double secondsBig = (endTime - startTime) / 1000000000.0;

      System.out.println("equals() | small: " + secondsSmall + " vs big: " + secondsBig
          + " | ratio: " + secondsBig / secondsSmall);

      return secondsBig / secondsSmall;
    }

    @Test
    void testEqualsEfficiency() {

      final int TRIALS = 3;

      double ratio = 0;
      for (int i = 0; i < TRIALS; i++) {
        ratio += equalsEfficiency();
      }
      ratio /= TRIALS;

      assertTrue(ratio < 30,
          "It looks like there is an efficiency problem with your equals method. You may need to rethink your approach."
              + " (Instructor: " + (int) (ratio) + ")");

      efficiencyCount++;
    }

    @Test
    @Grading(points = "5")
    @Order(Integer.MAX_VALUE)
    public void passedTestsForEfficiency() {
      assertAllTestsPassed("(5 pts) Efficiency tests", efficiencyCount, 11);
    }
  }
}
