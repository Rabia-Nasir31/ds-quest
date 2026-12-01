// Merge sort is THE way to sort a linked list: no random access needed
Node mergeSort(Node head) {
    if (head == null || head.next == null) return head;
    Node slow = head, fast = head.next;            // find the middle
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    Node right = slow.next;
    slow.next = null;                              // cut the list in two
    return merge(mergeSort(head), mergeSort(right));
}

Node merge(Node a, Node b) {
    Node dummy = new Node(0), tail = dummy;
    while (a != null && b != null) {
        if (a.data <= b.data) { tail.next = a; a = a.next; }
        else                  { tail.next = b; b = b.next; }
        tail = tail.next;
    }
    tail.next = (a != null) ? a : b;               // attach the leftovers
    return dummy.next;
}   // O(n log n) time, O(log n) stack space, no extra array
