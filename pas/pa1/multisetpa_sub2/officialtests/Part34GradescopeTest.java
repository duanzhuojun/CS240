import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import edu.jmu.cs.gradingtier.unittests.junit.Grading;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;

@TestMethodOrder(OrderAnnotation.class)
class Part34GradescopeTest {
  
  private static int passCount = 0;

  public <T> Multiset<T> makeArrayListMultiset() {
    return new ArrayListMultiset<T>();
  }


  public <T> Multiset<T> makeCounterMultiset() {
    return new CounterMultiset<T>();
  }

  // --------------------------------------------
  // TESTS FOR SIZE
  // --------------------------------------------
  @Test
  public void testArrayListMultisetEmptySizeZero() {
    Multiset<String> set = makeArrayListMultiset();
    assertEquals(0, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetSizeDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    assertEquals(3, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetSizeNoDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    assertEquals(3, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetSizeRemoveDuplicate() {
    Multiset<String> set = makeArrayListMultiset();

    set.add("a");
    set.add("a");
    set.add("b");
    set.remove("a");
    assertEquals(2, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetSizeRemoveNonDuplicate() {
    Multiset<String> set = makeArrayListMultiset();

    set.add("a");
    set.add("b");
    set.add("c");
    set.remove("a");
    assertEquals(2, set.size());
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR MULTIPLE ADD
  // --------------------------------------------
  @Test
  public void testArrayListMultisetAddZeroDoesntChangeSize() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a", 0);
    assertEquals(1, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetAddMultipleAddsCorrectNumber() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a", 4);
    set.add("b", 3);
    assertEquals(4, set.getCount("a"));
    assertEquals(3, set.getCount("b"));
    set.add("b", 10);
    assertEquals(4, set.getCount("a"));
    assertEquals(13, set.getCount("b"));
    assertEquals(17, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetAddMultipleCorrectReturnValue() {
    Multiset<String> set = makeArrayListMultiset();
    assertEquals(0, set.add("a", 4));
    set.add("a");
    assertEquals(5, set.add("a", 3));
    assertEquals(0, set.add("b", 10));
    assertEquals(10, set.add("b", 1));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR CONTAINS
  // --------------------------------------------

  @Test
  public void testArrayListMultisetContainsSetEmpty() {
    Multiset<String> set = makeArrayListMultiset();

    assertFalse(set.contains("a"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetContainsTrueOneElement() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    assertTrue(set.contains("a"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetContainsFalseOneElement() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    assertFalse(set.contains("tree"));
    assertFalse(set.contains("house"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetContainsMultipleElementsNoDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");

    assertTrue(set.contains("a"));
    assertTrue(set.contains("b"));
    assertTrue(set.contains("c"));
    assertTrue(set.contains("d"));
    assertFalse(set.contains("q"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetContainsMultipleElementsWithDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    assertTrue(set.contains("a"));
    assertTrue(set.contains("b"));
    assertTrue(set.contains("c"));
    assertFalse(set.contains("q"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetContainsAfterRemovalNoDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");
    set.add("e");
    set.remove("a");
    set.remove("c");
    set.remove("e");

    assertFalse(set.contains("a"));
    assertFalse(set.contains("c"));
    assertFalse(set.contains("e"));
    assertTrue(set.contains("b"));
    assertTrue(set.contains("d"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetContainsAfterRemovalWithDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("c");
    set.add("c");
    set.add("e");
    set.add("e");

    set.remove("a");
    set.remove("c");
    set.remove("e");
    assertTrue(set.contains("a"));
    assertTrue(set.contains("c"));
    assertTrue(set.contains("e"));

    set.remove("a");
    set.remove("c");
    set.remove("e");
    assertFalse(set.contains("a"));
    assertFalse(set.contains("c"));
    assertFalse(set.contains("e"));

    passCount++;
  }

  @SuppressWarnings("unlikely-arg-type")
  @Test
  public void testArrayListMultisetContainsObjectArgument() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    Integer integer = Integer.valueOf(3);
    assertFalse(set.contains(integer));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR COUNT
  // --------------------------------------------
  @Test
  public void testArrayListMultisetCountSetEmpty() {
    Multiset<String> set = makeArrayListMultiset();

    assertEquals(0, set.getCount("A"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountZeroNonEmpty() {
    Multiset<String> set = makeArrayListMultiset();

    set.add("B");
    assertEquals(0, set.getCount("A"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountOneOneElement() {
    Multiset<String> set = makeArrayListMultiset();

    set.add("C");
    assertEquals(1, set.getCount("C"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountMultipleElementsNoDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");

    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(1, set.getCount("c"));
    assertEquals(1, set.getCount("d"));
    assertEquals(0, set.getCount("q"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountMultipleElementsWithDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    assertEquals(2, set.getCount("a"));
    assertEquals(2, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(0, set.getCount("q"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountAfterRemovalNoDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");
    set.add("e");
    set.remove("a");
    set.remove("c");
    set.remove("e");

    assertEquals(0, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(0, set.getCount("c"));
    assertEquals(1, set.getCount("d"));
    assertEquals(0, set.getCount("e"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountAfterRemovalWithDuplicates() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("c");
    set.add("c");
    set.add("e");
    set.add("e");

    set.remove("a");
    set.remove("c");
    set.remove("e");

    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("c"));
    assertEquals(1, set.getCount("e"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetCountObjectArgument() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    Integer integer = Integer.valueOf(3);
    assertEquals(0, set.getCount(integer));

    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR EQUALS
  // --------------------------------------------

  @Test
  public void testArrayListMultisetEqualsNonMultiset() {
    Multiset<String> set = makeArrayListMultiset();

    assertFalse(set.equals("HELLO"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetEqualsEmptyMultisetsAfterRemoval() {
    Multiset<String> set1 = makeArrayListMultiset();
    Multiset<String> set2 = makeArrayListMultiset();
    set1.add("a");
    set1.remove("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    passCount++;
  }

  @Test
  public void testArrayListMultisetEqualsNoRepeats() {
    Multiset<String> set1 = makeArrayListMultiset();
    Multiset<String> set2 = makeArrayListMultiset();
    Multiset<String> set3 = makeArrayListMultiset();

    set1.add("a");
    set1.add("b");
    set1.add("c");
    set1.add("d");

    set2.add("d");
    set2.add("b");
    set2.add("c");
    set2.add("a");

    set3.add("b");
    set3.add("c");
    set3.add("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    assertFalse(set3.equals(set1));
    passCount++;
  }

  @Test
  public void testArrayListMultisetEqualsWithRepeats() {
    Multiset<String> set1 = makeArrayListMultiset();
    Multiset<String> set2 = makeArrayListMultiset();
    Multiset<String> set3 = makeArrayListMultiset();
    set1.add("a");
    set1.add("b");
    set1.add("a");
    set1.add("b");
    set1.add("c");
    set1.add("d");

    set2.add("d");
    set2.add("b");
    set2.add("b");
    set2.add("c");
    set2.add("a");
    set2.add("a");

    set3.add("d");
    set3.add("b");
    set3.add("d");
    set3.add("c");
    set3.add("a");
    set3.add("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    assertFalse(set3.equals(set1));
    assertFalse(set1.equals(set3));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR ITERATOR
  // --------------------------------------------

  @Test
  public void testArrayListMultisetIteratorEmptyHasNext() {
    Multiset<String> set1 = makeArrayListMultiset();
    Iterator<String> it = set1.iterator();

    assertFalse(it.hasNext());
    passCount++;
  }

  @Test
  public void testArrayListMultisetIteratorEmptyNextException() {
    Multiset<String> set1 = makeArrayListMultiset();
    Iterator<String> it = set1.iterator();
    assertThrows(NoSuchElementException.class, () -> it.next());
    passCount++;
  }

  @Test
  public void testArrayListMultisetIteratorNonEmptyNextException() {
    Multiset<String> set1 = makeArrayListMultiset();
    set1.add("a");
    Iterator<String> it = set1.iterator();
    it.next();
    assertThrows(NoSuchElementException.class, () -> it.next());
    passCount++;
  }

  private void testIteration(ArrayList<String> items) {

    // Create a hashmap with item counts
    HashMap<String, Integer> map = new HashMap<>();
    for (String item : items) {
      if (map.containsKey(item)) {
        map.put(item, map.get(item) + 1);
      } else {
        map.put(item, 1);
      }
    }

    // Add all of the items to the multiset
    Multiset<String> set = makeArrayListMultiset();
    for (String item : items) {
      set.add(item);
    }

    // Iterate through the multiset, decrementing counts
    for (String item : set) {
      if (map.containsKey(item)) {
        map.put(item, map.get(item) - 1);
      } else {
        fail();
      }
    }

    // all counts should be 0.
    for (String key : map.keySet()) {
      assertEquals(0, (int) map.get(key));
    }

  }

  @Test
  public void testArrayListMultisetIteratorNoRepeats() {
    ArrayList<String> items = new ArrayList<>();
    items.add("a");
    items.add("b");
    items.add("c");
    items.add("d");
    items.add("e");
    items.add("f");
    testIteration(items);
    passCount++;
  }

  @Test
  public void testArrayListMultisetIteratorWithRepeatsAndRemovals() {
    ArrayList<String> items = new ArrayList<>();
    items.add("a");
    items.add("b");
    items.add("c");
    items.add("d");
    items.add("e");
    items.add("f");

    items.add("a");
    items.add("b");
    items.add("c");
    items.add("d");
    items.add("e");

    items.add("a");
    items.add("b");

    items.remove("a");

    testIteration(items);
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR ITERATOR REMOVE
  // --------------------------------------------
  @Test
  public void testArrayListMultisetIteratorRemoveToCount1() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    Iterator<String> it = set.iterator();

    while (it.hasNext()) { // remove one "b"
      if (it.next().equals("b")) {
        it.remove();
        break;
      }
    }
    assertEquals(2, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(5, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "a"
      if (it.next().equals("a")) {
        it.remove();
        break;
      }
    }
    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(4, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "c"
      if (it.next().equals("c")) {
        it.remove();
        break;
      }
    }
    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(1, set.getCount("c"));
    assertEquals(3, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetIteratorRemoveToCount0() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    Iterator<String> it = set.iterator();

    while (it.hasNext()) { // remove one "b"
      if (it.next().equals("b")) {
        it.remove();
      }
    }
    assertEquals(2, set.getCount("a"));
    assertEquals(0, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(4, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "a"
      if (it.next().equals("a")) {
        it.remove();
      }
    }
    assertEquals(0, set.getCount("a"));
    assertEquals(0, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(2, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "c"
      if (it.next().equals("c")) {
        it.remove();
      }
    }
    assertEquals(0, set.getCount("a"));
    assertEquals(0, set.getCount("b"));
    assertEquals(0, set.getCount("c"));
    assertEquals(0, set.size());
    passCount++;
  }

  @Test
  public void testArrayListMultisetIteratorDoubleRemoveThrowsIllegalStateException() {

    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    Iterator<String> it = set.iterator();
    it.next();
    it.remove();
    try {
      it.remove();
    } catch (IllegalStateException e) {
      // Good!
      passCount++;
      return;
    }
    fail(); // Shouldn't make it here.
  }

  @Test
  public void testArrayListMultisetIteratorRemoveBeforeNextThrowsIllegalStateException() {

    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.add("a");
    Iterator<String> it = set.iterator();
    assertThrows(IllegalStateException.class, () -> it.remove());
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR REMOVEALL and RETAINALL
  // --------------------------------------------

  @Test
  public void testArrayListMultisetRemoveAllUnsupported() {
    Multiset<String> set1 = makeArrayListMultiset();
    assertThrows(UnsupportedOperationException.class, () -> set1.removeAll(set1));
    passCount++;
  }

  @Test
  public void testArrayListMultisetReteainAllUnsupported() {
    Multiset<String> set1 = makeArrayListMultiset();
    assertThrows(UnsupportedOperationException.class, () -> set1.retainAll(set1));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR ADDALL
  // --------------------------------------------
  @Test
  public void testArrayListMultisetAddAll() {
    Multiset<String> set = makeArrayListMultiset();
    ArrayList<String> list = new ArrayList<>();
    list.add("a");
    list.add("a");
    list.add("c");
    list.add("e");
    list.add("e");

    set.addAll(list);

    assertEquals(5, set.size());
    assertEquals(2, set.getCount("a"));
    assertEquals(1, set.getCount("c"));
    assertEquals(2, set.getCount("e"));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR CLEAR
  // --------------------------------------------

  @Test
  public void testArrayListMultisetClear() {
    Multiset<String> set = makeArrayListMultiset();

    set.add("a");
    set.add("a");
    set.add("c");

    set.clear();

    assertEquals(0, set.size());
    assertEquals(0, set.getCount("a"));
    assertEquals(0, set.getCount("c"));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR HASH CODE
  // --------------------------------------------

  // @Test
  // public void testArrayListMultisetHashCodeEmptySets() {
  //   Multiset<String> set1 = makeArrayListMultiset();
  //   Multiset<String> set2 = makeArrayListMultiset();

  //   assertTrue(set1.hashCode() == set2.hashCode());
  //   passCount++;
  // }

  // @Test
  // public void testArrayListMultisetHashCodeEqualNonEmptySets() {
  //   Multiset<String> set1 = makeArrayListMultiset();
  //   Multiset<String> set2 = makeArrayListMultiset();

  //   set1.add("a");
  //   set1.add("b");

  //   set2.add("b");
  //   set2.add("a");

  //   assertTrue(set1.hashCode() == set2.hashCode());
  //   passCount++;
  // }

  // --------------------------------------------
  // TESTS FOR ISEMPTY
  // --------------------------------------------

  @Test
  public void testArrayListMultisetIsEmptyEmpty() {
    Multiset<String> set = makeArrayListMultiset();

    assertTrue(set.isEmpty());
    passCount++;
  }

  @Test
  public void testArrayListMultisetIsEmptyNotEmpty() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    assertFalse(set.isEmpty());
    passCount++;
  }

  @Test
  public void testArrayListMultisetIsEmptyEmptyAfterRemoval() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    set.remove("a");
    assertTrue(set.isEmpty());
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR REMOVE
  // (Note that remove is implicitly covered by lots of other tests. These
  // are mostly intended to test the return value.)
  // --------------------------------------------

  @Test
  public void testArrayListMultisetRemoveFromEmptyReturnsFalse() {
    Multiset<String> set = makeArrayListMultiset();
    assertFalse(set.remove("A"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetRemoveSingletonReturnsTrue() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("A");
    assertTrue(set.remove("A"));
    passCount++;
  }

  @Test
  public void testArrayListMultisetRemoveDuplicateReturnsTrue() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("A");
    set.add("A");
    set.remove("A");
    assertTrue(set.remove("A"));
    passCount++;
  }

  @SuppressWarnings("unlikely-arg-type")
  @Test
  public void testArrayListMultisetRemoveObjectArgument() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("a");
    Integer integer = Integer.valueOf(3);
    assertFalse(set.remove(integer));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR toArray()
  // --------------------------------------------

  // @Test
  // public void testArrayListMultisetToObjectArrayEmptySet() {
  //   Multiset<String> set = makeArrayListMultiset();
  //   Object[] array = set.toArray();
  //   assertEquals(0, array.length);
  //   passCount++;
  // }

  // @Test
  // public void testArrayListMultisetToObjectArrayOneElement() {
  //   Multiset<String> set = makeArrayListMultiset();
  //   set.add("A");
  //   Object[] array = set.toArray();
  //   assertEquals(1, array.length);
  //   assertEquals("A", (String) array[0]);
  //   passCount++;
  // }

  // @Test
  // public void testArrayListMultisetToObjectArrayRepeatedElements() {
  //   Multiset<String> set = makeArrayListMultiset();
  //   set.add("A");
  //   set.add("A");
  //   Object[] array = set.toArray();
  //   assertEquals(2, array.length);
  //   assertEquals("A", (String) array[0]);
  //   assertEquals("A", (String) array[1]);
  //   passCount++;
  // }

  // --------------------------------------------
  // TESTS FOR toArray() (generic)
  // --------------------------------------------

  // @Test
  // public void testArrayListMultisetToGenericArrayEmptySet() {
  //   Multiset<String> set = makeArrayListMultiset();
  //   String[] array = set.toArray(new String[0]);
  //   assertEquals(0, array.length);
  //   passCount++;
  // }

  // @Test
  // public void testArrayListMultisetToGenericArrayOneElement() {
  //   Multiset<String> set = makeArrayListMultiset();
  //   set.add("A");
  //   String[] array = set.toArray(new String[0]);
  //   assertEquals(1, array.length);
  //   assertEquals("A", array[0]);
  //   passCount++;
  // }

  // @Test
  // public void testArrayListMultisetToGenericArrayRepeatedElements() {
  //   Multiset<String> set = makeArrayListMultiset();
  //   set.add("A");
  //   set.add("A");
  //   String[] array = set.toArray(new String[0]);
  //   assertEquals(2, array.length);
  //   assertEquals("A", array[0]);
  //   assertEquals("A", array[1]);
  //   passCount++;
  // }

  // --------------------------------------------
  // TESTS FOR toString()
  // --------------------------------------------

  @Test
  public void testArrayListMultisetToStringEmpty() {
    Multiset<String> set = makeArrayListMultiset();

    assertEquals("[]", set.toString());
    passCount++;
  }

  @Test
  public void testArrayListMultisetToStringSingleElement() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("C");
    set.add("C");

    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testArrayListMultisetToStringDuplicateElement() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("C");
    set.add("C");

    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testArrayListMultisetToStringMultipleElements() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("B");
    set.add("C");
    set.add("C");

    boolean ok = "[C x 2, B x 1]".equals(set.toString()) || "[B x 1, C x 2]".equals(set.toString());
    assertTrue(ok);
    passCount++;
  }

  @Test
  public void testArrayListMultisetToStringAfterRemoval() {
    Multiset<String> set = makeArrayListMultiset();
    set.add("B");
    set.add("C");
    set.add("C");
    set.remove("B");
    assertEquals("[C x 2]", set.toString());
    passCount++;
  }


  // --------------------------------------------
  // TESTS FOR proper use of generics
  // --------------------------------------------
  @Test
  public void testArrayListMultisetMethodsWorkWithIntegerElements() {
    Multiset<Integer> set = makeArrayListMultiset();
    set.add(1);
    set.add(2);
    set.add(5);
    set.add(5);

    assertEquals(4, set.size());
    assertEquals(1, set.getCount(1));
    assertEquals(1, set.getCount(2));
    assertEquals(2, set.getCount(5));

    set.clear();

    set.add(1);
    assertEquals("[1 x 1]", set.toString());

    ArrayList<Integer> list = new ArrayList<Integer>();
    list.add(2);
    set.addAll(list);
    set.contains(4);
    assertFalse(set.equals(list));
    assertFalse(set.isEmpty());

    passCount++;
  }


  // --------------------------------------------
  // TESTS FOR SIZE
  // --------------------------------------------
  @Test
  public void testCounterMultisetEmptySizeZero() {
    Multiset<String> set = makeCounterMultiset();
    assertEquals(set.getClass().getName(), 0, set.size());
    passCount++;
  }

  @Test
  public void testCounterMultisetSizeDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    assertEquals(set.getClass().getName(), 3, set.size());
    passCount++;
  }

  @Test
  public void testCounterMultisetSizeNoDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    assertEquals(set.getClass().getName(), 3, set.size());
    passCount++;
  }

  @Test
  public void testCounterMultisetSizeRemoveDuplicate() {
    Multiset<String> set = makeCounterMultiset();

    set.add("a");
    set.add("a");
    set.add("b");
    set.remove("a");
    assertEquals(set.getClass().getName(), 2, set.size());
    passCount++;
  }

  @Test
  public void testCounterMultisetSizeRemoveNonDuplicate() {
    Multiset<String> set = makeCounterMultiset();

    set.add("a");
    set.add("b");
    set.add("c");
    set.remove("a");
    assertEquals(set.getClass().getName(), 2, set.size());
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR MULTIPLE ADD
  // --------------------------------------------
  @Test
  public void testCounterMultisetAddZeroDoesntChangeSize() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a", 0);
    assertEquals(set.getClass().getName(), 1, set.size());
    passCount++;
  }

  @Test
  public void testCounterMultisetAddMultipleAddsCorrectNumber() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a", 4);
    set.add("b", 3);
    assertEquals(set.getClass().getName(), 4, set.getCount("a"));
    assertEquals(set.getClass().getName(), 3, set.getCount("b"));
    set.add("b", 10);
    assertEquals(set.getClass().getName(), 4, set.getCount("a"));
    assertEquals(set.getClass().getName(), 13, set.getCount("b"));
    assertEquals(set.getClass().getName(), 17, set.size());
    passCount++;
  }

  @Test
  public void testCounterMultisetAddMultipleCorrectReturnValue() {
    Multiset<String> set = makeCounterMultiset();
    assertEquals(set.getClass().getName(), 0, set.add("a", 4));
    set.add("a");
    assertEquals(set.getClass().getName(), 5, set.add("a", 3));
    assertEquals(set.getClass().getName(), 0, set.add("b", 10));
    assertEquals(set.getClass().getName(), 10, set.add("b", 1));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR CONTAINS
  // --------------------------------------------

  @Test
  public void testCounterMultisetContainsSetEmpty() {
    Multiset<String> set = makeCounterMultiset();

    assertFalse(set.getClass().getName(), set.contains("a"));
    passCount++;
  }

  @Test
  public void testCounterMultisetContainsTrueOneElement() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    assertTrue(set.getClass().getName(), set.contains("a"));
    passCount++;
  }

  @Test
  public void testCounterMultisetContainsFalseOneElement() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    assertFalse(set.getClass().getName(), set.contains("tree"));
    assertFalse(set.getClass().getName(), set.contains("house"));
    passCount++;
  }

  @Test
  public void testCounterMultisetContainsMultipleElementsNoDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");

    assertTrue(set.getClass().getName(), set.contains("a"));
    assertTrue(set.getClass().getName(), set.contains("b"));
    assertTrue(set.getClass().getName(), set.contains("c"));
    assertTrue(set.getClass().getName(), set.contains("d"));
    assertFalse(set.getClass().getName(), set.contains("q"));
    passCount++;
  }

  @Test
  public void testCounterMultisetContainsMultipleElementsWithDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    assertTrue(set.getClass().getName(), set.contains("a"));
    assertTrue(set.getClass().getName(), set.contains("b"));
    assertTrue(set.getClass().getName(), set.contains("c"));
    assertFalse(set.getClass().getName(), set.contains("q"));
    passCount++;
  }

  @Test
  public void testCounterMultisetContainsAfterRemovalNoDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");
    set.add("e");
    set.remove("a");
    set.remove("c");
    set.remove("e");

    assertFalse(set.getClass().getName(), set.contains("a"));
    assertFalse(set.getClass().getName(), set.contains("c"));
    assertFalse(set.getClass().getName(), set.contains("e"));
    assertTrue(set.getClass().getName(), set.contains("b"));
    assertTrue(set.getClass().getName(), set.contains("d"));
    passCount++;
  }

  @Test
  public void testCounterMultisetContainsAfterRemovalWithDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("c");
    set.add("c");
    set.add("e");
    set.add("e");

    set.remove("a");
    set.remove("c");
    set.remove("e");
    assertTrue(set.getClass().getName(), set.contains("a"));
    assertTrue(set.getClass().getName(), set.contains("c"));
    assertTrue(set.getClass().getName(), set.contains("e"));

    set.remove("a");
    set.remove("c");
    set.remove("e");
    assertFalse(set.getClass().getName(), set.contains("a"));
    assertFalse(set.getClass().getName(), set.contains("c"));
    assertFalse(set.getClass().getName(), set.contains("e"));

    passCount++;
  }

  @SuppressWarnings("unlikely-arg-type")
  @Test
  public void testCounterMultisetContainsObjectArgument() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    Integer integer = Integer.valueOf(3);
    assertFalse(set.getClass().getName(), set.contains(integer));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR COUNT
  // --------------------------------------------
  @Test
  public void testCounterMultisetCountSetEmpty() {
    Multiset<String> set = makeCounterMultiset();

    assertEquals(0, set.getCount("A"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountZeroNonEmpty() {
    Multiset<String> set = makeCounterMultiset();

    set.add("B");
    assertEquals(0, set.getCount("A"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountOneOneElement() {
    Multiset<String> set = makeCounterMultiset();

    set.add("C");
    assertEquals(1, set.getCount("C"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountMultipleElementsNoDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");

    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(1, set.getCount("c"));
    assertEquals(1, set.getCount("d"));
    assertEquals(0, set.getCount("q"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountMultipleElementsWithDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    assertEquals(2, set.getCount("a"));
    assertEquals(2, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(0, set.getCount("q"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountAfterRemovalNoDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    set.add("d");
    set.add("e");
    set.remove("a");
    set.remove("c");
    set.remove("e");

    assertEquals(0, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(0, set.getCount("c"));
    assertEquals(1, set.getCount("d"));
    assertEquals(0, set.getCount("e"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountAfterRemovalWithDuplicates() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("c");
    set.add("c");
    set.add("e");
    set.add("e");

    set.remove("a");
    set.remove("c");
    set.remove("e");

    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("c"));
    assertEquals(1, set.getCount("e"));
    passCount++;
  }

  @Test
  public void testCounterMultisetCountObjectArgument() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    Integer integer = Integer.valueOf(3);
    assertEquals(set.getClass().getName(), 0, set.getCount(integer));

    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR EQUALS
  // --------------------------------------------

  @Test
  public void testCounterMultisetEqualsNonMultiset() {
    Multiset<String> set = makeCounterMultiset();

    assertFalse(set.equals("HELLO"));
    passCount++;
  }

  @Test
  public void testCounterMultisetEqualsEmptyMultisetsAfterRemoval() {
    Multiset<String> set1 = makeCounterMultiset();
    Multiset<String> set2 = makeCounterMultiset();
    set1.add("a");
    set1.remove("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    passCount++;
  }

  @Test
  public void testCounterMultisetEqualsNoRepeats() {
    Multiset<String> set1 = makeCounterMultiset();
    Multiset<String> set2 = makeCounterMultiset();
    Multiset<String> set3 = makeCounterMultiset();

    set1.add("a");
    set1.add("b");
    set1.add("c");
    set1.add("d");

    set2.add("d");
    set2.add("b");
    set2.add("c");
    set2.add("a");

    set3.add("b");
    set3.add("c");
    set3.add("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    assertFalse(set3.equals(set1));
    passCount++;
  }

  @Test
  public void testCounterMultisetEqualsWithRepeats() {
    Multiset<String> set1 = makeCounterMultiset();
    Multiset<String> set2 = makeCounterMultiset();
    Multiset<String> set3 = makeCounterMultiset();
    set1.add("a");
    set1.add("b");
    set1.add("a");
    set1.add("b");
    set1.add("c");
    set1.add("d");

    set2.add("d");
    set2.add("b");
    set2.add("b");
    set2.add("c");
    set2.add("a");
    set2.add("a");

    set3.add("d");
    set3.add("b");
    set3.add("d");
    set3.add("c");
    set3.add("a");
    set3.add("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    assertFalse(set3.equals(set1));
    assertFalse(set1.equals(set3));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR ITERATOR
  // --------------------------------------------

  @Test
  @Grading(points = "1%")
  public void testCounterMultisetIteratorEmptyHasNext() {
    Multiset<String> set1 = makeCounterMultiset();
    Iterator<String> it = set1.iterator();

    assertFalse(it.hasNext());
    passCount++;
  }

  @Test
  @Grading(points = "1%")
  public void testCounterMultisetIteratorEmptyNextException() {
    Multiset<String> set1 = makeCounterMultiset();
    Iterator<String> it = set1.iterator();
    assertThrows(NoSuchElementException.class, () -> it.next());
    passCount++;
  }

  @Test
  @Grading(points = "1%")
  public void testCounterMultisetIteratorNonEmptyNextException() {
    Multiset<String> set1 = makeCounterMultiset();
    set1.add("a");
    Iterator<String> it = set1.iterator();
    it.next();
    assertThrows(NoSuchElementException.class, () -> it.next());
    passCount++;
  }

  private void testCounterMultisetIteration(ArrayList<String> items) {

    // Create a hashmap with item counts
    HashMap<String, Integer> map = new HashMap<>();
    for (String item : items) {
      if (map.containsKey(item)) {
        map.put(item, map.get(item) + 1);
      } else {
        map.put(item, 1);
      }
    }

    // Add all of the items to the multiset
    Multiset<String> set = makeCounterMultiset();
    for (String item : items) {
      set.add(item);
    }

    // Iterate through the multiset, decrementing counts
    for (String item : set) {
      if (map.containsKey(item)) {
        map.put(item, map.get(item) - 1);
      } else {
        fail();
      }
    }

    // all counts should be 0.
    for (String key : map.keySet()) {
      assertEquals(0, (int) map.get(key));
    }

  }

  @Test
  @Grading(points = "2%")
  public void testCounterMultisetIteratorNoRepeats() {
    ArrayList<String> items = new ArrayList<>();
    items.add("a");
    items.add("b");
    items.add("c");
    items.add("d");
    items.add("e");
    items.add("f");
    testCounterMultisetIteration(items);
    passCount++;
  }

  @Test
  @Grading(points = "2%")
  public void testCounterMultisetIteratorWithRepeatsAndRemovals() {
    ArrayList<String> items = new ArrayList<>();
    items.add("a");
    items.add("b");
    items.add("c");
    items.add("d");
    items.add("e");
    items.add("f");

    items.add("a");
    items.add("b");
    items.add("c");
    items.add("d");
    items.add("e");

    items.add("a");
    items.add("b");

    items.remove("a");

    testCounterMultisetIteration(items);
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR ITERATOR REMOVE
  // --------------------------------------------
  @Test
  @Grading(points = "3%")
  public void testCounterMultisetIteratorRemoveToCount1() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    Iterator<String> it = set.iterator();

    while (it.hasNext()) { // remove one "b"
      if (it.next().equals("b")) {
        it.remove();
        break;
      }
    }
    assertEquals(2, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(5, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "a"
      if (it.next().equals("a")) {
        it.remove();
        break;
      }
    }
    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(4, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "c"
      if (it.next().equals("c")) {
        it.remove();
        break;
      }
    }
    assertEquals(1, set.getCount("a"));
    assertEquals(1, set.getCount("b"));
    assertEquals(1, set.getCount("c"));
    assertEquals(3, set.size());
    passCount++;
  }

  @Test
  @Grading(points = "3%")
  public void testCounterMultisetIteratorRemoveToCount0() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    set.add("b");
    set.add("c");
    set.add("c");

    Iterator<String> it = set.iterator();

    while (it.hasNext()) { // remove one "b"
      if (it.next().equals("b")) {
        it.remove();
      }
    }
    assertEquals(2, set.getCount("a"));
    assertEquals(0, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(4, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "a"
      if (it.next().equals("a")) {
        it.remove();
      }
    }
    assertEquals(0, set.getCount("a"));
    assertEquals(0, set.getCount("b"));
    assertEquals(2, set.getCount("c"));
    assertEquals(2, set.size());

    it = set.iterator();
    while (it.hasNext()) { // remove one "c"
      if (it.next().equals("c")) {
        it.remove();
      }
    }
    assertEquals(0, set.getCount("a"));
    assertEquals(0, set.getCount("b"));
    assertEquals(0, set.getCount("c"));
    assertEquals(0, set.size());
    passCount++;
  }

  @Test
  @Grading(points = "1%")
  public void testCounterMultisetIteratorDoubleRemoveThrowsIllegalStateException() {

    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    Iterator<String> it = set.iterator();
    it.next();
    it.remove();
    try {
      it.remove();
    } catch (IllegalStateException e) {
      // Good!
      passCount++;
      return;
    }
    fail(); // Shouldn't make it here.
  }

  @Test
  @Grading(points = "1%")
  public void testCounterMultisetIteratorRemoveBeforeNextThrowsIllegalStateException() {

    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.add("a");
    Iterator<String> it = set.iterator();
    assertThrows(IllegalStateException.class, () -> it.remove());
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR REMOVEALL and RETAINALL
  // --------------------------------------------

  @Test
  public void testCounterMultisetRemoveAllUnsupported() {
    Multiset<String> set1 = makeCounterMultiset();
    assertThrows(UnsupportedOperationException.class, () -> set1.removeAll(set1));
    passCount++;
  }

  @Test
  public void testCounterMultisetReteainAllUnsupported() {
    Multiset<String> set1 = makeCounterMultiset();
    assertThrows(UnsupportedOperationException.class, () -> set1.retainAll(set1));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR ADDALL
  // --------------------------------------------
  @Test
  public void testCounterMultisetAddAll() {
    Multiset<String> set = makeCounterMultiset();
    ArrayList<String> list = new ArrayList<>();
    list.add("a");
    list.add("a");
    list.add("c");
    list.add("e");
    list.add("e");

    set.addAll(list);

    assertEquals(5, set.size());
    assertEquals(2, set.getCount("a"));
    assertEquals(1, set.getCount("c"));
    assertEquals(2, set.getCount("e"));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR CLEAR
  // --------------------------------------------

  @Test
  public void testCounterMultisetClear() {
    Multiset<String> set = makeCounterMultiset();

    set.add("a");
    set.add("a");
    set.add("c");

    set.clear();

    assertEquals(0, set.size());
    assertEquals(0, set.getCount("a"));
    assertEquals(0, set.getCount("c"));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR HASH CODE
  // --------------------------------------------

  // @Test
  // public void testCounterMultisetHashCodeEmptySets() {
  //   Multiset<String> set1 = makeCounterMultiset();
  //   Multiset<String> set2 = makeCounterMultiset();

  //   assertTrue(set1.hashCode() == set2.hashCode());
  //   passCount++;
  // }

  // @Test
  // public void testCounterMultisetHashCodeEqualNonEmptySets() {
  //   Multiset<String> set1 = makeCounterMultiset();
  //   Multiset<String> set2 = makeCounterMultiset();

  //   set1.add("a");
  //   set1.add("b");

  //   set2.add("b");
  //   set2.add("a");

  //   assertTrue(set1.hashCode() == set2.hashCode());
  //   passCount++;
  // }

  // --------------------------------------------
  // TESTS FOR ISEMPTY
  // --------------------------------------------

  @Test
  public void testCounterMultisetIsEmptyEmpty() {
    Multiset<String> set = makeCounterMultiset();

    assertTrue(set.isEmpty());
    passCount++;
  }

  @Test
  public void testCounterMultisetIsEmptyNotEmpty() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    assertFalse(set.isEmpty());
    passCount++;
  }

  @Test
  public void testCounterMultisetIsEmptyEmptyAfterRemoval() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    set.remove("a");
    assertTrue(set.isEmpty());
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR REMOVE
  // (Note that remove is implicitly covered by lots of other tests. These
  // are mostly intended to test the return value.)
  // --------------------------------------------

  @Test
  public void testCounterMultisetRemoveFromEmptyReturnsFalse() {
    Multiset<String> set = makeCounterMultiset();
    assertFalse(set.remove("A"));
    passCount++;
  }

  @Test
  public void testCounterMultisetRemoveSingletonReturnsTrue() {
    Multiset<String> set = makeCounterMultiset();
    set.add("A");
    assertTrue(set.remove("A"));
    passCount++;
  }

  @Test
  public void testCounterMultisetRemoveDuplicateReturnsTrue() {
    Multiset<String> set = makeCounterMultiset();
    set.add("A");
    set.add("A");
    set.remove("A");
    assertTrue(set.remove("A"));
    passCount++;
  }

  @SuppressWarnings("unlikely-arg-type")
  @Test
  public void testCounterMultisetRemoveObjectArgument() {
    Multiset<String> set = makeCounterMultiset();
    set.add("a");
    Integer integer = Integer.valueOf(3);
    assertFalse(set.getClass().getName(), set.remove(integer));
    passCount++;
  }

  // --------------------------------------------
  // TESTS FOR toArray()
  // --------------------------------------------

  // @Test
  // public void testCounterMultisetToObjectArrayEmptySet() {
  //   Multiset<String> set = makeCounterMultiset();
  //   Object[] array = set.toArray();
  //   assertEquals(0, array.length);
  //   passCount++;
  // }

  // @Test
  // public void testCounterMultisetToObjectArrayOneElement() {
  //   Multiset<String> set = makeCounterMultiset();
  //   set.add("A");
  //   Object[] array = set.toArray();
  //   assertEquals(1, array.length);
  //   assertEquals("A", (String) array[0]);
  //   passCount++;
  // }

  // @Test
  // public void testCounterMultisetToObjectArrayRepeatedElements() {
  //   Multiset<String> set = makeCounterMultiset();
  //   set.add("A");
  //   set.add("A");
  //   Object[] array = set.toArray();
  //   assertEquals(2, array.length);
  //   assertEquals("A", (String) array[0]);
  //   assertEquals("A", (String) array[1]);
  //   passCount++;
  // }

  // --------------------------------------------
  // TESTS FOR toArray() (generic)
  // --------------------------------------------

  // @Test
  // public void testCounterMultisetToGenericArrayEmptySet() {
  //   Multiset<String> set = makeCounterMultiset();
  //   String[] array = set.toArray(new String[0]);
  //   assertEquals(0, array.length);
  //   passCount++;
  // }

  // @Test
  // public void testCounterMultisetToGenericArrayOneElement() {
  //   Multiset<String> set = makeCounterMultiset();
  //   set.add("A");
  //   String[] array = set.toArray(new String[0]);
  //   assertEquals(1, array.length);
  //   assertEquals("A", array[0]);
  //   passCount++;
  // }

  // @Test
  // public void testCounterMultisetToGenericArrayRepeatedElements() {
  //   Multiset<String> set = makeCounterMultiset();
  //   set.add("A");
  //   set.add("A");
  //   String[] array = set.toArray(new String[0]);
  //   assertEquals(2, array.length);
  //   assertEquals("A", array[0]);
  //   assertEquals("A", array[1]);
  //   passCount++;
  // }

  // --------------------------------------------
  // TESTS FOR toString()
  // --------------------------------------------

  @Test
  public void testCounterMultisetToStringEmpty() {
    Multiset<String> set = makeCounterMultiset();

    assertEquals("[]", set.toString());
    passCount++;
  }

  @Test
  public void testCounterMultisetToStringSingleElement() {
    Multiset<String> set = makeCounterMultiset();
    set.add("C");
    set.add("C");

    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testCounterMultisetToStringDuplicateElement() {
    Multiset<String> set = makeCounterMultiset();
    set.add("C");
    set.add("C");

    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testCounterMultisetToStringMultipleElements() {
    Multiset<String> set = makeCounterMultiset();
    set.add("B");
    set.add("C");
    set.add("C");

    boolean ok = "[C x 2, B x 1]".equals(set.toString()) || "[B x 1, C x 2]".equals(set.toString());
    assertTrue(ok);
    passCount++;
  }

  @Test
  public void testCounterMultisetToStringAfterRemoval() {
    Multiset<String> set = makeCounterMultiset();
    set.add("B");
    set.add("C");
    set.add("C");
    set.remove("B");
    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testCounterMultisetToStringEfficiency() {
    Multiset<Integer> set = makeCounterMultiset();
    assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
    for (int i = 0; i < 10; i++) {
      for (int j = 0; j < 1000000; j++) {
        set.add(i);
      }
     set.toString();
    }
    }, "It looks like your toString implementation should be more efficient.");
  }

  // --------------------------------------------
  // TESTS FOR proper use of generics
  // --------------------------------------------
  @Test
  public void testCounterMultisetMethodsWorkWithIntegerElements() {
    Multiset<Integer> set = makeCounterMultiset();
    set.add(1);
    set.add(2);
    set.add(5);
    set.add(5);

    assertEquals(4, set.size());
    assertEquals(1, set.getCount(1));
    assertEquals(1, set.getCount(2));
    assertEquals(2, set.getCount(5));

    set.clear();

    set.add(1);
    assertEquals("[1 x 1]", set.toString());

    ArrayList<Integer> list = new ArrayList<Integer>();
    list.add(2);
    set.addAll(list);
    set.contains(4);
    assertFalse(set.equals(list));
    assertFalse(set.isEmpty());

    passCount++;
  }
}
