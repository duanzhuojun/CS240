package pas.hybriddeque_part2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Grading Tests for Hybrid Deque PA remove methods.
 *
 * @author Nathan Sprague
 * @version 10/5/17
 *
 */
@TestMethodOrder(OrderAnnotation.class)
public class HybridDequeTestRemoval {

  public static int BLOCK_SIZE = 64;
  private HybridDeque<String> sDeque;
  private HybridDeque<Integer> iDeque;
  private static int passCount = 0;

  @BeforeEach
  public void setUp() throws Exception {
    HybridDeque.setBlockSize(64);
    sDeque = new HybridDeque<>();
    iDeque = new HybridDeque<>();
  }


  // -----------------------------------
  // TESTS FOR removeFirstOccurance
  // -----------------------------------

  @Test
  public void testRemoveFirstOccuranceWithDuplicates() {
    Integer i1 = new Integer(10000);
    Integer i2 = new Integer(10000);
    iDeque.offerLast(i1);
    iDeque.offerLast(i2);
    iDeque.removeFirstOccurrence(10000);
    assertTrue(i2 == iDeque.peekLast());
    passCount++;
  }


  @Test
  public void testRemoveFirstOccuranceReturnsFalseIfElementMissing() {
    Integer i1 = new Integer(10000);
    iDeque.offerLast(i1);
    assertFalse(iDeque.removeFirstOccurrence(-1));
    passCount++;
  }

  @Test
  public void testRemoveFirstOccuranceSingleElementInDeque() {
    sDeque.offerFirst("A");
    sDeque.removeFirstOccurrence("A");
    assertEquals(0, sDeque.size());

    sDeque.offerLast("A");
    sDeque.removeFirstOccurrence("A");
    assertEquals(0, sDeque.size());
    passCount++;
  }

  @Test
  public void testRemoveFirstOccuranceSingleBlockElementInMiddle() {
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
  public void testRemoveFirstOccuranceSingleBlockElementAtLeft() {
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
  public void testRemoveFirstOccuranceSingleBlockElementAtRight() {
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
  public void testRemoveFirstOccuranceFirstElementInSingleBlock() {

    for (int i = 0; i < BLOCK_SIZE / 2; i++) {
      iDeque.offerFirst(i);
    }

    for (int i = BLOCK_SIZE / 2 - 1; i >= 0; i--) {

      assertEquals(new Integer(i), iDeque.peekFirst());
      assertEquals(new Integer(0), iDeque.peekLast());

      iDeque.removeFirstOccurrence(i);

      assertEquals(i, iDeque.size());

    }
    passCount++;
  }

  @Test
  public void testRemoveFirstOccuranceLastElementInSingleBlock() {

    for (int i = 0; i < BLOCK_SIZE / 2; i++) {
      iDeque.offerLast(i);
    }

    int expectedSize = BLOCK_SIZE / 2;
    for (int i = 0; i < BLOCK_SIZE / 2; i++) {

      assertEquals(new Integer(i), iDeque.peekFirst());
      assertEquals(new Integer(BLOCK_SIZE / 2 - 1), iDeque.peekLast());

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
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekFirst());
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekLast());

      iDeque.removeFirstOccurrence(i);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekFirst());
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekLast());

    }

    iDeque.removeFirstOccurrence(BLOCK_SIZE - 1);
    expectedSize--;
    assertEquals(expectedSize, iDeque.size());
    assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekFirst());
    assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekLast());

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
      assertEquals(new Integer(BLOCK_SIZE * 3 - 1), iDeque.peekFirst());
      assertEquals(new Integer(i), iDeque.peekLast());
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
      assertEquals(new Integer(i), iDeque.peekFirst());
      assertEquals(new Integer(0), iDeque.peekLast());
      iDeque.removeFirstOccurrence(i);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
    }
    passCount++;
  }



  // -----------------------------------
  // TESTS FOR removeLastOccurance
  // -----------------------------------


  @Test
  public void testRemoveLastOccuranceReturnsFalseIfElementMissing() {
    Integer i1 = new Integer(10000);
    iDeque.offerLast(i1);
    assertFalse(iDeque.removeLastOccurrence(-1));
    passCount++;
  }

  @Test
  public void testRemoveLastOccuranceWithDuplicates() {
    Integer i1 = new Integer(10000);
    Integer i2 = new Integer(10000);
    iDeque.offerLast(i1);
    iDeque.offerLast(i2);
    iDeque.removeLastOccurrence(10000);
    assertTrue(i1 == iDeque.peekLast());
    passCount++;
  }


  @Test
  public void testRemoveLastOccuranceSingleElementInDeque() {
    sDeque.offerFirst("A");
    sDeque.removeLastOccurrence("A");
    assertEquals(0, sDeque.size());

    sDeque.offerLast("A");
    sDeque.removeLastOccurrence("A");
    assertEquals(0, sDeque.size());
    passCount++;
  }

  @Test
  public void testRemoveLastOccuranceSingleBlockElementInMiddle() {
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
  public void testRemoveLastOccuranceSingleBlockElementAtLeft() {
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
  public void testRemoveLastOccuranceSingleBlockElementAtRight() {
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
  public void testRemoveLastOccuranceFirstElementInSingleBlock() {

    for (int i = 0; i < BLOCK_SIZE / 2; i++) {
      iDeque.offerFirst(i);
    }

    for (int i = BLOCK_SIZE / 2 - 1; i >= 0; i--) {

      assertEquals(new Integer(i), iDeque.peekFirst());
      assertEquals(new Integer(0), iDeque.peekLast());

      iDeque.removeLastOccurrence(i);

      assertEquals(i, iDeque.size());
    }
    passCount++;
  }

  @Test
  public void testRemoveLastOccuranceLastElementInSingleBlock() {

    for (int i = 0; i < BLOCK_SIZE / 2; i++) {
      iDeque.offerLast(i);
    }

    int expectedSize = BLOCK_SIZE / 2;
    for (int i = 0; i < BLOCK_SIZE / 2; i++) {

      assertEquals(new Integer(i), iDeque.peekFirst());
      assertEquals(new Integer(BLOCK_SIZE / 2 - 1), iDeque.peekLast());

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
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekFirst());
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekLast());

      iDeque.removeLastOccurrence(i);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekFirst());
      assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekLast());

    }

    iDeque.removeLastOccurrence(BLOCK_SIZE - 1);
    expectedSize--;
    assertEquals(expectedSize, iDeque.size());
    assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekFirst());
    assertEquals(new Integer(BLOCK_SIZE - 1), iDeque.peekLast());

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
      assertEquals(new Integer(BLOCK_SIZE * 3 - 1), iDeque.peekFirst());
      assertEquals(new Integer(i), iDeque.peekLast());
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
      assertEquals(new Integer(i), iDeque.peekFirst());
      assertEquals(new Integer(0), iDeque.peekLast());
      iDeque.removeLastOccurrence(i);
      expectedSize--;
      assertEquals(expectedSize, iDeque.size());
    }
    passCount++;
  }

  // -----------------------------------
  // TESTS FOR ascending iterator remove
  // -----------------------------------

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
      assertEquals(new Integer(expected), it.next());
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


  // -----------------------------------
  // TESTS FOR descending iterator remove
  // -----------------------------------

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
      assertEquals(new Integer(expected), it.next());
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
