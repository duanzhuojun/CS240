import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

@TestMethodOrder(OrderAnnotation.class)
class PartAGradescopeTests {

  private static int passCount = 0;

  public static <T> Multiset<T> makeMultiset() {
    return new Multiset<T>();
  }

  private String normalizeString(String s) {
    s = s.replace("\r\n", "\n"); // Convert windows line endings to unix line endings
    s = s.trim(); // Remove leading and trailing whitespace
    s = s.toLowerCase(); // Convert to lowercase
    return s;
  }

  // --------------------------------------------
  // TESTS FOR SIZE
  // --------------------------------------------
  @Test
  public void testEmptySizeZero() {
    Multiset<String> set = makeMultiset();
    assertEquals(0, set.size());
    passCount++;
  }

  @Test
  public void testSizeDuplicates() {
    Multiset<String> set = makeMultiset();
    set.add("a");
    set.add("a");
    set.add("b");
    assertEquals(3, set.size());
    passCount++;
  }

  @Test
  public void testSizeNoDuplicates() {
    Multiset<String> set = makeMultiset();
    set.add("a");
    set.add("b");
    set.add("c");
    assertEquals(3, set.size());
    passCount++;
  }

  @Test
  public void testSizeRemoveDuplicate() {
    Multiset<String> set = makeMultiset();

    set.add("a");
    set.add("a");
    set.add("b");
    set.remove("a");
    assertEquals(2, set.size());
    passCount++;
  }

  @Test
  public void testSizeRemoveNonDuplicate() {
    Multiset<String> set = makeMultiset();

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
  public void testAddZeroDoesntChangeSize() {
    Multiset<String> set = makeMultiset();
    set.add("a");
    set.add("a", 0);
    assertEquals(1, set.size());
    passCount++;
  }

  @Test
  public void testAddMultipleAddsCorrectNumber() {
    Multiset<String> set = makeMultiset();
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
  public void testAddMultipleCorrectReturnValue() {
    Multiset<String> set = makeMultiset();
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
  public void testContainsSetEmpty() {
    Multiset<String> set = makeMultiset();

    assertFalse(set.contains("a"));
    passCount++;
  }

  @Test
  public void testContainsTrueOneElement() {
    Multiset<String> set = makeMultiset();
    set.add("a");
    assertTrue(set.contains("a"));
    passCount++;
  }

  @Test
  public void testContainsFalseOneElement() {
    Multiset<String> set = makeMultiset();
    set.add("a");
    assertFalse(set.contains("tree"));
    assertFalse(set.contains("house"));
    passCount++;
  }

  @Test
  public void testContainsMultipleElementsNoDuplicates() {
    Multiset<String> set = makeMultiset();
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
  public void testContainsMultipleElementsWithDuplicates() {
    Multiset<String> set = makeMultiset();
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
  public void testContainsAfterRemovalNoDuplicates() {
    Multiset<String> set = makeMultiset();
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
  public void testContainsAfterRemovalWithDuplicates() {
    Multiset<String> set = makeMultiset();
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


  // --------------------------------------------
  // TESTS FOR COUNT
  // --------------------------------------------
  @Test
  public void testCountSetEmpty() {
    Multiset<String> set = makeMultiset();

    assertEquals(0, set.getCount("A"));
    passCount++;
  }

  @Test
  public void testCountZeroNonEmpty() {
    Multiset<String> set = makeMultiset();

    set.add("B");
    assertEquals(0, set.getCount("A"));
    passCount++;
  }

  @Test
  public void testCountOneOneElement() {
    Multiset<String> set = makeMultiset();

    set.add("C");
    assertEquals(1, set.getCount("C"));
    passCount++;
  }

  @Test
  public void testCountMultipleElementsNoDuplicates() {
    Multiset<String> set = makeMultiset();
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
  public void testCountMultipleElementsWithDuplicates() {
    Multiset<String> set = makeMultiset();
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
  public void testCountAfterRemovalNoDuplicates() {
    Multiset<String> set = makeMultiset();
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
  public void testCountAfterRemovalWithDuplicates() {
    Multiset<String> set = makeMultiset();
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


  // --------------------------------------------
  // TESTS FOR EQUALS
  // --------------------------------------------

  @Test
  public void testEqualsNonMultiset() {
    Multiset<String> set = makeMultiset();

    assertFalse(set.equals("HELLO"));
    passCount++;
  }

  @Test
  public void testEqualsEmptyMultisetsAfterRemoval() {
    Multiset<String> set1 = makeMultiset();
    Multiset<String> set2 = makeMultiset();
    set1.add("a");
    set1.remove("a");

    assertTrue(set1.equals(set2));
    assertTrue(set2.equals(set1));
    passCount++;
  }

  @Test
  public void testEqualsNoRepeats() {
    Multiset<String> set1 = makeMultiset();
    Multiset<String> set2 = makeMultiset();
    Multiset<String> set3 = makeMultiset();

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
  public void testEqualsWithRepeats() {
    Multiset<String> set1 = makeMultiset();
    Multiset<String> set2 = makeMultiset();
    Multiset<String> set3 = makeMultiset();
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
  public void testIteratorEmptyHasNext() {
    Multiset<String> set1 = makeMultiset();
    Iterator<String> it = set1.iterator();

    assertFalse(it.hasNext());
    passCount++;
  }

  @Test
  public void testIteratorEmptyNextException() {
    Multiset<String> set1 = makeMultiset();
    Iterator<String> it = set1.iterator();
    assertThrows(NoSuchElementException.class, () -> it.next());
    passCount++;
  }

  @Test
  public void testIteratorNonEmptyNextException() {
    Multiset<String> set1 = makeMultiset();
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
    Multiset<String> set = makeMultiset();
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

    passCount++;
  }

  @Test
  public void testIteratorNoRepeats() {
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
  public void testIteratorWithRepeatsAndRemovals() {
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
  public void testIteratorRemoveToCount1() {
    Multiset<String> set = makeMultiset();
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
  public void testIteratorRemoveToCount0() {
    Multiset<String> set = makeMultiset();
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
  public void testIteratorDoubleRemoveThrowsIllegalStateException() {

    Multiset<String> set = makeMultiset();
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
  public void testIteratorRemoveBeforeNextThrowsIllegalStateException() {

    Multiset<String> set = makeMultiset();
    set.add("a");
    set.add("a");
    Iterator<String> it = set.iterator();
    assertThrows(IllegalStateException.class, () -> it.remove());
    passCount++;
  }



  // --------------------------------------------
  // TESTS FOR CLEAR
  // --------------------------------------------

  @Test
  public void testClear() {
    Multiset<String> set = makeMultiset();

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
  // TESTS FOR REMOVE
  // (Note that remove is implicitly covered by lots of other tests. These
  // are mostly intended to test the return value.)
  // --------------------------------------------

  @Test
  public void testRemoveFromEmptyReturnsFalse() {
    Multiset<String> set = makeMultiset();
    assertFalse(set.remove("A"));
    passCount++;
  }

  @Test
  public void testRemoveSingletonReturnsTrue() {
    Multiset<String> set = makeMultiset();
    set.add("A");
    assertTrue(set.remove("A"));
    passCount++;
  }

  @Test
  public void testRemoveDuplicateReturnsTrue() {
    Multiset<String> set = makeMultiset();
    set.add("A");
    set.add("A");
    set.remove("A");
    assertTrue(set.remove("A"));
    passCount++;
  }


  // --------------------------------------------
  // TESTS FOR toString()
  // --------------------------------------------

  @Test
  public void testToStringEmpty() {
    Multiset<String> set = makeMultiset();

    assertEquals("[]", set.toString());
    passCount++;
  }

  @Test
  public void testToStringSingleElement() {
    Multiset<String> set = makeMultiset();
    set.add("C");
    set.add("C");

    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testToStringDuplicateElement() {
    Multiset<String> set = makeMultiset();
    set.add("C");
    set.add("C");

    assertEquals("[C x 2]", set.toString());
    passCount++;
  }

  @Test
  public void testToStringMultipleElements() {
    Multiset<String> set = makeMultiset();
    set.add("B");
    set.add("C");
    set.add("C");

    boolean ok = "[C x 2, B x 1]".equals(set.toString()) || "[B x 1, C x 2]".equals(set.toString());
    assertTrue(ok);
    passCount++;
  }

  @Test
  public void testToStringAfterRemoval() {
    Multiset<String> set = makeMultiset();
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
  public void testMethodsWorkWithIntegerElements() {
    Multiset<Integer> set = makeMultiset();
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


    passCount++;
  }

  private Roller roller;

  @BeforeEach
  public void setUp() throws Exception {
    roller = new Roller(20);
  }


  @Test
  void testRoll() {
    assertEquals(15, roller.roll(3, 6), "The seed is 20. Your first 3d6 roll should be 15.");
    assertEquals(108, roller.roll(30, 6));
    assertEquals(14, roller.roll(3, 8));
    assertEquals(49, roller.roll(5, 20));
    assertEquals(10, roller.roll(1, 17));
    Roller roller1 = new Roller(22);
    assertEquals(11, roller1.roll(3, 6), "The seed is 22. Your first 3d6 roll should be 11.");
    passCount += 10;
  }

  @Test
  void testMultiRoll() {
    Multiset<Integer> set = roller.multiRoll(1000, 2, 4);
    int[] results = {58, 116, 199, 274, 169, 127, 57};
    assertEquals(58, set.getCount(2),
        "The seed is 20, roller.multiRoll(100, 2, 4) should result in 58 2's");
    for (int i = 2; i <= 2 * 4; i++) {
      assertEquals(results[i - 2], set.getCount(i));
    }

    int count = 0;
    for (int num : set) {
      count++;
    }
    assertEquals(1000, count, "It looks like you have an incorrect number of trials.");

    set = roller.multiRoll(2325, 10, 23);

    assertEquals(31, set.getCount(100), "Incorrect count for multiRoll(2325, 10, 23)");

    count = 0;
    for (int num : set) {
      count++;
    }
    assertEquals(2325, count, "It looks like you have an incorrect number of trials.");

    passCount += 10;
  }

  @Test
  void testPlotRolls() {
    ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    PrintStream originalOut;
    originalOut = System.out;
    System.setOut(new PrintStream(outContent));

    roller.plotRolls(1000, 3, 6, 10);
    String resultOut = outContent.toString();
    String expected = """
        Rolling 3d6 1000 times
        3  :
        4  :#
        5  :##
        6  :####
        7  :########
        8  :########
        9  :###########
        10 :##############
        11 :###########
        12 :############
        13 :#######
        14 :#######
        15 :#####
        16 :##
        17 :#
        18 :
        """;

    assertEquals(normalizeString(expected), normalizeString(resultOut), "plotRolls(1000, 3, 6, 10), seed was 20");

    roller = new Roller(20);
    outContent.reset();
    roller.plotRolls(10000, 2, 4, 100);
    resultOut = outContent.toString();
    expected = """
        Rolling 2d4 10000 times
        2  :######
        3  :###########
        4  :##################
        5  :#########################
        6  :##################
        7  :############
        8  :######
        """;

    assertEquals(normalizeString(expected), normalizeString(resultOut), "plotRolls(10000, 2, 4, 100), seed was 20");

    System.setOut(originalOut);
    passCount += 10;
  }

  @Test
  void testRollerExceptions() {
    assertThrows(IllegalArgumentException.class, () -> roller.roll(0, 2));
    assertThrows(IllegalArgumentException.class, () -> roller.roll(-1, 2));
    assertThrows(IllegalArgumentException.class, () -> roller.roll(2, 0));
    assertThrows(IllegalArgumentException.class, () -> roller.roll(2, -1));
    assertThrows(IllegalArgumentException.class, () -> roller.roll(0, 2));

    assertThrows(IllegalArgumentException.class, () -> roller.multiRoll(0, 1, 2));
    assertThrows(IllegalArgumentException.class, () -> roller.multiRoll(-1, 1, 2));
    assertThrows(IllegalArgumentException.class, () -> roller.multiRoll(10, 0, 2));
    assertThrows(IllegalArgumentException.class, () -> roller.multiRoll(10, -1, 2));
    assertThrows(IllegalArgumentException.class, () -> roller.multiRoll(10, 1, 0));
    assertThrows(IllegalArgumentException.class, () -> roller.multiRoll(10, 1, -1));

    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(0, 1, 2, 0));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(-1, 1, 2, -1));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(0, 1, 2, 10));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(-1, 1, 2, 10));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(10, 0, 2, 10));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(10, -1, 2, 10));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(10, 1, 0, 10));
    assertThrows(IllegalArgumentException.class, () -> roller.plotRolls(10, 1, -1, 10));

    passCount += 10;
  }
}
