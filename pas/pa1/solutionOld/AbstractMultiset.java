import java.util.Collection;


/**
 * Abstract base class for concrete implementations of the Multiset interface.
 *
 * @author Nathan Sprague
 */
public abstract class AbstractMultiset<E> extends java.util.AbstractCollection<E>
    implements Multiset<E> {

  
  @Override
  public boolean add(E item) {
    add(item, 1);
    return true;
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
