import static org.junit.jupiter.api.Assertions.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Random;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;

import edu.jmu.cs.gradingtier.unittests.junit.Grading;

/**
 * Correctness and performance tests for NeighborCounter
 * 
 * @author Nathan Sprague
 *
 */
@TestMethodOrder(OrderAnnotation.class)
class NeighborCounterTest {
  
  private Random gen;
  
  private static boolean passedCorrectness = false;
  
  @BeforeEach
  void setUp() throws Exception {
    gen = new Random(100101);
  }
  
  @Test
  @Order(1)
  @Grading(points = "1")
  void testCorrectness() {
    
    NeighborCounter nc = new NeighborCounter();
    
    // Create a small grid of points
    for (double x = -.1; x < .11; x +=.1) {
      for (double y = -.1; y < .11; y +=.1) {
        nc.addPoint(x, y);
      }
    }
    
    assertEquals(0, nc.numNeighbors(5.0, 5.0, .1));
    
    assertEquals(1, nc.numNeighbors(0, 0, .09));
    assertEquals(9, nc.numNeighbors(0, 0, .15));
    assertEquals(5, nc.numNeighbors(0, 0, .14));
    
    assertEquals(1, nc.numNeighbors(.12, 0, .03));
    assertEquals(1, nc.numNeighbors(-.12, 0, .03));
    assertEquals(1, nc.numNeighbors(0, .12, .03));
    assertEquals(1, nc.numNeighbors(0, -.12, .03));
    
    assertEquals(4, nc.numNeighbors(.05, .05, .08));
    assertEquals(4, nc.numNeighbors(-.05, -.05, .08));
    
    assertEquals(0, nc.numNeighbors(.05, .05, .07));
    assertEquals(0, nc.numNeighbors(-.05, -.05, .07));
    
    nc.addPoint(.05, .05);
    assertEquals(1, nc.numNeighbors(.05, .05, .07));
    
    passedCorrectness = true;
  }
  
  /**
   * Generate random points.
   */
  public ArrayList<Point2D.Double> createPoints(int howMany) {
    
    ArrayList<Point2D.Double> result = new ArrayList<>();
    
    for (int i = 0; i < howMany; i++) {
      result.add(new Point2D.Double(gen.nextDouble(), gen.nextDouble()));
    }

    return result;
  }

  
  @Test
  @Order(2)
  @Grading(points = "1")
  void testPerformance() {
    
    if (!passedCorrectness) {
      fail("Cannot run performance tests unless correctness tests pass.");
    }
    
    int numPoints = 500000;
    int numQueries = 10000;
    long addTime = 0;
    long lookupTime = 0;
    
    ArrayList<Point2D.Double> points = createPoints(numPoints);
    ArrayList<Point2D.Double> queries = createPoints(numQueries);
    
    NeighborCounter nc = new NeighborCounter();
    
    System.out.println("TIMING ADDS...");

    long start = System.nanoTime();
    for (Point2D.Double point: points) {
      nc.addPoint(point.x, point.y);
    }
    addTime = System.nanoTime() - start;
    
    System.out.println("TIMING NEIGHBOR COUNTS...");
    
    // Warmup
    for (Point2D.Double point: queries) {
      nc.numNeighbors(point.x, point.y, .001);
    }
    
    start = System.nanoTime();
    for (Point2D.Double point: queries) {
      nc.numNeighbors(point.x, point.y, .001);
    }
    lookupTime = System.nanoTime() - start;
    
    
    System.out.printf("TOTAL TIME: %.2f seconds.\n", (addTime + lookupTime) / 1000000000.0);

    System.out.printf(
        "Add:        %8d operations performed in %4.2f seconds, %8.2f microseconds per call.\n",
        numPoints, addTime / 1000000000.0, addTime / 1000.0 / numPoints);

    System.out.printf(
        "Lookups: %8d operations performed in %4.2f seconds, %8.2f microseconds per call.\n",
       numQueries, lookupTime / 1000000000.0, lookupTime / 1000.0 / numQueries);
       
    assertTrue(addTime < 2500000000.0, "Poor performance: Add time took > 2.5 seconds");
    assertTrue(lookupTime < 5000000000.0, "Poor performance: Lookup time took > 5 seconds");
  }

}