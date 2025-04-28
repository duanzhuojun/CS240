package pas.huffman;

public class HuffInternalNode extends HuffBaseNode {

  private HuffBaseNode left;
  private HuffBaseNode right;

  public HuffInternalNode(HuffBaseNode left, HuffBaseNode right, int weight) {
    super(weight);
    this.left = left;
    this.right = right;
  }

  public HuffBaseNode getLeft() {
    return left;
  }

  public HuffBaseNode getRight() {
    return right;
  }

  @Override
  protected byte getSmallestValue() {
    return (left.getSmallestValue() < right.getSmallestValue()) ? left.getSmallestValue() : right.getSmallestValue();
  }
}
