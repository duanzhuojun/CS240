import static org.junit.Assert.assertEquals;

import static org.junit.jupiter.api.Assertions.*;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;

/**
 * Tests for a simple HashTable class.
 * 
 * @author Nathan Sprague
 *
 */
class GradescopeHashTableTest {


  // TESTS FOR PUT AND GET WITH NO REHASHING OR REMOVAL

  @Test
  @Grading(points = "4")
  public void testPutGetNoRehashing() {

    // Single item
    HashTable<String, String> sTable = new HashTable<>();
    sTable.put("A", "B");
    assertEquals(1, sTable.size());
    assertEquals("B", sTable.get("A"));

    // Single item replaced
    sTable = new HashTable<>();
    sTable.put("A", "B");
    assertEquals(1, sTable.size());
    assertEquals("B", sTable.get("A"));
    sTable.put("A", "C");
    assertEquals(1, sTable.size());
    assertEquals("C", sTable.get("A"));

    // Null returned for non-added keys
    HashTable<Integer, Integer> table = new HashTable<>();
    for (int i = 0; i < HashTable.INITIAL_CAPACITY / 2; i++) {
      table.put(i, i + 100);
      assertEquals(i + 1, table.size());
    }

    for (int i = HashTable.INITIAL_CAPACITY / 2; i < 1000; i++) {
      assertEquals(null, table.get(i));
    }

    // Stress test with many different small datasets
    HashTable<String, Integer> siTable;
    for (int j = 1; j < 100; j++) {

      siTable = new HashTable<>();
      for (int i = 0; i < HashTable.INITIAL_CAPACITY / 2; i++) {
        siTable.put(new String("The  string: " + i * j), i + 1700);
        assertEquals(i + 1, siTable.size());
      }

      // Overwrite all of those values.
      for (int i = 0; i < HashTable.INITIAL_CAPACITY / 2; i++) {
        siTable.put(new String("The  string: " + i * j), i + 100);
        assertEquals(HashTable.INITIAL_CAPACITY / 2, siTable.size());
      }

      for (int i = 0; i < HashTable.INITIAL_CAPACITY / 2; i++) {
        assertEquals(Integer.valueOf(i + 100), siTable.get(new String("The  string: " + i * j)));
      }
    }
  }



  // REHASHING TESTS...

  @Test
  @Grading(points = "1")
  public void testPutGetWithRehashing() {
    HashTable<Integer, Integer> table = new HashTable<>();


    // Test that resize happens at the correct point
    assertEquals(HashTable.INITIAL_CAPACITY, table.table.length);
    for (int i = 0; i < HashTable.INITIAL_CAPACITY / 2; i++) {
      table.put(i, i + 100);
      assertEquals("It looks like the table is being resized too early.",
          HashTable.INITIAL_CAPACITY, table.table.length);
    }
    table.put(11, 50);
    assertEquals("It looks like resizing is not happening at the correct load factor.",
        HashTable.INITIAL_CAPACITY * 2, table.table.length);


    // Test that get still works after multiple resizes
    table = new HashTable<>();
    for (int i = 0; i < HashTable.INITIAL_CAPACITY * 10; i++) {
      table.put(i, i + 100);
      assertEquals(i + 1, table.size());
    }
    for (int i = 0; i < HashTable.INITIAL_CAPACITY * 10; i++) {
      assertEquals(Integer.valueOf(i + 100), table.get(i));
    }

  }



  // REMOVAL TESTS...
  public void testPutGetAndRemoveWithNoRehashing(HashTable<Integer, Integer> table) {

    for (int i = 0; i < HashTable.INITIAL_CAPACITY / 2; i++) {
      table.put(i, i + 100);
      assertEquals(i + 1, table.size());
    }

    int correctSize = table.size();


    // remove first half
    for (int i = 0; i < HashTable.INITIAL_CAPACITY / 4; i++) {
      assertEquals(Integer.valueOf(i + 100), table.remove(i));
      correctSize--;
      assertEquals(null, table.get(i));
      assertEquals(correctSize, table.size());
    }

    // remove first half AGAIN
    for (int i = 0; i < HashTable.INITIAL_CAPACITY / 4; i++) {
      assertEquals(null, table.remove(i));
      assertEquals(correctSize, table.size());
    }


    // make sure the rest remain
    for (int i = HashTable.INITIAL_CAPACITY / 4; i < HashTable.INITIAL_CAPACITY / 2; i++) {
      assertEquals(Integer.valueOf(i + 100), table.get(i));
    }

    // remove the rest
    for (int i = HashTable.INITIAL_CAPACITY / 4; i < HashTable.INITIAL_CAPACITY / 2; i++) {
      table.remove(i);
      correctSize--;
      assertEquals(null, table.get(i));
      assertEquals(correctSize, table.size());
    }

  }

  @Test
  @Grading(points = "2")
  public void testPutAndRemoveWithNoRehashingMultiplePasses() {
    HashTable<Integer, Integer> table = new HashTable<>();
    testPutGetAndRemoveWithNoRehashing(table);
    testPutGetAndRemoveWithNoRehashing(table);
    testPutGetAndRemoveWithNoRehashing(table);
  }

  @Test
  @Grading(points = "1")
  public void testPutAfterRemoveHandlesTombstonesCorrectly() {
    HashTable<String, Integer> table = new HashTable<>();
    table.put("Aa", 1);
    table.put("BB", 2);
    table.put("C#", 3);
    table.remove("BB");
    table.put("C#", 10);
    table.remove("C#");
    assertEquals(
        "Be careful! You can't always replace a tombstone in put.  If the provided key is already in the table (possibly after the tombstone) you need to replace the existing value.",
        null, table.get("C#"));
  }

  @Test
  @Grading(points = "2")
  public void testPutGetAndRemoveForEfficiency() {

    assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {

      HashTable<String, Integer> table = new HashTable<>();

      int num = 50000;

      for (int i = 0; i < num; i++) {
        table.put("" + i, i);
      }

      for (int i = 0; i < num; i++) {
        assertEquals(Integer.valueOf(i), table.get("" + i));
      }

      for (int i = 0; i < num / 2; i++) {
        assertEquals(Integer.valueOf(i), table.remove("" + i));
      }

      for (int i = 0; i < num / 2; i++) {
        assertEquals(null, table.get("" + i));
      }

      for (int i = num / 2; i < num; i++) {
        assertEquals(Integer.valueOf(i), table.get("" + i));
      }
    });

  }


}
