public class ExampleStack {
    private int top;
    private int[] storage;
    private int capacity;

    public ExampleStack(int capacity) {
        this.capacity = capacity;
        storage = new int[capacity];
        top = -1;
    }

    public void Push(int item) {
        if (top == capacity - 1) {
            System.out.println("Stack full");
            return;
        }
        storage[++top] = item;
    }

    public int Peek() {
        if (IsEmpty()) {
            System.out.println("Empty stack");
            return -1;
        }
        return storage[top];
    }

    public int Pop() {
        if (IsEmpty()) {
            System.out.println("Empty stack");
            return -1;
        }
        return storage[top--];
    }

    private boolean IsEmpty() {
        return top == -1;
    }
}
