package pas.sorting;

/**
 * An array that also tracks the number of operations performed on it.
 *
 * @param <E> the type of the elements in the array
 *
 * @author CS 240 Instructors
 * @version Spring 2025
 */
public class ArrayWrapper<E> {

  private static int totalOperations = 0;

  /**
   * Reset the total number of operations performed on all arrays.
   */
  protected static void resetTotalOperations() {
    totalOperations = 0;
  }

  /**
   * Get the total number of operations performed on all arrays.
   *
   * @return the total number of operations
   */
  protected static int getTotalOperations() {
    return totalOperations;
  }

  /**
   * Create a new ArrayWrapper with a copy of the given array.
   *
   * @param <T> the type of the elements in the array
   * @param original the array to copy
   * @return a new ArrayWrapper with a copy of the given array
   */
  public static <T> ArrayWrapper<T> copyOf(T[] original) {
    ArrayWrapper<T> copy = new ArrayWrapper<>(0);
    copy.data = original.clone();
    return copy;
  }

  /**
   * Create a new ArrayWrapper with a copy of the given ArrayWrapper.
   *
   * @param <T> the type of the elements in the array
   * @param original the ArrayWrapper to copy
   * @return a new ArrayWrapper with a copy of the given ArrayWrapper
   */
  public static <T> ArrayWrapper<T> copyOf(ArrayWrapper<T> original) {
    ArrayWrapper<T> copy = new ArrayWrapper<>(0);
    copy.data = original.toArray();
    return copy;
  }

  ////////////////////////////////////////////////////////////////////////
  // Instance variables and methods below

  private E[] data;
  private int operations;

  /**
   * Create a new array with the given length.
   *
   * @param length the length of the array
   */
  @SuppressWarnings("unchecked")
  public ArrayWrapper(int length) {
    if (length < 0) {
      throw new IllegalArgumentException("Length must be non-negative.");
    }

    data = (E[]) new Object[length];
    operations = 0;

    totalOperations += length; // Treat allocation of array as operations
  }

  /**
   * Create a new ArrayWrapper with the given array.
   *
   * @param data the array to wrap
   */
  public ArrayWrapper(E[] array) {
    if (array == null) {
      throw new IllegalArgumentException("Array must be non-null.");
    }

    data = array;
    operations = 0;

    totalOperations += array.length; // Treat allocation of array as operations
  }

  /**
   * Increment the number of operations performed on this array.
   */
  private void incrementOperations() {
    operations++;
    totalOperations++;
  }

  /**
   * Get the value at the given index.
   *
   * @param index the index to get
   * @return the value at the given index
   * @throws ArrayIndexOutOfBoundsException if the index is out of bounds
   */
  public E get(int index) {
    if (index < 0 || index >= data.length) {
      throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
    }

    incrementOperations();
    return data[index];
  }

  /**
   * Set the value at the given index.
   *
   * @param index the index to set
   * @param value the value to set
   * @throws ArrayIndexOutOfBoundsException if the index is out of bounds
   */
  public void set(int index, E value) {
    if (index < 0 || index >= data.length) {
      throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
    }

    incrementOperations();
    data[index] = value;
  }

  /**
   * Swap the values at the given indices.
   *
   * @param indexA the first index
   * @param indexB the second index
   * @throws ArrayIndexOutOfBoundsException if either index is out of bounds
   */
  public void swap(int indexA, int indexB) {
    if (indexA < 0 || indexA >= data.length) {
      throw new ArrayIndexOutOfBoundsException("Index A: " + indexA + " is out of bounds.");
    }

    if (indexB < 0 || indexB >= data.length) {
      throw new ArrayIndexOutOfBoundsException("Index B: " + indexB + " is out of bounds.");
    }

    // Swap the values -- operations are automatically counted in the get and set methods.
    E temp = get(indexA);
    set(indexA, get(indexB));
    set(indexB, temp);
  }

  /**
   * Get the length of the array.
   *
   * @return the length of the array
   */
  public int length() {
    return data.length;
  }

  /**
   * Get the number of operations performed on this array.
   *
   * @return the number of operations
   */
  public int getOperationCount() {
    return operations;
  }

  /**
   * Returns a copy of the array.
   *
   * @return a copy of the array
   */
  public E[] toArray() {
    return data.clone();
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("[");
    for (int i = 0; i < data.length; i++) {
      sb.append(data[i]);
      if (i < data.length - 1) {
        sb.append(", ");
      }
    }
    sb.append("]");
    return sb.toString();
  }
}
