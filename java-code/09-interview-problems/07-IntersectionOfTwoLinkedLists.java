// Intersection of Two Linked Lists
Node getIntersection(Node a, Node b) {
    Node p = a, q = b;
    while (p != q) {
        p = (p == null) ? b : p.next;
        q = (q == null) ? a : q.next;
    }
    return p;
}
