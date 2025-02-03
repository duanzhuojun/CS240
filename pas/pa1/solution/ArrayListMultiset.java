package pas.multiset;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;


/**
 * Inefficient Multiset implementation that explicitly stores distinct copies into an ArrayList when
 * duplicate items are added.
 *
 * @author Nathan Sprague
 * @version V2, 02/2023
 *
 */
public class ArrayListMultiset<E> extends java.util.AbstractCollection<E> implements Multiset<E> {

  private ArrayList<E> elements;

  /**
   * Create an empty ArrayListMultiset.
   */
  public ArrayListMultiset() {
    elements = new ArrayList<E>();
  }

  @Override
  public boolean add(E item) {
    add(item, 1);
    return true;
  }

  @Override
  public int add(E item, int occurances) {
    int num = getCount(item);
    for (int i = 0; i < occurances; i++) {
      elements.add(item);
    }
    return num;
  }

  @Override
  public void clear() {
    elements.clear();
  }

  @Override
  public boolean contains(Object item) {
    return elements.contains(item);
  }

  @Override
  public int getCount(Object item) {
    int total = 0;

    for (E element : elements) {
      if (element.equals(item)) {
        total++;
      }
    }

    return total;
  }

  @SuppressWarnings("rawtypes")
  @Override
  public boolean equals(Object other) {

    if (!(other instanceof Multiset) || ((Multiset) other).size() != size()) {
      return false;
    }

    for (E element : elements) {
      if (this.getCount(element) != ((Multiset) other).getCount(element)) {
        return false;
      }
    }

    return true;
  }

  @Override
  public Iterator<E> iterator() {
    return elements.iterator();
  }

  @Override
  public boolean remove(Object item) {
    return elements.remove(item);
  }

  @Override
  public int size() {
    return elements.size();
  }

  @Override
  public String toString() {
    Set<E> added = new HashSet<>();
    String result = "[";

    for (E element : elements) {

      if (!added.contains(element)) {

        if (added.size() > 0) {
          result += ", ";
        }

        result += element.toString() + " x " + this.getCount(element);
      }
      added.add(element);
    }
    return result + "]";
  }

  /**
   * removeAll is not supported by Multisets.
   */
  @Override
  public boolean removeAll(Collection<?> collection) {
    throw new UnsupportedOperationException();
  }

  /**
   * retainAll is not supported by Multisets.
   */
  @Override
  public boolean retainAll(Collection<?> collection) {
    throw new UnsupportedOperationException();
  }

  /**
   * The role of the hashCode method will be addressed later in the semester.
   *
   * @return 1, always 1.
   */
  @Override
  public int hashCode() {
    return 1;
  }



}
