import static org.junit.Assert.*;

import org.junit.Test;
import edu.jmu.cs.gradingtier.unittests.junit.Grading;

public class WorkloadDriverTest {

  @Test
  @Grading(points = "10%")
  public void counterFriendlyTest() {
    ArrayListMultiset<Integer> arrayListSet = new ArrayListMultiset<>();
    CounterMultiset<Integer> counterSet = new CounterMultiset<>();

    long start = System.currentTimeMillis();
    WorkloadDriver.counterFriendlyOperations(arrayListSet);
    double elapsedArray = (System.currentTimeMillis() - start) / 1000.0;

    start = System.currentTimeMillis();
    WorkloadDriver.counterFriendlyOperations(counterSet);
    double elapsedCounter = (System.currentTimeMillis() - start) / 1000.0;

    assertTrue("Counter should be significantly faster! Counter time: " + elapsedCounter + "(s) "
        + "ArrayList time: " + elapsedArray + "(s)", elapsedCounter * 2 < elapsedArray);

  }
}
