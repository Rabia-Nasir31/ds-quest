public class LinkedStack {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }
    private Node top;     // the head of the linked list is the top
    private int size;

    public void push(int value) {            // O(1)
        Node node = new Node(value);
        node.next = top;
        top = node;
        size++;
    }

    public int pop() {                       // O(1)
        if (top == null) throw new RuntimeException("Stack underflow");
        int value = top.data;
        top = top.next;
        size--;
        return value;
    }

    public int peek() {                      // O(1)
        if (top == null) throw new RuntimeException("Stack is empty");
        return top.data;
    }

    public boolean isEmpty() { return top == null; }
    public int size() { return size; }
}
