import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;


/**
 * Multiset collection type that uses an ArrayList of counters.
 *
 * @author Nathan Sprague
 * @version V2, 02/2024
 *
 */
public class CounterMultiset<E> extends AbstractMultiset<E> {

  private ArrayList<Pair<E, Integer>> counters;
  private int size;

  /**
   * Create an empty CounterMultiset.
   */
  public CounterMultiset() {
    counters = new ArrayList<>();
    size = 0;
  }

  /**
   * Return the index of the counter Pair for the indicated item, or -1 if there is no such item.
   * This helper method will be useful for many of the methods below. Returning the index is
   * (arguably) more useful than returning the item itself because it supports remove as well as
   * other methods.
   */
  private int counterIndex(Object item) {

    for (int i = 0; i < counters.size(); i++) {
      if (item.equals(counters.get(i).getFirst())) {
        return i;
      }
    }
    return -1;
  }

  @Override
  public int add(E item, int occurrences) {
    int index = counterIndex(item);
    int oldCount = 0;
    if (index == -1) {
      counters.add(new Pair<>(item, occurrences));
    } else {
      oldCount = counters.get(index).getSecond();
      counters.get(index).setSecond(oldCount + occurrences);
    }
    size += occurrences;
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
  @Override
  public boolean contains(Object item) {
    return counterIndex(item) != -1;
  }

  @Override
  public int getCount(Object item) {
    int index = counterIndex(item);

    if (index == -1) {
      return 0;
    } else {
      return counters.get(index).getSecond();
    }
  }



  @Override
  public boolean equals(Object other) {

    if (!(other instanceof Multiset) || ((Multiset<?>) other).size() != size()) {
      return false;
    }

    for (Pair<E, Integer> counter : counters) {
      if (counter.getSecond() != ((Multiset<?>) other).getCount(counter.getFirst())) {
        return false;
      }
    }

    return true;
  }

  @Override
  public Iterator<E> iterator() {
    return new CountIterator();
  }

  private class CountIterator implements Iterator<E> {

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
      result = counters.get(index).getFirst();
      prevIndex = index;
      count++;

      // Move to the next pair if necessary...
      if (count >= counters.get(index).getSecond()) {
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

      int oldCount = counters.get(prevIndex).getSecond();

      if (oldCount == 1) {
        counters.remove(prevIndex);
        index--; // we need to move the index back since we just removed
                 // the previous element.
      } else {
        counters.get(prevIndex).setSecond(oldCount - 1);
      }

      size--;
      prevIndex = -1;
    }

  }

  // ------------------------------------------------------------
  // This remove method is not strictly necessary. It could be inherited from
  // AbstractCollection, which would use the iterator. This is much more efficient
  // since it doesn't require iterating over repeats.
  // ------------------------------------------------------------
  @Override
  public boolean remove(Object item) {
    int index = counterIndex(item);

    if (index == -1) {
      return false;
    } else if (counters.get(index).getSecond() == 1) {
      counters.remove(index);
    } else {
      int oldCount = counters.get(index).getSecond();
      counters.get(index).setSecond(oldCount - 1);
    }
    size--;

    return true;
  }


  @Override
  public int size() {
    return size;
  }

  @Override
  public String toString() {
    String result = "[";

    for (int i = 0; i < counters.size(); i++) {
      Pair<E, Integer> counter = counters.get(i);
      result += counter.getFirst().toString() + " x " + counter.getSecond();
      if (i < counters.size() - 1) {
        result += ", ";
      }
    }

    return result + "]";
  }



}
