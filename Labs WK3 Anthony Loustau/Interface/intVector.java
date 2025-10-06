package Interface;

import java.util.Arrays;

public class intVector implements intList {
    private int[] data;
    private int size;

    public intVector() {
        data = new int[20];
    }

    @Override
    public void add(int number) {
        if (size == data.length) {
            int newSize = data.length * 2;
            data = Arrays.copyOf(data, newSize);
        }
        data[size++] = number;
    }

    @Override
    public int get(int id) {
        if (id < 0 || id >= size) {
            throw new IndexOutOfBoundsException("Index " + id + " is out of bounds.");
        }
        return data[id];
    }
}
