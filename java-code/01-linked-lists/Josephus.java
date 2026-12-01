// Josephus: n people in a circle, every k-th person leaves. Who survives?
int josephus(int n, int k) {
    Node tail = null;
    for (int i = 1; i <= n; i++) {           // build circle 1..n
        Node node = new Node(i);
        if (tail == null) node.next = node;
        else { node.next = tail.next; tail.next = node; }
        tail = node;
    }
    Node prev = tail;
    while (prev.next != prev) {              // more than one left
        for (int c = 1; c < k; c++) prev = prev.next;
        prev.next = prev.next.next;           // remove the k-th
    }
    return prev.data;
}   // O(n · k)
