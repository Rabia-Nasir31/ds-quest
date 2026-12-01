public class LinkedQueue {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }
    private Node front;   // remove from here
    private Node rear;    // add here
    private int size;

    public void enqueue(int value) {         // O(1)
        Node node = new Node(value);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size++;
    }

    public int dequeue() {                   // O(1)
        if (front == null) throw new RuntimeException("Queue is empty");
        int value = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return value;
    }

    public int peek() {
        if (front == null) throw new RuntimeException("Queue is empty");
        return front.data;
    }
    public boolean isEmpty() { return front == null; }
}
