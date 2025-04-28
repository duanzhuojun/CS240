package pas.huffman;

public abstract class HuffBaseNode implements Comparable<HuffBaseNode> {

  private int weight;

  public HuffBaseNode(int weight) {
    this.weight = weight;
  }

  public int getWeight() {
    return weight;
  }

  @Override
  public int compareTo(HuffBaseNode other) {
    if (getWeight() < other.getWeight()) {
      return -1;
    } else if (getWeight() == other.getWeight()) {
      return Byte.compare(this.getSmallestValue(), other.getSmallestValue());
    } else {
      return 1;
    }
  }

  protected abstract byte getSmallestValue();
}
