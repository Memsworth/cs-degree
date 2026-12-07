public class ExampleCircularQueue {
    private int[] storage;
    private int rear;
    private int front;

    public ExampleCircularQueue(int capacity) {
        storage = new int[capacity];
        rear = front = 0;
    }

    public void Enqueue(int input) {
        if ((rear == storage.length - 1 && front == 0) || rear == front + 1) {
            System.out.println("full");
            return;
        }
        storage[rear++] = input;
    }

    public void Dequeue() {
        if (rear == 0) {
            System.out.println("empty");
            return;
        }

        for (var i = 0; i < rear - 1; i++) {
            storage[i] = storage[i + 1];
        }
        rear--;
    }
}
