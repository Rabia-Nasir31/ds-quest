public class DoublyLinkedList {
    private static class Node {
        int data;
        Node prev, next;                 // links in BOTH directions
        Node(int data) { this.data = data; }
    }
    private Node head, tail;
    private int size;

    public void addFirst(int value) {           // O(1)
        Node node = new Node(value);
        node.next = head;
        if (head != null) head.prev = node;
        else tail = node;
        head = node;
        size++;
    }

    public void addLast(int value) {            // O(1)
        Node node = new Node(value);
        node.prev = tail;
        if (tail != null) tail.next = node;
        else head = node;
        tail = node;
        size++;
    }

    public void insertAfter(Node a, int value) { // O(1) once you hold a
        Node node = new Node(value);
        node.prev = a;
        node.next = a.next;
        a.next.prev = node;
        a.next = node;
        size++;
    }

    public int removeFirst() {                  // O(1)
        int value = head.data;
        head = head.next;
        if (head != null) head.prev = null;
        else tail = null;
        size--;
        return value;
    }

    public int removeLast() {                   // O(1), singly needs O(n)
        int value = tail.data;
        tail = tail.prev;
        if (tail != null) tail.next = null;
        else head = null;
        size--;
        return value;
    }

    public void printBackward() {               // only possible with prev
        for (Node cur = tail; cur != null; cur = cur.prev)
            System.out.print(cur.data + " ");
    }
}
