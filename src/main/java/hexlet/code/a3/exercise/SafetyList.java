package hexlet.code.a3.exercise;

public class SafetyList {
    private int counter = 0;
    private int size = 16;
    private int[] list = new int[size];

    public void add(Integer num) {
        synchronized (this) {
            if (counter >= size) {
                refactorList(size * 2);
            }
            list[counter] = num;
            counter =  counter + 1;
        }
    }

    public Integer get(int index) {
        return list[index];
    }

    public int getSize() {
        return counter;
    }

    private void refactorList(int newSize) {
        synchronized (this) {
            int[] newList = new int[newSize];
            System.arraycopy(list, 0, newList, 0, size);
            list = newList;
            size = newSize;
        }
    }
}
