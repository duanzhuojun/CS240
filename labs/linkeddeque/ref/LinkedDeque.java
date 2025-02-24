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

    // WARNING: This could cause an infinite loop if there is a cycle in the list.
    // while (current != null) {
    //   sb.append(current.item);
    //   if (current.next != null) {
    //     sb.append(", ");
    //   }
    //   current = current.next;
    // }

    for (int i = 0; i < size; i++) {
      sb.append(current.item);
      if (i < size - 1) {
        sb.append(", ");
      }
      current = current.next;
    }

    // Check if there are more elements in the list
    if (current != null) {
      sb.append(", ...");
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

    if (size == 0) {
      head = newNode;
      tail = newNode;
    } else {
      head.prev = newNode;
      head = newNode;
    }

    size++;
    return true;
  }

  @Override
  public boolean offerLast(E item) {
    // This should add the item to the end of the deque.

    Node newNode = new Node(item, tail, null);

    if (size == 0) {
      head = newNode;
      tail = newNode;
    } else {
      tail.next = newNode;
      tail = newNode;
    }

    size++;
    return true;
  }

  @Override
  public E pollFirst() {
    // This should remove AND return the first element in the deque.

    if (size == 0) {
      return null;
    }

    E data = head.item;

    if (size == 1) {
      head = null;
      tail = null;
    } else {
      head = head.next;
      head.prev = null;
    }

    size--;
    return data;
  }

  @Override
  public E pollLast() {
    // This should remove AND return the last element in the deque.

    if (size == 0) {
      return null;
    }

    E data = tail.item;

    if (size == 1) {
      head = null;
      tail = null;
    } else {
      tail = tail.prev;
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

      if (last == head) {
        pollFirst();
      } else if (last == tail) {
        pollLast();
      } else {
        last.prev.next = last.next;
        last.next.prev = last.prev;
        size--;
      }

      last = null; // Don't allow remove() to be called twice in a row
    }
  }
}
