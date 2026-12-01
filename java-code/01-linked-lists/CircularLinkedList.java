public class CircularLinkedList {
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }
    private Node tail;          // head is always tail.next

    public void addLast(int value) {       // O(1)
        Node node = new Node(value);
        if (tail == null) node.next = node;      // points to itself
        else { node.next = tail.next; tail.next = node; }
        tail = node;
    }

    public void addFirst(int value) {      // O(1): same, but tail stays
        Node node = new Node(value);
        if (tail == null) { node.next = node; tail = node; }
        else { node.next = tail.next; tail.next = node; }
    }

    public int removeFirst() {             // O(1)
        Node head = tail.next;
        if (head == tail) tail = null;
        else tail.next = head.next;
        return head.data;
    }

    public void rotate() {                 // O(1): next item becomes head
        if (tail != null) tail = tail.next;
    }

    public void printOnce() {              // do-while: start at head, stop when back
        if (tail == null) return;
        Node cur = tail.next;
        do {
            System.out.print(cur.data + " ");
            cur = cur.next;
        } while (cur != tail.next);
    }
}
