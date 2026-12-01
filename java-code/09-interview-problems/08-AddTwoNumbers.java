// Add Two Numbers
Node addTwoNumbers(Node a, Node b) {
    Node dummy = new Node(0), tail = dummy;
    int carry = 0;
    while (a != null || b != null || carry != 0) {
        int sum = carry;
        if (a != null) { sum += a.data; a = a.next; }
        if (b != null) { sum += b.data; b = b.next; }
        tail.next = new Node(sum % 10);
        tail = tail.next;
        carry = sum / 10;
    }
    return dummy.next;
}
