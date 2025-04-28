package labs.graphs;

import static org.junit.Assert.*;

import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

public class GraphTest {

  private Graph<String> graph;
  
  @Before
  public void setUp() throws Exception {
    String[] nodes = {"A", "B", "C", "D", "E"};
    graph = new Graph<>(nodes);
  }

  @Test
  public void testIsAdjacentAfterAddDirected() {
    assertFalse(graph.isAdjacent("A", "B"));
    graph.addDirected("A", "B");
    assertTrue(graph.isAdjacent("A", "B"));
    assertFalse(graph.isAdjacent("B", "A"));
  }
  
  @Test
  public void testIsAdjacentAfterAddUndirected() {
    assertFalse(graph.isAdjacent("A", "B"));
    graph.addUndirected("A", "B");
    assertTrue(graph.isAdjacent("A", "B"));
    assertTrue(graph.isAdjacent("B", "A"));
    assertFalse(graph.isAdjacent("A", "C"));
  }
  
  @Test
  public void testIteratorHasNextAndNext() {
    String[] nodes = {"A", "B", "C"};
    Graph<String> graph = new Graph<>(nodes);
    Iterator<String> iter = graph.iterator();
    
    assertTrue(iter.hasNext());
    assertTrue(iter.hasNext());
    assertEquals("A", iter.next());
    assertEquals("B", iter.next());
    assertTrue(iter.hasNext());
    assertEquals("C", iter.next());
    assertFalse(iter.hasNext());
  }
  
  @Test(expected = NoSuchElementException.class)
  public void testIteratorThrowsExceptionIfNextCalledWhenHasNextFalse() {
    String[] nodes = {"A"};
    Graph<String> graph = new Graph<>(nodes);
    Iterator<String> iter = graph.iterator();
    iter.next();
    iter.next();
  }
  
  @Test
  public void testNeighborIteratorSingleNeighbor() {
    graph.addDirected("A", "D");
    
    Iterator<String> iter = graph.neighbors("A");
    
    assertTrue(iter.hasNext());
    assertTrue(iter.hasNext());
    assertEquals("D", iter.next());
    assertFalse(iter.hasNext());
  }
  
  @Test
  public void testNeighborIteratorMultipleNeighbors() {
    graph.addDirected("C", "D");
    graph.addDirected("C", "A");
    graph.addDirected("C", "B");
    
    HashSet<String> expectedNeighbors = new HashSet<>();
    expectedNeighbors.add("D");
    expectedNeighbors.add("A");
    expectedNeighbors.add("B");
    
    Iterator<String> iter = graph.neighbors("C");
    HashSet<String> actualNeighbors = new HashSet<>();
    
    while (iter.hasNext()) {
      assertTrue(actualNeighbors.add(iter.next())); //false if already there.
    }
    
    assertEquals(expectedNeighbors, actualNeighbors);
    assertFalse(iter.hasNext());
    
  }
  
  @Test(expected = NoSuchElementException.class)
  public void testNeighborsIteratorThrowsExceptionIfNextCalledWhenHasNextFalse() {
    String[] nodes = {"A"};
    Graph<String> graph = new Graph<>(nodes);
    Iterator<String> iter = graph.neighbors("A");
    iter.next();
  }
  
  
}
