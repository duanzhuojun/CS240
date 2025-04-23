import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PrintWriter;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(OrderAnnotation.class)
class MadZipTest {

  // Keep a list of all the files that are created so that they can be deleted.
  private String[] createdFiles = {"empty.dat", "empty.mz", "one_byte.dat", "one_byte.mz",
      "mary.txt", "mary.mz", "fibonacci.dat", "fibonacci.mz", "bytes.dat", "bytes.mz",
      "bytes_restored.dat", "flubber.mz"};

  @BeforeEach
  void setUp() throws Exception {

    // Create an empty file.
    PrintWriter pw = new PrintWriter(new File("empty.dat"));
    pw.close();

    // Create a file containing a single byte.
    FileOutputStream fo = new FileOutputStream(new File("one_byte.dat"));
    fo.write(42);
    fo.close();

    // Create a short text file.
    pw = new PrintWriter(new File("mary.txt"));
    pw.print("Mary had a little lamb.  Its fleece was white as snow.\n");
    pw.close();

    // Create a short binary file containing truncated elements from the
    // Fibonacci sequence.
    fo = new FileOutputStream(new File("fibonacci.dat"));

    int prev1 = 1;
    int prev2 = 1;
    for (int i = 0; i < 1000; i++) {
      int next = prev1 + prev2;
      fo.write(next);
      prev1 = prev2;
      prev2 = next;
    }
    fo.close();

    // Create a file containing known counts of every byte.
    fo = new FileOutputStream(new File("bytes.dat"));

    for (int i = 0; i < 256; i++) { // Write the bytes 0-255
      for (int j = 0; j < i + 10; j++) { // Write each byte b+10 times.
        fo.write(i);
      }
    }
    fo.close();
  }


  /**
   * Delete all files that were created in setUp.
   */
  @AfterEach
  public void tearDown() {

    for (String fileName : createdFiles) {
      File file = new File(fileName);
      file.delete();
    }
  }

  // -----------------------------------------------
  // TESTS FOR FILE CREATION by JMZip
  // -----------------------------------------------

  @Test
  @Order(1)
  public void testMadZipCreatesFile() throws IOException {

    MadZip.zip(new File("mary.txt"), new File("flubber.mz"));

    File file = new File("flubber.mz");
    assertTrue(file.exists());
  }

  // -----------------------------------------------
  // TESTS FOR CORRECT FREQUENCIES in files created by JMZip
  // -----------------------------------------------

  private HuffmanSave loadSaved(String name) throws IOException, ClassNotFoundException {
    FileInputStream fileIn = new FileInputStream(new File(name));
    ObjectInputStream in;
    in = new ObjectInputStream(fileIn);
    HuffmanSave result = (HuffmanSave) in.readObject();
    in.close();
    fileIn.close();
    return result;
  }

  @Test
  @Order(2)
  public void testOneByteFileCorrectFrequencies() throws ClassNotFoundException, IOException {
    MadZip.zip(new File("one_byte.dat"), new File("one_byte.mz"));

    HuffmanSave result = loadSaved("one_byte.mz");
    assertEquals(1, result.getFrequencies().size());
    assertEquals(1, result.getFrequencies().get((byte) 42));
  }

  @Test
  @Order(3)
  public void testMultiByteFileCorrectFrequencies() throws ClassNotFoundException, IOException {

    MadZip.zip(new File("bytes.dat"), new File("bytes.mz"));

    HuffmanSave result = loadSaved("bytes.mz");
    assertEquals(256, result.getFrequencies().size());
    for (int i = 0; i < 256; i++) {
      assertEquals((i + 10), result.getFrequencies().get((byte) i));
    }
  }

  // -----------------------------------------------
  // TESTS FOR CORRECT ENCODING LENGTH
  // -----------------------------------------------


  @Test
  @Order(6)
  public void testTextFileCorrectEncodingLength() throws ClassNotFoundException, IOException {
    MadZip.zip(new File("mary.txt"), new File("mary.mz"));

    HuffmanSave result = loadSaved("mary.mz");
    assertEquals(220, result.getEncoding().length());
  }

  @Test
  @Order(7)
  public void testFibonacciFileCorrectEncodingLength() throws ClassNotFoundException, IOException {
    MadZip.zip(new File("fibonacci.dat"), new File("fibonacci.mz"));

    HuffmanSave result = loadSaved("fibonacci.mz");
    assertEquals(7147, result.getEncoding().length());
  }

  @Test
  @Order(8)
  public void testByteFileCorrectEncodingLength() throws ClassNotFoundException, IOException {
    MadZip.zip(new File("bytes.dat"), new File("bytes.mz"));

    HuffmanSave result = loadSaved("bytes.mz");
    assertEquals(274440, result.getEncoding().length());
  }

  // -----------------------------------------------
  // TESTS FOR CORRECT RECONSTRUCTION
  // -----------------------------------------------

  private void checkReconstruction(String name) throws IOException, ClassNotFoundException {
    MadZip.zip(new File(name), new File("bytes.mz"));
    MadZip.unzip(new File("bytes.mz"), new File("bytes_restored.dat"));
    Path path1 = FileSystems.getDefault().getPath(name);
    Path path2 = FileSystems.getDefault().getPath("bytes_restored.dat");
    byte[] bytes1 = Files.readAllBytes(path1);
    byte[] bytes2 = Files.readAllBytes(path2);
    org.junit.Assert.assertArrayEquals(bytes1, bytes2);
  }

  @Test
  @Order(9)
  public void testEmptyFileCorrectlyRestored() throws IOException, ClassNotFoundException {
    checkReconstruction("empty.dat");
  }

  @Test
  @Order(10)
  public void testOneByteFileCorrectlyRestored() throws IOException, ClassNotFoundException {
    checkReconstruction("one_byte.dat");
  }

  @Test
  @Order(11)
  public void testTextFileCorrectlyRestored() throws IOException, ClassNotFoundException {
    checkReconstruction("mary.txt");
  }

  @Test
  @Order(12)
  public void testFibonacciFileCorrectlyRestored() throws IOException, ClassNotFoundException {
    checkReconstruction("fibonacci.dat");
  }

  @Test
  @Order(13)
  public void testByteFileCorrectlyRestored() throws IOException, ClassNotFoundException {
    checkReconstruction("bytes.dat");
  }



}
