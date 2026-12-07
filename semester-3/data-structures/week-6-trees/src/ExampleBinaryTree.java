public class ExampleBinaryTree {
    private int[] storage;

    public ExampleBinaryTree(int capacity) {
        storage = new int[capacity];
    }

    public void Insert(int parent, int data, char pos) {
        int indexMaker;
        if (pos == 'L') {
            indexMaker = parent * 2 + 1;
            storage[indexMaker] = data;
        } else if (pos == 'R') {
            indexMaker = parent * 2 + 2;
            storage[indexMaker] = data;
        } else {
            System.out.println("invalid");
        }
    }

    public void SetRoot(int data) {
        storage[0] = data;
    }

    public void Print() {
        for (int i = 0; i < storage.length; i++) {
            System.out.println(storage[i] + " ");
        }
    }

}
