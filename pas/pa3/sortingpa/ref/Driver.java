package pas.sorting;

import java.util.List;

/**
 * Driver that uses SortProfiler to test times of different sorts.
 *
 * @author Kyle Mirra
 * @version 11/1/24
 */
public class Driver {

  /**
   * Main method.
   */
  public static void main(String[] args) {

    //Creates a sortProfiler object to sort a list of 1000 items using mergeSortAdaptive
    SortProfiler sp = new SortProfiler(List.of(MergeSortImproved::mergeSortAdaptive),
                                       List.of("mergesort adaptive"),
                                       10000, 10, 10000, 1000,
                                       Generators::generateRandom);

    /* Runs the profiler to test mergeSortAdaptive with thresholds values ranging from 15 to 120
     in increments of 5
     20, 25, 30, 35, and 40 were consistently the best*/
    for (int i = 20; i <= 40; i += 1) {
      MergeSortImproved.setThreshold(i);
      System.out.println("Threshold of " + i);
      sp.run(System.out);
      System.out.println("");
    }

    /* Because 20, 25, 30, 35, and 40 were the best, this ranges from 20 to 40 in increments of 1
     34 was found to consistently be the best */
    for (int i = 30; i <= 55; i += 1) {
      MergeSortImproved.setThreshold(i);
      System.out.println("Threshold of " + i);
      sp.run(System.out);
      System.out.println("");
    }



  }
}
