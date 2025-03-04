package pas.sorting;

import java.util.List;

public class FindThreshold {
  public static void main(String[] args) {
    System.out.println("i,\tN,\ttime");
    for (int i = 5; i < 200; i += 2) {
      MergeSortImproved.MERGE_SORT_THRESHOLD = i;
      SortProfiler sp = new SortProfiler(List.of("merge_adaptive"),
                                        500000, 1, 500000, 4,
                                        Generators::generateEvil);
      System.out.print(i + ",\t");
      sp.run(System.out, false, true);
    }
  }
}
