public class SinglyLinkedList {

    // One car of the train: a value plus a link to the next car
    private static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node head;   // first node
    private Node tail;   // last node (makes addLast O(1))
    private int size;

    public int size() { return size; }
    public boolean isEmpty() { return head == null; }

    public void addFirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;
        if (tail == null) tail = node;
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void insertAt(int index, int value) {
        if (index == 0) { addFirst(value); return; }
        Node prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }
        Node node = new Node(value);
        node.next = prev.next;
        prev.next = node;
        if (node.next == null) tail = node;
        size++;
    }

    public int removeFirst() {
        if (head == null) throw new RuntimeException("List is empty");
        int value = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return value;
    }

    public int removeLast() {
        if (head == null) throw new RuntimeException("List is empty");
        if (head == tail) return removeFirst();
        Node cur = head;
        while (cur.next != tail) {
            cur = cur.next;
        }
        int value = tail.data;
        cur.next = null;
        tail = cur;
        size--;
        return value;
    }

    public boolean remove(int value) {
        if (head == null) return false;
        if (head.data == value) { removeFirst(); return true; }
        Node prev = head;
        while (prev.next != null && prev.next.data != value) {
            prev = prev.next;
        }
        if (prev.next == null) return false;
        if (prev.next == tail) tail = prev;
        prev.next = prev.next.next;
        size--;
        return true;
    }

    public int indexOf(int value) {
        Node cur = head;
        int i = 0;
        while (cur != null) {
            if (cur.data == value) return i;
            cur = cur.next;
            i++;
        }
        return -1;
    }

    public void reverse() {
        Node prev = null, cur = head;
        tail = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    // Print: 3 -> 8 -> 5 -> null
    public void print() {
        for (Node cur = head; cur != null; cur = cur.next) {
            System.out.print(cur.data + " -> ");
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(3);
        list.addLast(8);
        list.addFirst(1);
        list.insertAt(2, 5);
        list.print();          // 1 -> 3 -> 5 -> 8 -> null
        list.reverse();
        list.print();          // 8 -> 5 -> 3 -> 1 -> null
    }
}
