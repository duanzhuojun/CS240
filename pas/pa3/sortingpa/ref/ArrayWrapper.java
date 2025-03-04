package pas.sorting;

public class ArrayWrapper <E>{
  private E[] data;
  private int counts;

    private int operations = 0;

    public ArrayWrapper(int length){
      data = (E[]) new Object[length];
      counts = 0;
    }

    public E get(int index){
      if (index < 0 || index >= length()) {
        return null;
      }

      return data[index];
    }

    public void set(int index, E value){
      if (index >= 0 && index < length()) {
        data[index] = value;
      }
    }

    public void swap(int indexA, int indexB){
      if (indexA < 0 || indexA >= length() || indexB < 0 || indexB >= length()) {
        return;
      }

      E temp = data[indexA];
      data[indexA] = data[indexB];
      data[indexB] = data[indexA];

    }


    public int length() {
      return data.length;
    }

    public int getOperationCount(){
      return counts;
    }

}
