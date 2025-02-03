package pas.multiset;

import java.util.Iterator;

/**
 * Multiset Interface. A Multiset is a generalization of a set that allows duplicate elements.
 *
 * @author Nathan Sprague
 *
 */
public interface Multiset<E> extends java.util.Collection<E> {

  // ---------------------------------
  // Note that only add and getCount strictly need to be listed in this interface.
  // All other methods are inherited from Collection. These methods are included
  // here so that more specific Javadoc comments can be provided. Those Javadoc comments will be
  // "inherited" by implementing classes when Javadoc pages are generated.
  // ---------------------------------

  /**
   * Add an item. Always returns true.
   *
   * @param item The item to add
   */
  @Override
  public boolean add(E item);

  /**
   * Add some number of occurrences for an item.
   *
   * @param item The item to add
   * @param occurances The number of repeats to add
   * @return The count of the item before the operation.
   */
  public int add(E item, int occurances);

  /**
   * Remove all elements.
   */
  @Override
  public void clear();

  /**
   * Return true if the provided item is contained in the Multiset.
   *
   * @param item The item to check
   * @return true if the item is in the Multiset, false otherwise
   */
  @Override
  public boolean contains(Object item);


  /**
   * Return a count of the number of occurrences of the provided item in the Multiset.
   *
   * @param item The item to count
   * @return The number of occurrences
   */
  public int getCount(Object item);

  /**
   * Return true if the provided object is equal to this Multiset. Two Multisets are considered to
   * be equal if they contain the same elements with the same counts.
   *
   * @param other The object to check for equality
   * @return true if the object is equal to this Multiset
   */
  @Override
  public boolean equals(Object other);


  /**
   * Return an iterator for this Multiset. Repeated elements will be returned the appropriate number
   * of times by the iterator.
   *
   * @return The iterator
   */
  @Override
  public Iterator<E> iterator();

  /**
   * Reduce the count of the provided element by one. Remove the element if the count reaches 0.
   *
   * @param item The element to remove
   * @return true if the element was contained in the Multiset
   */
  @Override
  public boolean remove(Object item);

  /**
   * Return the total number of elements stored in the Multiset, taking into account the number of
   * occurrences of each element.
   *
   * @return The total number of elements
   */
  @Override
  public int size();

  /**
   * Return a String representation of this Multiset. A string representation of each element will
   * be included along with the count for that element. For example, the Multiset [a, a, b] could be
   * represented by the String "[a x 2, b x 1]". The order of the elements is not specified.
   *
   * @return A string representation of the Multiset
   */
  @Override
  public String toString();


}
