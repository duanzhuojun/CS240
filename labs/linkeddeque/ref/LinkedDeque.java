package labs.linkeddeque;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A deque implemented using a doubly-linked list.
 *
 * @author CS 240 instructors and YOU
 * @version Spring 2025
 *
 * @param <E> the type of elements in this deque
 */
public class LinkedDeque<E> extends AbstractDeque<E> {

  //////////////////////////////////////////////////////
  // DO NOT MODIFY THE CODE IN THIS SECTION

  // Node class for a doubly-linked list
  private class Node {
    E item;
    Node prev;
    Node next;

    Node(E item, Node prev, Node next) {
      this.item = item;
      this.prev = prev;
      this.next = next;
    }
  }

  private Node head;
  private Node tail;
  private int size;

  // Default constructor.
  public LinkedDeque() {
    head = null;
    tail = null;
    size = 0;
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public void clear() {
    head = null;
    tail = null;
    size = 0;
  }

  @Override
  public E peekFirst() {
    if (head == null) {
      return null;
    }

    return head.item;
  }

  @Override
  public E peekLast() {
    if (tail == null) {
      return null;
    }

    return tail.item;
  }

  @Override
  public boolean removeFirstOccurrence(Object object) {
    // NOTE: You do not need to implement this method.
    return false;
  }

  @Override
  public boolean removeLastOccurrence(Object object) {
    // NOTE: You do not need to implement this method.
    return false;
  }

  @Override
  public Iterator<E> iterator() {
    return new LinkedDequeIterator();
  }

  @Override
  public Iterator<E> descendingIterator() {
    // NOTE: You do not need to implement this method.
    return null;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("[");

    Node current = head;
    while (current != null) {
      sb.append(current.item);
      if (current.next != null) {
        sb.append(", ");
      }
      current = current.next;
    }

    sb.append("]");
    return sb.toString();
  }

  // END OF UNMODIFIABLE SECTION
  //////////////////////////////////////////////////////

  @Override
  public boolean offerFirst(E item) {
    // As an example, this one is implemented for you.

    Node newNode = new Node(item, null, head);

    if (head != null) {
      head.prev = newNode; // This node is now the previous node of the head
    }

    head = newNode; // The new node is now the head

    if (tail == null) {
      tail = head;
    }

    size++;
    return true;
  }

  @Override
  public boolean offerLast(E item) {
    // This should add the item to the end of the deque.

    Node newNode = new Node(item, tail, null);

    if (tail != null) {
      tail.next = newNode;
    }

    tail = newNode;

    if (head == null) {
      head = tail;
    }

    size++;
    return true;
  }

  @Override
  public E pollFirst() {
    // This should remove AND return the first element in the deque.

    if (head == null) {
      return null;
    }

    E data = head.item;
    head = head.next;

    if (head == null) {
      tail = null;
    } else {
      head.prev = null;
    }

    size--;
    return data;
  }

  @Override
  public E pollLast() {
    // This should remove AND return the last element in the deque.

    if (tail == null) {
      return null;
    }

    E data = tail.item;
    tail = tail.prev;

    if (tail == null) {
      head = null;
    } else {
      tail.next = null;
    }

    size--;
    return data;
  }

  // Iterator for the LinkedDeque class.
  // Feel free to modify the LinkedDequeIterator class in any way you wish.
  private class LinkedDequeIterator implements Iterator<E> {

    private Node current;
    private Node last;

    public LinkedDequeIterator() {
      current = head;
    }

    @Override
    public boolean hasNext() {
      return current != null;
    }

    @Override
    public E next() {
      if (!hasNext()) {
        throw new NoSuchElementException();
      }

      E data = current.item;
      last = current; // The last node visited by next()
      current = current.next; // Go right
      return data;
    }

    @Override
    public void remove() {
      if (last == null) {
        throw new IllegalStateException();
      }

      Node left = last.prev;
      Node right = last.next;

      if (left != null) {
        left.next = right;
      } else {
        head = right;
      }

      if (right != null) {
        right.prev = left;
      } else {
        tail = left;
      }

      last = null;
      size--;
    }
  }
}
