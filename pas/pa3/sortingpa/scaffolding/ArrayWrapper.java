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

  private E[] data;
  private int operations = 0;

  /**
   * Create a new array with the given length.
   * @param length the length of the array
   */
  @SuppressWarnings("unchecked")
  public ArrayWrapper(int length) {
    if (length < 0) {
      throw new IllegalArgumentException("Length must be non-negative.");
    }

    data = (E[]) new Object[length];
  }

  /**
   * Get the value at the given index.
   * @param index the index to get
   * @return the value at the given index
   * @throws ArrayIndexOutOfBoundsException if the index is out of bounds
   */
  public E get(int index) {
    if (index < 0 || index >= data.length) {
      throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
    }

    operations++;
    return data[index];
  }

  /**
   * Set the value at the given index.
   * @param index the index to set
   * @param value the value to set
   * @throws ArrayIndexOutOfBoundsException if the index is out of bounds
   */
  public void set(int index, E value) {
    if (index < 0 || index >= data.length) {
      throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
    }

    operations++;
    data[index] = value;
  }

  /**
   * Swap the values at the given indices.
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
   * @return the length of the array
   */
  public int length() {
    return data.length;
  }

  /**
   * Get the number of operations performed on this array.
   * @return the number of operations
   */
  public int getOperationCount() {
    return operations;
  }
}
