import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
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
public class HybridDequeTest {

  public static int BLOCK_SIZE = 64;
  private HybridDeque<String> sDeque;
  private HybridDeque<Integer> iDeque;
  private static int passCount = 0;

  @BeforeEach
  public void setUp() throws Exception {
    HybridDeque.setBlockSize(BLOCK_SIZE);
    sDeque = new HybridDeque<>();
    iDeque = new HybridDeque<>();
  }

  @Test
  public void testSizeEmptyDeque() {
    assertEquals(0, iDeque.size());
    passCount++;
  }

  // -----------------------------------
  // TESTS FOR CLEAR
  // -----------------------------------
  @Test
  public void testClearAfterOfferLastSingleBlock() {
    sDeque.offerLast("A");
    sDeque.clear();
    assertEquals(0, sDeque.size());
    passCount++;
  }

  @Test
  public void testClearAfterOfferLastMultipleBlock() {
    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerLast(i);
    }
    iDeque.clear();
    assertEquals(0, iDeque.size());

    passCount++;
  }

  // -----------------------------------
  // TESTS FOR OFFER LAST (NO REMOVAL)
  // -----------------------------------

  @Test
  public void testOfferLastIncrementsSize() {
    sDeque.offerLast("A");
    assertEquals(1, sDeque.size());
    sDeque.offerLast("A");
    assertEquals(2, sDeque.size());

    passCount++;
  }

  @Test
  public void testOfferLastReturnsTrue() {
    assertTrue(sDeque.offerLast("A"));

    passCount++;
  }

  @Test
  public void testOfferLastThenPeekLastInsideFirstBlock() {
    for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(i), iDeque.peekLast());
    }
    passCount++;
  }

  @Test
  public void testOfferLastThenPeekLastMultipleBlocks() {
    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(i), iDeque.peekLast());
    }
    passCount++;
  }

  @Test
  public void testOfferLastThenPeekFirstInsideFirstBlock() {
    for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(0), iDeque.peekFirst());
    }
    passCount++;
  }

  @Test
  public void testOfferLastThenPeekFirstMultipleBlocks() {
    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(0), iDeque.peekFirst());
    }
    passCount++;
  }

  @Test
  public void testOfferLastNullThrowsException() {
    try {
      iDeque.offerLast(null);
    } catch (NullPointerException e) {
      // Great!
      passCount++;
      return;
    }
    fail("offerLast should throw an exception when passed null.");
  }


  // -----------------------------------
  // TESTS FOR OFFER FIRST (NO REMOVAL)
  // -----------------------------------

  @Test
  public void testOfferFirstIncrementsSize() {

    sDeque.offerFirst("A");
    assertEquals(1, sDeque.size());
    sDeque.offerFirst("A");
    assertEquals(2, sDeque.size());
    passCount++;
  }

  @Test
  public void testOfferFirstReturnsTrue() {

    assertTrue(sDeque.offerFirst("A"));
    passCount++;
  }

  @Test
  public void testOfferFirstThenPeekLastInsideFirstBlock() {

    for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(0), iDeque.peekLast());
    }
    passCount++;
  }

  @Test
  public void testOfferFirstThenPeekLastMultipleBlocks() {

    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(0), iDeque.peekLast());
    }
    passCount++;
  }

  @Test
  public void testOfferFirstThenPeekFirstInsideFirstBlock() {

    for (int i = 0; i < BLOCK_SIZE / 2 - 1; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(i), iDeque.peekFirst());
    }
    passCount++;
  }

  @Test
  public void testOfferFirstThenPeekFirstMultipleBlocks() {

    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(i), iDeque.peekFirst());
    }
    passCount++;
  }

  @Test
  public void testOfferFirstNullThrowsException() {

    try {
      iDeque.offerFirst(null);
    } catch (NullPointerException e) {
      // Great!
      passCount++;
      return;
    }
    fail("offerFirst should throw an exception when passed null.");
  }



  // -----------------------------------
  // Tests that peeks return null
  // -----------------------------------
  @Test
  public void testPeekFirstOnEmptyDequeReturnsNull() {

    assertEquals(null, iDeque.peekFirst());
    passCount++;
  }

  @Test
  public void testPeekLastOnEmptyDequeReturnsNull() {

    assertEquals(null, iDeque.peekLast());
    passCount++;
  }

  // -----------------------------------
  // TESTS FOR POLL FIRST
  // -----------------------------------

  @Test
  public void testPollFirstDecrementsSize() {

    iDeque.offerFirst(-100);
    iDeque.offerFirst(-100);
    iDeque.pollFirst();
    assertEquals(1, iDeque.size());
    iDeque.pollFirst();
    assertEquals(0, iDeque.size());
    passCount++;
  }

  @Test
  public void testPollFirstReturnsNullOnEmptyDeque() {

    assertEquals(null, iDeque.pollFirst());
    passCount++;
  }

  @Test
  public void testPollFirstReturnsNullOnEmptyDequeAfterItemRemoved() {

    iDeque.offerFirst(1);
    iDeque.pollFirst();
    assertEquals(null, iDeque.pollFirst());
    passCount++;
  }

  @Test
  public void testPollFirstAfterOfferLastSingleBlockAlternating() {

    iDeque.offerLast(-1);

    // offer then poll one at a time
    for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(i - 1), iDeque.pollFirst());
    }
    passCount++;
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
    passCount++;
  }

  @Test
  public void testPollFirstAfterOfferFirstSingleBlockAlternating() {

    iDeque.offerFirst(-100);

    // offer then poll one at a time
    for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(i), iDeque.pollFirst());
    }
    passCount++;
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
    passCount++;
  }

  @Test
  public void testPollFirstAfterOfferLastMultipleBlocksAlternating() {

    iDeque.offerLast(-1);


    // offer then poll one at a time
    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(i - 1), iDeque.pollFirst());
    }
    passCount++;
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
    passCount++;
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
    passCount++;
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
    passCount++;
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
    passCount++;
  }


  // -----------------------------------
  // TESTS FOR POLL LAST
  // -----------------------------------

  @Test
  public void testPollLastDecrementsSize() {

    iDeque.offerLast(-100);
    iDeque.offerLast(-100);
    iDeque.pollLast();
    assertEquals(1, iDeque.size());
    iDeque.pollLast();
    assertEquals(0, iDeque.size());
    passCount++;
  }

  @Test
  public void testPollLastReturnsNullOnEmptyDeque() {

    assertEquals(null, iDeque.pollLast());
    passCount++;
  }

  @Test
  public void testPollLastReturnsNullOnEmptyDequeAfterItemRemoved() {

    iDeque.offerLast(1);
    iDeque.pollLast();
    assertEquals(null, iDeque.pollLast());
    passCount++;
  }

  @Test
  public void testPollLastAfterOfferFirstSingleBlockAlternating() {

    iDeque.offerFirst(-1);

    // offer then poll one at a time
    for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(i - 1), iDeque.pollLast());
    }
    passCount++;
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
    passCount++;
  }

  @Test
  public void testPollLastAfterOfferLastSingleBlockAlternating() {

    iDeque.offerLast(-100);

    // offer then poll one at a time
    for (int i = 0; i < BLOCK_SIZE / 2 - 2; i++) {
      iDeque.offerLast(i);
      assertEquals(Integer.valueOf(i), iDeque.pollLast());
    }
    passCount++;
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
    passCount++;
  }

  @Test
  public void testPollLastAfterOfferFirstMultipleBlocksAlternating() {

    iDeque.offerFirst(-1);


    // offer then poll one at a time
    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerFirst(i);
      assertEquals(Integer.valueOf(i - 1), iDeque.pollLast());
    }
    passCount++;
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
    passCount++;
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
    passCount++;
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
    passCount++;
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
    passCount++;
  }

  // -----------------------------------
  // TESTS FOR FORWARD ITERATION (NO REMOVAL)
  // -----------------------------------

  @Test
  public void testEmptyForwardIteratorNextThrowsException() {

    Iterator<Integer> it = iDeque.iterator();
    try {
      it.next();

    } catch (NoSuchElementException e) {
      passCount++;
      return;
    }
    fail("Iterator should throw NoSuchElementException "
        + "when next is called and the collection is empty");
  }

  @Test
  public void testForwardIteratorEmptyDequeHasNextFalse() {
    Iterator<Integer> it = iDeque.iterator();
    assertFalse(it.hasNext());
    passCount++;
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
    passCount++;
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
    passCount++;
  }

  // -----------------------------------
  // TESTS FOR Descending (NO REMOVAL)
  // -----------------------------------

  @Test
  public void testEmptyReverseIteratorNextThrowsException() {

    Iterator<Integer> it = iDeque.descendingIterator();
    try {
      it.next();

    } catch (NoSuchElementException e) {
      passCount++;
      return;
    }
    fail("Iterator should throw NoSuchElementException "
        + "when next is called and the collection is empty");
  }

  @Test
  public void testReverseIteratorEmptyDequeHasNextFalse() {
    Iterator<Integer> it = iDeque.descendingIterator();
    assertFalse(it.hasNext());
    passCount++;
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
    passCount++;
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
    passCount++;

  }

  // -----------------------------------
  // TESTS FOR Equals
  // -----------------------------------

  @Test
  public void testEqualsNotEqualToNull() {
    assertFalse(sDeque.equals(null));
    passCount++;
  }

  @Test
  public void testEqualsTwoEmptyDeques() {
    Deque<String> deque = new HybridDeque<>();
    assertTrue(deque.equals(sDeque));
    passCount++;
  }

  @Test
  public void testEqualsEmptyDequeDoesNotEqualArrayList() {
    ArrayList<String> list = new ArrayList<>();
    assertFalse(sDeque.equals(list));
    passCount++;
  }

  @Test
  public void testEqualsSingleBlockDequeEqualToSelf() {
    sDeque.offerFirst("A");
    sDeque.offerFirst("B");
    sDeque.offerFirst("C");
    assertTrue(sDeque.equals(sDeque));
    passCount++;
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
    passCount++;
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
    passCount++;
  }

  @Test
  public void testEqualsEqualMultipleBlockDeques() {
    Deque<Integer> deque = new HybridDeque<>();
    for (int i = 0; i < BLOCK_SIZE * 3; i++) {
      iDeque.offerLast(i);
      deque.offerLast(i);
    }
    assertTrue(deque.equals(iDeque));
    passCount++;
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
    passCount++;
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
    passCount++;
  }

  // -----------------------------------
  // Efficiency Tests
  // -----------------------------------

//  @Test
//  public void testEfficiencyManyOffersManyPolls() {
//    Deque<Integer> deque = new HybridDeque<>();
//
//    int num = 50000;
//
//    for (int i = 0; i < num; i++) {
//      deque.offerLast(i);
//
//    }
//    for (int i = 0; i < num; i++) {
//      deque.offerFirst(i);
//    }
//
//    for (int i = 0; i < num; i++) {
//      assertEquals(num - i - 1, deque.pollLast());
//
//    }
//    for (int i = 0; i < num; i++) {
//      assertEquals(num - i - 1, deque.pollFirst());
//    }
//    passCount++;
//  }


//  @Test
//  public void testEfficiencyIterator() {
//    Deque<Integer> deque = new HybridDeque<>();
//
//    int num = 100000;
//
//    for (int i = 0; i < num; i++) {
//      deque.offerLast(i);
//    }
//    Iterator<Integer> it = deque.iterator();
//
//    for (int i = 0; i < num; i++) {
//      assertEquals(it.next(), i);
//    }
//    passCount++;
//
//  }

//  @Test
//  public void testEfficiencyDescendingIterator() {
//    Deque<Integer> deque = new HybridDeque<>();
//
//    int num = 100000;
//
//    for (int i = 0; i < num; i++) {
//      deque.offerFirst(i);
//    }
//    Iterator<Integer> it = deque.descendingIterator();
//
//    for (int i = 0; i < num; i++) {
//      assertEquals(it.next(), i);
//    }
//    passCount++;
//  }

  // -----------------------------------
  // Test Alternate Block Sizes
  // -----------------------------------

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

    passCount++;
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

    passCount++;
  }


  @Test
  void testSizeEfficiency() {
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

    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 2 * secondsSmall, "It looks like you don't have an O(1) size method.");
    passCount++;

  }

  @Test
  void testClearEfficiency() {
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

    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 2 * secondsSmall, "It looks like you don't have an O(1) clear method.");
    passCount++;

  }


  @Test
  void testOfferLastEfficiency() {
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
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like you don't have an O(1) offerLast method.");

    passCount++;
  }

  @Test
  void testOfferFirstEfficiency() {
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
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like you don't have an O(1) offerFirst method.");

    passCount++;
  }


  @Test
  void testPollLastEfficiency() {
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
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like you don't have an O(1) pollLast method.");
    passCount++;

  }


  @Test
  void testPollFirstEfficiency() {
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
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like you don't have an O(1) pollFirst method.");
    passCount++;

  }

  @Test
  void testForwardIteratorEfficiency() {
    Deque<Integer> deque1 = new HybridDeque<>();
    Deque<Integer> deque2 = new HybridDeque<>();
    long startTime;
    long endTime;
    int total = 0;

    for (int i = 0; i < 1000; i++) {
      deque1.offerFirst(i);
    }

    startTime = System.nanoTime();
    for (int trial = 0; trial < 3; trial++) {
      for (Integer i : deque1) {
        total += i;
      }
    }

    endTime = System.nanoTime();
    double secondsSmall = (endTime - startTime) / 1000000000.0;


    for (int i = 0; i < 10000; i++) {
      deque2.offerFirst(i);
    }

    startTime = System.nanoTime();
    for (int trial = 0; trial < 3; trial++) {

      for (Integer i : deque2) {
        total += i;
      }
    }

    endTime = System.nanoTime();

    double secondsBig = (endTime - startTime) / 1000000000.0;
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like there is an efficiency problem with your forward iterator.");
    passCount++;
  }

  @Test
  void testForwardIteratorNextEfficiency() {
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
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 2 * secondsSmall,
        "It looks like there is an efficiency problem with your forward iterator. Any single call to next should be O(1).");
    passCount++;
  }



  @Test
  void testDescendingIteratorEfficiency() {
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
    for (int trial = 0; trial < 3; trial++) {
      di = deque1.descendingIterator();
      while (di.hasNext()) {
        total += di.next();
      }
    }

    endTime = System.nanoTime();
    double secondsSmall = (endTime - startTime) / 1000000000.0;


    for (int i = 0; i < 10000; i++) {
      deque2.offerFirst(i);
    }

    startTime = System.nanoTime();
    for (int trial = 0; trial < 3; trial++) {

      di = deque2.descendingIterator();
      while (di.hasNext()) {
        total += di.next();
      }

    }

    endTime = System.nanoTime();

    double secondsBig = (endTime - startTime) / 1000000000.0;
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like there is an efficiency problem with your descending iterator.");
    passCount++;

  }

  @Test
  void testDescendingIteratorNextEfficiency() {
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
    System.out.println("" + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 2 * secondsSmall,
        "It looks like there is an efficiency problem with your descending iterator. Any single call to next should be O(1).");

    passCount++;
  }

  @Test
  void testEqualsEfficiency() {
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

    System.out.println("Equals: " + secondsSmall + " " + secondsBig + " " + secondsBig / secondsSmall);

    assertTrue(secondsBig < 20 * secondsSmall,
        "It looks like there is an efficiency problem with your forward iterator.");
    passCount++;

  }

}
