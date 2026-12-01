public class CircularQueue {
    private final int[] data;
    private int front = 0, rear = -1, size = 0;

    public CircularQueue(int capacity) { data = new int[capacity]; }

    public boolean enqueue(int x) {                  // O(1)
        if (size == data.length) return false;       // full
        rear = (rear + 1) % data.length;             // wrap around
        data[rear] = x;
        size++;
        return true;
    }

    public int dequeue() {                           // O(1)
        if (size == 0) throw new RuntimeException("empty");
        int x = data[front];
        front = (front + 1) % data.length;
        size--;
        return x;
    }

    public int peek() { return data[front]; }
    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == data.length; }
}
