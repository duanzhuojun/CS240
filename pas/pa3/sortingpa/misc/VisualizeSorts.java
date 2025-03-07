package pas.sorting;

import java.util.ArrayList;
import org.knowm.xchart.SwingWrapper;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.XYChartBuilder;

/**
 * A class to visualize the performance of various sorting algorithms.
 * 
 * Requires XChart library: https://knowm.org/open-source/xchart/
 */
public class VisualizeSorts {

  private static final int MAX_N = 100;
  private static final int NUM_TRIALS = 3;

  public static void main(String[] args) {
    plotBasicSorts();
    plotInsertionVsMerge();
  }

  public static void plotBasicSorts() {
    ArrayList<Integer> xValues = new ArrayList<>();

    ArrayList<Double> insertionSortData = new ArrayList<>();
    ArrayList<Double> selectionSortData = new ArrayList<>();
    ArrayList<Double> mergeSortData = new ArrayList<>();
    ArrayList<Double> quickSortData = new ArrayList<>();

    for (int n = 1; n <= MAX_N; n++) {
      double averageOperationsInsertion = 0;
      double averageOperationsSelection = 0;
      double averageOperationsMerge = 0;
      double averageOperationsQuick = 0;

      for (int i = 0; i < NUM_TRIALS; i++) {
        ArrayWrapper<Integer> data = new ArrayWrapper<>(Generators.generateRandom(n));
        ArrayWrapper<Integer> data2 = ArrayWrapper.copyOf(data);
        ArrayWrapper<Integer> data3 = ArrayWrapper.copyOf(data);
        ArrayWrapper<Integer> data4 = ArrayWrapper.copyOf(data);

        ArrayWrapper.resetTotalOperations(); // Always call RESET before sorting
        BasicSorts.insertionSort(data);
        averageOperationsInsertion += ArrayWrapper.getTotalOperations();

        ArrayWrapper.resetTotalOperations();
        BasicSorts.selectionSort(data2);
        averageOperationsSelection += ArrayWrapper.getTotalOperations();

        ArrayWrapper.resetTotalOperations();
        MergeSort.mergeSort(data3);
        averageOperationsMerge += ArrayWrapper.getTotalOperations();

        ArrayWrapper.resetTotalOperations();
        QuickSort.quickSort(data4);
        averageOperationsQuick += ArrayWrapper.getTotalOperations();
      }

      averageOperationsInsertion /= NUM_TRIALS;
      averageOperationsSelection /= NUM_TRIALS;
      averageOperationsMerge /= NUM_TRIALS;
      averageOperationsQuick /= NUM_TRIALS;

      xValues.add(n);
      insertionSortData.add(averageOperationsInsertion);
      selectionSortData.add(averageOperationsSelection);
      mergeSortData.add(averageOperationsMerge);
      quickSortData.add(averageOperationsQuick);
    }

    // Plot line graph
    XYChart chart = new XYChartBuilder().width(800).height(600).title("Basic Sorts").xAxisTitle("n")
        .yAxisTitle("Operations").build();
    chart.addSeries("Insertion Sort", xValues, insertionSortData);
    chart.addSeries("Selection Sort", xValues, selectionSortData);
    chart.addSeries("Merge Sort", xValues, mergeSortData);
    chart.addSeries("Quick Sort", xValues, quickSortData);
    new SwingWrapper<XYChart>(chart).displayChart();
  }

  public static void plotInsertionVsMerge() {
    ArrayList<Integer> xValues = new ArrayList<>();
    ArrayList<Double> insertionSortData = new ArrayList<>();
    ArrayList<Double> mergeSortData = new ArrayList<>();

    for (int n = 1; n <= MAX_N; n++) {
      double averageOperationsInsertion = 0;
      double averageOperationsMerge = 0;

      for (int i = 0; i < NUM_TRIALS; i++) {
        ArrayWrapper<Integer> data = new ArrayWrapper<>(Generators.generateRandom(n));
        ArrayWrapper<Integer> data2 = ArrayWrapper.copyOf(data);

        BasicSorts.insertionSort(data);
        averageOperationsInsertion += data.getOperationCount();

        ArrayWrapper.resetTotalOperations();
        MergeSort.mergeSort(data2);
        averageOperationsMerge += ArrayWrapper.getTotalOperations(); // Needed because MergeSort uses multiple arrays
      }

      averageOperationsInsertion /= NUM_TRIALS;
      averageOperationsMerge /= NUM_TRIALS;

      xValues.add(n);
      insertionSortData.add(averageOperationsInsertion);
      mergeSortData.add(averageOperationsMerge);
    }

    // Plot line graph
    XYChart chart = new XYChartBuilder().width(800).height(600).title("Insertion vs Selection Sort")
        .xAxisTitle("n").yAxisTitle("Operations").build();
    chart.addSeries("Insertion Sort", xValues, insertionSortData);
    chart.addSeries("Merge Sort", xValues, mergeSortData);
    new SwingWrapper<XYChart>(chart).displayChart();
  }
}
