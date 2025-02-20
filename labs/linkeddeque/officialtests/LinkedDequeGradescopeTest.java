import static org.junit.jupiter.api.Assertions.*;
import java.util.Deque;
import java.util.Iterator;
import org.junit.jupiter.api.Test;

public class LinkedDequeGradescopeTest {

  @Test
  public void testOfferLast() {
    Deque<Integer> deque = new LinkedDeque<>();

    deque.offerLast(149);
    assertEquals(1, deque.size(), "Testing size after one offerLast() call.");
    assertEquals(149, deque.peekLast(), "After offerLast(149), expected 149 as the last element in: " + deque + ".");

    deque.offerLast(159);
    assertEquals(2, deque.size(), "Testing size after two offerLast() calls.");
    assertEquals(159, deque.peekLast(), "After offerLast(159), expected 159 as the last element in: " + deque + ".");

    deque.offerLast(240);
    assertEquals(3, deque.size(), "Testing size after three offerLast() calls.");
    assertEquals(240, deque.peekLast(), "After offerLast(240), expected 240 as the last element in: " + deque + ".");
  }

  @Test
  public void testMultipleOffers() {
    Deque<String> deque = new LinkedDeque<>();

    deque.offerFirst("A");
    deque.offerFirst("B");
    deque.offerFirst("C");

    assertEquals(3, deque.size(), "Testing size after three offerFirst() calls.");
    assertEquals("C", deque.peekFirst(), "peekFirst() expected 'C'. Deque contains:" + deque + ".");
    assertEquals("A", deque.peekLast(), "peekLast() expected 'A'. Deque contains:" + deque + ".");
    assertEquals("[C, B, A]", deque.toString(), "Testing offerFirst().");

    deque.offerLast("D");
    deque.offerLast("E");
    deque.offerLast("F");

    assertEquals(6, deque.size(), "Testing size after three offerFirst() and three offerLast() calls.");
    assertEquals("C", deque.peekFirst(), "peekFirst() expected 'C'. Deque contains:" + deque + ".");
    assertEquals("F", deque.peekLast(), "peekLast() expected 'F'. Deque contains:" + deque + ".");
    assertEquals("[C, B, A, D, E, F]", deque.toString(), "Testing offerLast() after offerFirst().");
  }

  @Test
  public void testPollFirst() {
    LinkedDeque<Integer> deque = new LinkedDeque<>();
    deque.offerFirst(240);
    deque.offerFirst(159);
    deque.offerFirst(149);

    assertEquals(149, deque.pollFirst(), "Expected 149 as the first element for [149, 159, 240].");
    assertEquals(2, deque.size(), "Testing size after calling pollFirst() once.");
    assertEquals("[159, 240]", deque.toString(), "If pollFirst() is called on [149, 159, 240], there should no longer be any references to 149 in the deque!");

    assertEquals(159, deque.pollFirst(), "Expected 159 as the first element for [159, 240].");
    assertEquals(1, deque.size(), "Testing size after calling pollFirst() twice.");

    assertEquals(240, deque.pollFirst(), "Expected 240 as the first element for [240].");
    assertEquals(0, deque.size(), "Testing size after calling pollFirst() thrice.");

    assertNull(deque.pollFirst(), "Expected pollFirst() to return null for an empty deque.");
  }

  @Test
  public void testPollLast() {
    LinkedDeque<Integer> deque = new LinkedDeque<>();
    deque.offerLast(240);
    deque.offerLast(159);
    deque.offerLast(149);

    assertEquals(149, deque.pollLast(), "Expected 149 as the last element for [240, 159, 149].");
    assertEquals(2, deque.size(), "Testing size after calling pollLast() once.");
    assertEquals("[240, 159]", deque.toString(), "If pollLast() is called on [240, 159, 149], there should no longer be any references to 149 in the deque!");

    assertEquals(159, deque.pollLast(), "Expected 159 as the last element for [240, 159].");
    assertEquals(1, deque.size(), "Testing size after calling pollLast() twice.");

    assertEquals(240, deque.pollLast(), "Expected 240 as the last element for [240].");
    assertEquals(0, deque.size(), "Testing size after calling pollLast() thrice.");

    assertNull(deque.pollLast(), "Expected pollLast() to return null for an empty deque.");
  }

  @Test
  public void testMultipleOffersAndPolls() {
    Deque<Integer> deque = new LinkedDeque<>();

    deque.offerFirst(1);
    deque.offerLast(2);
    deque.offerFirst(3);
    deque.offerLast(4);
    deque.offerFirst(5);
    deque.offerLast(6);

    assertEquals(6, deque.size(), "Testing size after multiple offerFirst() and offerLast() calls.");
    assertEquals("[5, 3, 1, 2, 4, 6]", deque.toString(), "Mismatch between expected and actual deque contents.");
    assertEquals(5, deque.pollFirst(), "Expected 5 as the first element for [5, 3, 1, 2, 4, 6].");
    assertEquals(6, deque.pollLast(), "Expected 6 as the last element for [3, 1, 2, 4, 6].");
  }

  @Test
  public void testIteratorOneItemRemove() {
    LinkedDeque<Integer> deque = new LinkedDeque<>();

    deque.offerFirst(1);

    Iterator<Integer> iter = deque.iterator();
    assertTrue(iter.hasNext(), "Expected hasNext() to return true for a deque with one element.");
    assertEquals(1, iter.next(), "Expected next() to return the only element in the deque.");
    assertFalse(iter.hasNext(), "Expected hasNext() to return false after calling next() once.");

    iter.remove();
    assertEquals("[]", deque.toString(), "Expected deque contents to be [] after removing the only element.");
    assertEquals(0, deque.size(), "Testing size after removing the only element.");
    assertThrows(IllegalStateException.class, () -> iter.remove(), "Expected remove() to throw an IllegalStateException after calling it twice.");
  }

  @Test
  public void testIteratorAdd123ThenRemove() {
    LinkedDeque<Integer> deque = new LinkedDeque<>();

    deque.offerLast(1);
    deque.offerLast(2);
    deque.offerLast(3);

    assertEquals("[1, 2, 3]", deque.toString(), "Expected deque contents to be [1, 2, 3] before removing.");

    Iterator<Integer> iter = deque.iterator();
    assertTrue(iter.hasNext(), "Expected hasNext() to return true for a deque with three elements.");
    assertEquals(1, iter.next(), "Expected next() to return the first element in the deque.");
    assertEquals(3, deque.size(), "Expected iterator not to affect the size of the deque.");

    iter.remove();
    assertEquals("[2, 3]", deque.toString(), "Expected deque contents to be [2, 3] after removing the first element.");
    assertEquals(2, deque.size(), "Testing size after removing the first element.");
    assertEquals(2, iter.next(), "Expected next() to return the second element in the deque.");

    iter.remove();
    assertEquals("[3]", deque.toString(), "Expected deque contents to be [3] after removing the second element.");
    assertEquals(1, deque.size(), "Testing size after removing the second element.");
    assertEquals(3, iter.next(), "Expected next() to return the last element in the deque.");

    iter.remove();
    assertEquals("[]", deque.toString(), "Expected deque contents to be [] after removing the last element.");
    assertEquals(0, deque.size(), "Testing size after removing the last element.");
    assertThrows(IllegalStateException.class, () -> iter.remove(), "Expected remove() to throw an IllegalStateException after calling it twice.");
  }

  @Test
  public void testIteratorRemoveInMiddle() {
    LinkedDeque<Integer> deque = new LinkedDeque<>();

    deque.offerLast(1);
    deque.offerLast(2);
    deque.offerLast(3);

    Iterator<Integer> iter = deque.iterator();
    iter.next();
    iter.next();

    iter.remove();

    assertEquals("[1, 3]", deque.toString(), "Expected deque contents to be [1, 3] after removing the second element.");
    assertEquals(2, deque.size(), "Testing size after removing the second element.");
    assertEquals(3, iter.next(), "Expected next() to return the last element in the deque.");
  }
}
