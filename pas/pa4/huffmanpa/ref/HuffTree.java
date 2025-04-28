package pas.huffman;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.PriorityQueue;

public class HuffTree {

  private HuffBaseNode root;
  private HashMap<Byte, Integer> frequencies;
  private HashMap<Byte, BitSequence> codes; // Maps from bytes to their Huffman codes.

  public HuffTree(File inFile) throws IOException {
    frequencies = new HashMap<>();
    // Read file and calculate frequencies
    FileInputStream fis = new FileInputStream(inFile);
    int b;
    while ((b = fis.read()) != -1) {
      byte byteValue = (byte) b;
      frequencies.put(byteValue, frequencies.getOrDefault(byteValue, 0) + 1);
    }
    root = buildTree(frequencies);
    codes = new HashMap<>();
    generateCodes(root, new BitSequence());
    fis.close();
  }

  public HuffTree(HashMap<Byte, Integer> frequencies) {
    this.frequencies = frequencies;
    root = buildTree(frequencies);
    codes = new HashMap<>();
    generateCodes(root, new BitSequence());
  }

  public BitSequence encode(File inFile) {
    BitSequence result = new BitSequence();
    try (FileInputStream fis = new FileInputStream(inFile)) {
      int b;
      while ((b = fis.read()) != -1) {
        byte byteValue = (byte) b;
        result.appendBits(codes.get(byteValue));
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
    return result;
  }

  public void decode(BitSequence encoding, File outFile) {
    try (FileOutputStream fos = new FileOutputStream(outFile)) {
      HuffBaseNode currentNode = root;
      for (int i = 0; i < encoding.length(); i++) {
        if (encoding.getBit(i) == 0) {
          currentNode = ((HuffInternalNode) currentNode).getLeft();
        } else {
          currentNode = ((HuffInternalNode) currentNode).getRight();
        }

        if (currentNode instanceof HuffLeafNode) {
          fos.write(((HuffLeafNode) currentNode).getSymbol());
          currentNode = root;
        }
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public HashMap<Byte, Integer> getFrequencies() {
    return frequencies;
  }

  private void generateCodes(HuffBaseNode node, BitSequence prefix) {
    if (node instanceof HuffLeafNode) {
      HuffLeafNode leaf = (HuffLeafNode) node;
      codes.put(leaf.getSymbol(), new BitSequence(prefix));
    } else if (node instanceof HuffInternalNode) {
      HuffInternalNode internal = (HuffInternalNode) node;

      BitSequence leftCode = new BitSequence(prefix);
      leftCode.appendBit(0);
      generateCodes(internal.getLeft(), leftCode);

      BitSequence rightCode = new BitSequence(prefix);
      rightCode.appendBit(1);
      generateCodes(internal.getRight(), rightCode);
    }
  }

  private HuffBaseNode buildTree(HashMap<Byte, Integer> frequencies) {
    HuffBaseNode tmp1, tmp2, tmp3 = null;

    PriorityQueue<HuffBaseNode> pq = new PriorityQueue<>();

    for (Byte symbol : frequencies.keySet()) {
      pq.add(new HuffLeafNode(symbol, frequencies.get(symbol)));
    }

    if (pq.size() == 1) { // Special case of only one character
      HuffBaseNode node = pq.poll();
      return new HuffInternalNode(node, null, node.getWeight());
    }

    while (pq.size() > 1) { // While two items left
      tmp1 = pq.poll();
      tmp2 = pq.poll();
      tmp3 = new HuffInternalNode(tmp1, tmp2, tmp1.getWeight() + tmp2.getWeight());
      pq.add(tmp3); // Return new tree to heap
    }

    return tmp3; // Return the tree
  }

}
