import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Doubly-linked-list implementation of the java.util.Deque interface. This implementation is more
 * space-efficient than Java's LinkedList class for large collections because each node contains a
 * block of elements instead of only one. This reduces the overhead required for next and previous
 * node references.
 *
 * <p>
 * This implementation does not allow null's to be added to the collection. Adding a null will
 * result in a NullPointerException.
 * 
 * @author
 * @version
 * 
 */
public class HybridDeque<E> extends AbstractDeque<E> {

  /*
   * IMPLEMENTATION NOTES ----------------------------------
   *
   * The list of blocks is never empty, so leftBlock and rightBlock are never equal to null. The
   * list is not circular.
   *
   * A deque's first element is at leftBlock.elements[leftIndex]
   * 
   * and its last element is at rightBlock.elements[rightIndex].
   * 
   * The indices, leftIndex and rightIndex are always in the range:
   * 
   * 0 <= index < blockSize
   *
   * And their exact relationship is:
   * 
   * (leftIndex + size - 1) % blockSize == rightIndex
   *
   * Whenever leftBlock == rightBlock, then:
   * 
   * leftIndex + size - 1 == rightIndex
   *
   * However, when leftBlock != rightBlock, the leftIndex and rightIndex become indices into
   * distinct blocks and either may be larger than the other.
   *
   * Empty deques have:
   * 
   * size == 0
   * 
   * leftBlock == rightBlock
   * 
   * leftIndex == CENTER + 1
   * 
   * rightIndex == CENTER
   * 
   * Checking for size == 0 is the intended way to see whether the Deque is empty.
   * 
   * 
   * (Comments above are a lightly modified version of comments in Python's deque implementation:
   * https://hg.python.org/cpython/file/3.5/Modules/_collectionsmodule.c
   * https://docs.python.org/3.5/license.html)
   * 
   */

  // These should be private constants! Leave them like this to facilitate
  // grading. --------------------------------
  protected static int BLOCK_SIZE = 64;
  protected static int CENTER = (BLOCK_SIZE - 1) / 2;
  // ------------------------------------------


  private Cursor leftCursor;
  private Cursor rightCursor;
  private int size;


  /**
   * Doubly linked list node (or block) containing an array with space for multiple elements.
   *
   */
  private class Block {
    private E[] elements;
    private Block next;
    private Block prev;

    /**
     * Block Constructor.
     * 
     * @param prev Reference to previous block, or null if this is the first
     * @param next Reference to next block, or null if this is the last
     */
    @SuppressWarnings("unchecked")
    public Block(Block prev, Block next) {
      this.elements = (E[]) (new Object[BLOCK_SIZE]);
      this.next = next;
      this.prev = prev;
    }

  }



  /**
   * Many of the complications of implementing this Deque class are related to the fact that there
   * are two pieces of information that need to be maintained to track a position in the deque: a
   * block reference and the index within that block. This class combines those two pieces of
   * information and provides the logic for moving forward and backward through the deque structure.
   */
  private class Cursor {
    private final Block block;
    private final int index;

    public Cursor(HybridDeque<E>.Block block, int index) {
      this.block = block;
      this.index = index;
    }

    /**
     * Increment the cursor, crossing a block boundary if necessary.
     * 
     * @return A new cursor at the next position
     */
    private Cursor next() {
      if (index == BLOCK_SIZE - 1) {
        if (block.next == null) {
          return null;
        } else {
          return new Cursor(block.next, 0);
        }
      } else {
        return new Cursor(block, index + 1);
      }
    }

    /**
     * Decrement the cursor, crossing a block boundary if necessary.
     * 
     * @return A new cursor at the previous position
     */
    private Cursor prev() {
      if (index == 0) {
        if (block.prev == null) {
          return null;
        } else {
          return new Cursor(block.prev, BLOCK_SIZE - 1);
        }
      } else {
        return new Cursor(block, index - 1);
      }
    }

    /**
     * Two cursors are equal if they refer to the same index in the same block.
     */
    public boolean equals(Object other) {
      @SuppressWarnings("unchecked")
      Cursor otherCursor = (Cursor) other;
      return otherCursor.block == block && otherCursor.index == index;
    }

    /**
     * Return the element stored at this cursor.
     */
    public E get() {
      return block.elements[index];
    }

    /**
     * Set the element at this cursor.
     */
    public void set(E item) {
      block.elements[index] = item;
    }

  }



  /**
   * Create an empty HybridDeque.
   */
  public HybridDeque() {
    init();
  }

  private void init() {
    Block block = new Block(null, null);
    leftCursor = new Cursor(block, CENTER + 1);
    rightCursor = new Cursor(block, CENTER);
    size = 0;
  }

  @Override
  public void clear() {
    init();
  }

  @Override
  public boolean offerLast(E element) {

    if (element == null) {
      throw new NullPointerException();
    }

    if (rightCursor.next() == null) { // block is full!
      rightCursor.block.next = new Block(rightCursor.block, null);
    }

    rightCursor = rightCursor.next();
    rightCursor.set(element);
    size++;

    return true;

  }

  @Override
  public boolean offerFirst(E element) {
    if (element == null) {
      throw new NullPointerException();
    }

    if (leftCursor.prev() == null) { // block is full!
      leftCursor.block.prev = new Block(null, leftCursor.block);
    }

    leftCursor = leftCursor.prev();
    leftCursor.set(element);

    size++;

    return true;
  }

  @Override
  public E peekFirst() {
    if (isEmpty()) {
      return null;
    }

    return leftCursor.get();
  }

  @Override
  public E peekLast() {
    if (isEmpty()) {
      return null;
    }

    return rightCursor.get();
  }

  @Override
  public E pollFirst() {
    if (isEmpty()) {
      return null;
    }

    E item = leftCursor.get();
    leftCursor.set(null);

    if (size == 1) {
      init();
    } else {
      leftCursor = leftCursor.next();
      size--;
      if (leftCursor.index == 0) { // Removed last element from a block
        leftCursor.block.prev = null;
      }
    }

    return item;
  }

  @Override
  public E pollLast() {
    if (isEmpty()) {
      return null;
    }

    E item = peekLast();
    delete(rightCursor);
    return item;
  }

  @Override
  public boolean removeFirstOccurrence(Object item) {
    Iterator<E> it = iterator();

    while (it.hasNext()) {
      if (it.next().equals(item)) {
        it.remove();
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean removeLastOccurrence(Object item) {
    Iterator<E> it = descendingIterator();

    while (it.hasNext()) {
      if (it.next().equals(item)) {
        it.remove();
        return true;
      }
    }
    return false;
  }

  @Override
  public Iterator<E> iterator() {
    return new DequeIterator();
  }

  @Override
  public Iterator<E> descendingIterator() {
    return new DequeDescendingIterator();

  }

  private void delete(Cursor deleteCursor) {

    if (size() == 1) { // Last element is a special case.
      init();

    } else {

      if (deleteCursor.equals(rightCursor)) {
        // Deleting rightmost element, no shifting required.
        deleteCursor.set(null);

      } else {
        // Shift all elements after the cursor one spot to the left...
        Cursor curCursor = deleteCursor;
        Cursor nextCursor = curCursor.next();

        do {
          curCursor.set(nextCursor.get());
          curCursor = nextCursor;
          nextCursor = nextCursor.next();
        } while (!curCursor.equals(rightCursor));

        rightCursor.set(null);
      }

      // Update the cursor
      rightCursor = rightCursor.prev();

      if (rightCursor.index == BLOCK_SIZE - 1) {
        // Just removed the final element from a block...
        rightCursor.block.next = null;
      }

      size--;
    }
  }


  /**
   * Forward iterator class.
   *
   */
  private class DequeIterator implements Iterator<E> {
    private Cursor cur;
    private Cursor previous;
    private int count;

    public DequeIterator() {
      cur = leftCursor;
      previous = null;
      count = size;
    }

    @Override
    public boolean hasNext() {
      return count > 0;
    }

    @Override
    public E next() {
      if (!hasNext()) {
        throw new NoSuchElementException();
      }

      E item = cur.get();
      previous = cur;
      cur = cur.next();
      count--;

      return item;
    }

    @Override
    public void remove() {
      if (previous == null) {
        throw new IllegalStateException();
      }
      delete(previous);
      cur = previous;
      previous = null;
    }

  }

  /**
   * Descending iterator class.
   */
  private class DequeDescendingIterator implements Iterator<E> {
    private Cursor cur;
    private Cursor previous;
    private int count;

    public DequeDescendingIterator() {
      cur = rightCursor;
      previous = null;
      count = size();
    }

    @Override
    public boolean hasNext() {
      return count > 0;
    }

    @Override
    public E next() {
      if (!hasNext()) {
        throw new NoSuchElementException();
      }

      E item = cur.get();
      previous = cur;
      cur = cur.prev();
      count--;

      return item;
    }

    @Override
    public void remove() {
      if (previous == null) {
        throw new IllegalStateException();
      }
      delete(previous);
      previous = null;
    }
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  @SuppressWarnings("rawtypes")
  public boolean equals(Object other) {
    if (!(other instanceof Deque)) {
      return false;
    }

    Deque otherDeque = (Deque) other;
    if (otherDeque.size() != size()) {
      return false;
    }

    Iterator it1 = iterator();
    Iterator it2 = otherDeque.iterator();

    while (it1.hasNext()) {
      if (!it1.next().equals(it2.next())) {
        return false;
      }
    }
    return true;

  }

  /**
   * DO NOT MODIFY THIS METHOD. This will be used in grading/testing to modify the default block
   * size..
   * 
   * @param blockSize The new block size
   */
  protected static void setBlockSize(int blockSize) {
    HybridDeque.BLOCK_SIZE = blockSize;
    HybridDeque.CENTER = (blockSize - 1) / 2;
  }


}
