package pas.hybriddeque;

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
 * @author CS240 Instructors
 * @version Spring 2025
 *
 */
@TestMethodOrder(OrderAnnotation.class)
public class TestBlockSizes {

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
  }
}
