import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Singly-linked list implementation of the CS 240 List interface.
 *
 * This interface stores a head reference, but no tail. Therefore adding or
 * removing items at the end of the list will require O(n) steps.
 *
 * @author CS 240 Instructors and ???
 *
 */
public class SinglyLinkedList<E> implements SimpleList<E> {

  private Node head;
  private int size;

  /**
   * Private inner Node class.
   */
  private class Node {

    private Node next;
    private E item;

    public Node(Node next, E item) {
      this.next = next;
      this.item = item;
    }

  }

  /**
   * Construct an empty list.
   */
  public SinglyLinkedList() {
    head = null;
    size = 0;
  }

  /**
   * Helper method for obtaining the Node at a particular index. Helpful for get
   * and append.
   * 
   * @throws IndexOutOfBoundsException if the provided index is out of bounds.
   */
  private Node getNode(int index) {

    // This should be implemented by creating a local variable named something like
    // "curNode" that will be initialized to the head of the list. Use a for loop to
    // step forward the desired number of times by repeatedly assigning curNode.next
    // to curNode.

    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException();
    }

    Node curNode = head;
    for (int i = 0; i < index; i++) {
      curNode = curNode.next;
    }
    return curNode;
  }

  @Override
  public E get(int index) {

    // This should be one line of code.

    return getNode(index).item;
  }

  @Override
  public void add(E item) {

    // You can use getNode to obtain the last node in the list and then modify it's
    // next reference. Don't forget to update the list size.

    if (head == null) {
      addFirst(item);
    } else {
      Node lastNode = getNode(size - 1);
      lastNode.next = new Node(null, item);
      size++;
    }
  }

  @Override
  public void addFirst(E item) {
    head = new Node(head, item);
    size++;
  }

  @Override
  public boolean contains(E item) {

    // Perform a sequential search over the nodes in the list starting at the head.
    // Again, you should create a local variable named curNode. This reference
    // should be updated until the item is found or until the end of the list has
    // been reached.

    Node curNode = head;
    while (curNode != null) {
      if (curNode.item.equals(item)) {
        return true;
      }
      curNode = curNode.next;
    }
    return false;
  }

  @Override
  public void remove(int index) {

    // This method is a bit more complicated than the others. You will need to
    // consider three cases:
    //
    // 1. If the list is empty, you should throw a NoSuchElementException.
    //
    // 2. If the index is 0, you should update the head reference to point to the
    // second node in the list.
    //
    // 3. In the general case, you will need to find the node BEFORE the node that
    // needs to be removed. This is because you will need to update the next
    // reference of the predecessor to point to the node AFTER the node that needs
    // to be removed.

    if (head == null) {
      throw new NoSuchElementException();
    }

    if (index == 0) {
      head = head.next;
    } else {
      Node prevNode = getNode(index - 1);
      Node curNode = prevNode.next;
      prevNode.next = curNode.next;
    }

    size--;
  }

  @Override
  public void clear() {
    head = null;
    size = 0;
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public Iterator<E> iterator() {
    return new SinglyLinkedListIterator();
  }

  private class SinglyLinkedListIterator implements Iterator<E> {

    // You should have a single Node as an instance variable. This reference will be
    // used to keep track of your position during iteration.

    private Node curNode = head;

    @Override
    public boolean hasNext() {

      return curNode != null;
    }

    @Override
    public E next() {

      // Don't forget to throw a NoSuchElementException if there are no more elements to return.

      if (!hasNext()) {
        throw new NoSuchElementException();
      }

      E item = curNode.item;
      curNode = curNode.next;
      return item;
    }
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();

    Node cur = head;
    while (cur != null) {
      sb.append(cur.item);
      sb.append(", ");
      cur = cur.next;
    }

    // Remove the last comma and space
    if (size > 0) {
      sb.setLength(sb.length() - 2);
    }

    // Add brackets
    sb.insert(0, "[");
    sb.append("]");

    return sb.toString();
  }
}
