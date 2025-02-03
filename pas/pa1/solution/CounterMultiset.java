package pas.multiset;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;


/**
 * Multiset collection type that uses an ArrayList of counters.
 *
 * @author CS240 instructors
 * @version V2, 02/2025
 *
 */
public class CounterMultiset<E> extends java.util.AbstractCollection<E> implements Multiset<E> {

  private HashMap<E, Integer> counters;
  private int size;

  /**
   * Create an empty CounterMultiset.
   */
  public CounterMultiset() {
    counters = new HashMap<>();
    size = 0;
  }

  @Override
  public boolean add(E item) {
    add(item, 1);
    return true;
  }

  // /**
  //  * Return the index of the counter Pair for the indicated item, or -1 if there is no such item.
  //  * This helper method will be useful for many of the methods below. Returning the index is
  //  * (arguably) more useful than returning the item itself because it supports remove as well as
  //  * other methods.
  //  */
  // private int counterIndex(Object item) {

  //   for (int i = 0; i < counters.size(); i++) {
  //     if (item.equals(counters.get(i).getFirst())) {
  //       return i;
  //     }
  //   }
  //   return -1;
  // }

  /**
   * Add some number of occurrences for an item.
   *
   * @param item The item to add
   * @param occurances The number of repeats to add
   * @return The count of the item before the operation.
   */
  @Override
  public int add(E item, int occurrences) {
    // int index = counterIndex(item);
    // int oldCount = 0;
    // if (index == -1) {
    //   counters.add(new Pair<>(item, occurrences));
    // } else {
    //   oldCount = counters.get(index).getSecond();
    //   counters.get(index).setSecond(oldCount + occurrences);
    // }
    // size += occurrences;
    // return oldCount;
    int oldCount  = 0;
    if (this.counters.containsKey(item)) {
      oldCount = this.counters.get(item);
    }
    this.counters.put(item, oldCount + occurrences);
    this.size += occurrences;
    return oldCount;
  }

  @Override
  public void clear() {
    counters.clear();
    size = 0;
  }

  // ------------------------------------------------------------
  // Note that the contains method is not strictly necessary. It could be
  // inherited froM AbstractCollection, which would use the iterator. This is much
  // more efficient since it doesn't require iterating over repeats.
  // ------------------------------------------------------------
  @SuppressWarnings("unchecked")
  @Override
  public boolean contains(Object item) {
    return this.counters.containsKey((E) item);
  }

  @SuppressWarnings("unchecked")
  @Override
  public int getCount(Object item) {
    if (this.counters.containsKey((E) item)) {
      return this.counters.get((E) item);
    }

    return 0;
  }



  @Override
  public boolean equals(Object other) {

    if (!(other instanceof Multiset) || ((Multiset<?>) other).size() != size()) {
      return false;
    }

    // for (Pair<E, Integer> counter : counters) {
    //   if (counter.getSecond() != ((Multiset<?>) other).getCount(counter.getFirst())) {
    //     return false;
    //   }
    // }

    for (E key : this.counters.keySet()) {
      if (((Multiset<?>) other).contains(key)) {
        if (this.counters.get(key) != ((Multiset<?>) other).getCount(key)) {
          return false;
        }
      }

 }
    return true;
  }

  @Override
  public Iterator<E> iterator() {
    return new CountIterator();
  }

  private class CountIterator implements Iterator<E> {
    ArrayList<E> keyList = new ArrayList<>(counters.keySet());

    private int index = 0; // Which counter am I currently working with.
    private int prevIndex = -1; // Last counter returned (or -1 if already deleted)
    private int count = 0; // How many times have I returned the current item.


    @Override
    public boolean hasNext() {
      return index < counters.size();
    }

    @Override
    public E next() {
      if (!hasNext()) {
        throw new NoSuchElementException();
      }

      E result;
      // result = counters.get(index).getFirst();
      result = keyList.get(index);
      prevIndex = index;
      count++;

      // Move to the next pair if necessary...
      // if (count >= counters.get(index).getSecond()) {
        if (count >= counters.get(result)) {
        count = 0;
        index++;
      }
      return result;
    }

    @Override
    public void remove() {

      if (prevIndex == -1) {
        throw new IllegalStateException();
      }

      // int oldCount = counters.get(prevIndex).getSecond();
      int oldCount = counters.get(keyList.get(prevIndex));

      if (oldCount == 1) {
        counters.remove(keyList.get(prevIndex));
        keyList.remove(prevIndex);
        index--; // we need to move the index back since we just removed
                 // the previous element.
      } else {
        // counters.get(prevIndex).setSecond(oldCount - 1);
        counters.put(keyList.get(prevIndex), counters.get(keyList.get(prevIndex)) - 1);
      }

      size--;
      prevIndex = -1;
    }

  }

  // // ------------------------------------------------------------
  // // This remove method is not strictly necessary. It could be inherited from
  // // AbstractCollection, which would use the iterator. This is much more efficient
  // // since it doesn't require iterating over repeats.
  // // ------------------------------------------------------------
  // @Override
  // public boolean remove(Object item) {
  //   int index = counterIndex(item);

  //   if (index == -1) {
  //     return false;
  //   } else if (counters.get(index).getSecond() == 1) {
  //     counters.remove(index);
  //   } else {
  //     int oldCount = counters.get(index).getSecond();
  //     counters.get(index).setSecond(oldCount - 1);
  //   }
  //   size--;

  //   return true;
  // }


  @Override
  public int size() {
    return size;
  }

  @Override
  public String toString() {
    String result = "[";

    // for (int i = 0; i < counters.size(); i++) {
    //   Pair<E, Integer> counter = counters.get(i);
    //   result += counter.getFirst().toString() + " x " + counter.getSecond();
    //   if (i < counters.size() - 1) {
    //     result += ", ";
    //   }
    // }
    int  i  = 0;
    for (E key : counters.keySet()) {
      result += key.toString() + " x " + counters.get(key);
      if (i < counters.size() - 1) {
        result += ", ";
      }
      i++;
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
