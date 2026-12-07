import java.util.Scanner;

public class ArrayExample {
    private int[] storage;
    private Scanner sc;
    private int currentCount;

    public ArrayExample(int capacity) {
        storage = new int[capacity];
        sc = new Scanner(System.in);
        currentCount = 0;
    }

    public void Display() {
        if (currentCount == 0) {
            System.out.println("Empty");
        } else {
            var builder = new StringBuilder();
            for (int i = 0; i < currentCount; i++) {
                builder.append(storage[i]);
                if (i < currentCount - 1)
                    builder.append(',');
            }
            System.err.println(builder);
        }
    }

    public void Add(int input) {
        if (currentCount == storage.length) {
            System.out.println("Full");
            return;
        }
        storage[currentCount++] = input;
    }

    public int RemoveFirst() {
        if (currentCount == 0) {
            throw new ArrayIndexOutOfBoundsException("empty");
        }

        var item = storage[0];
        storage[0] = 0;

        // shift
        if (currentCount > 1) {
            for (int i = 1; i < currentCount; i++) {
                storage[i - 1] = storage[i];
                storage[i] = 0;
            }
        }
        currentCount--;
        return item;
    }

    public int RemoveLast() {
        if (currentCount == 0) {
            throw new ArrayIndexOutOfBoundsException("empty");
        }

        var item = storage[currentCount - 1];
        storage[currentCount - 1] = 0;
        currentCount--;
        return item;
    }

    public int RemoveAt(int index) {
        if (index >= currentCount || index < 0) {
            throw new ArrayIndexOutOfBoundsException("empty");
        }

        var item = storage[index];
        for (int i = index; i < currentCount - 1; i++) {
            storage[i] = storage[i + 1];
        }
        storage[currentCount - 1] = 0;
        currentCount--;
        return item;
    }
}
