import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;

/**
 * Submission tests for Singly-Linked List lab.
 *
 * (Note that the organization of these tests doesn't follow unit-testing best
 * practices. Each test should be smaller and test only a limited condition.)
 *
 * @author CS 240 Instructors
 *
 */
class GradescopeSinglyLinkedListTest {

  @Test
  @Grading(points = "2")
  void testGet() {
    SinglyLinkedList<String> list = new SinglyLinkedList<>();
    list.addFirst("D");
    list.addFirst("C");
    list.addFirst("B");
    list.addFirst("A");

    assertEquals("A", list.get(0));
    assertEquals("B", list.get(1));
    assertEquals("C", list.get(2));
    assertEquals("D", list.get(3));

    assertEquals(4, list.size()); // make sure get didn't somehow break the size.

    assertThrows(IndexOutOfBoundsException.class, () -> {
      list.get(-1);
    });

    assertThrows(IndexOutOfBoundsException.class, () -> {
      list.get(4);
    });

    // Make sure generics are set up correctly.
    SinglyLinkedList<Integer> intList = new SinglyLinkedList<>();
    intList.addFirst(7);
    assertEquals(7, intList.get(0));
  }

  @Test
  @Grading(points = "2")
  void testadd() {
    SinglyLinkedList<String> list = new SinglyLinkedList<>();
    list.add("A");
    list.add("B");
    list.add("C");
    list.add("D");

    assertEquals("A", list.get(0));
    assertEquals("B", list.get(1));
    assertEquals("C", list.get(2));
    assertEquals("D", list.get(3));

    assertEquals(4, list.size());
  }

  @Test
  @Grading(points = "2")
  void testContains() {
    SinglyLinkedList<String> list = new SinglyLinkedList<>();

    assertFalse(list.contains("Z"));

    list.addFirst("C");

    assertTrue(list.contains("C"));
    assertFalse(list.contains("Z"));

    list.addFirst("B");
    list.addFirst("A");

    assertFalse(list.contains("Z"));
    assertTrue(list.contains("A"));
    assertTrue(list.contains("B"));
    assertTrue(list.contains("C"));

    // test efficiency
    SinglyLinkedList<Integer> bigList = new SinglyLinkedList<>();
    for (int i = 0; i < 100000; i++) {
      bigList.addFirst(i);
    }

    assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
      assertFalse(bigList.contains(-1));
    });
  }

  @Test
  @Grading(points = "2")
  void testremoveItem() {
    SinglyLinkedList<String> list = new SinglyLinkedList<>();

    list.addFirst("C");
    list.addFirst("B");
    list.addFirst("A");

    list.remove(1);
    assertEquals("[A, C]", list.toString());

    list.remove(0);
    assertEquals("[C]", list.toString());

    list.remove(0);
    assertEquals("[]", list.toString());

    // test efficiency
    SinglyLinkedList<Integer> bigList = new SinglyLinkedList<>();
    for (int i = 0; i < 100000; i++) {
      bigList.addFirst(i);
    }

    assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
      bigList.remove(bigList.size() - 1);
      assertEquals(99999, bigList.size());
    });
  }

  @Test
  @Grading(points = "2")
  void testIterator() {
    SinglyLinkedList<String> list = new SinglyLinkedList<>();

    // Iterator for an empty collection...
    Iterator<String> it = list.iterator();
    assertFalse(it.hasNext());

    assertThrows(NoSuchElementException.class, () -> {
      it.next();
    });

    // Check that it works when elements have been added
    list.addFirst("C");
    list.addFirst("B");
    list.addFirst("A");

    Iterator<String> it1 = list.iterator();

    assertTrue(it1.hasNext());
    assertEquals("A", it1.next());
    assertTrue(it1.hasNext());
    assertEquals("B", it1.next());
    assertTrue(it1.hasNext());
    assertEquals("C", it1.next());
    assertFalse(it1.hasNext());

    assertThrows(NoSuchElementException.class, () -> {
      it1.next();
    });

    // test efficiency
    SinglyLinkedList<Integer> bigList = new SinglyLinkedList<>();
    for (int i = 0; i < 100000; i++) {
      bigList.addFirst(i);
    }

    assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
      long sum = 0;
      for (int cur : bigList) {
        sum += cur;
      }
      assertEquals(4999950000L, sum);
    });
  }
}
