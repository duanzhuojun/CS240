package pas.huffman;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MadZip {

  public static void zip(File inputFile, File outputFile) throws IOException {
    HuffTree tree = new HuffTree(inputFile);
    BitSequence encoding = tree.encode(inputFile);

    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(outputFile))) {
      oos.writeObject(new HuffmanSave(encoding, tree.getFrequencies()));
    }
  }

  public static void unzip(File inputFile, File outputFile) throws IOException, ClassNotFoundException {
    try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(inputFile))) {
      HuffmanSave save = (HuffmanSave) ois.readObject();
      HuffTree tree = new HuffTree(save.getFrequencies());
      BitSequence encoding = save.getEncoding();
      tree.decode(encoding, outputFile);
    }
  }
}
