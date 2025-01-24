package labs.undobox;

/**
 * Run this to test the UndoBox class.
 */
public class Driver {
  public static void main(String[] args) {
    UndoBox box = new UndoBox("Hello");
    String item = box.getItem();
    System.out.println(item); // Expected: Hello
    box.setItem("World");
    System.out.println(box.getItem()); // Expected: World
    box.undo();
    System.out.println(box.getItem()); // Expected: Hello
  }
}
