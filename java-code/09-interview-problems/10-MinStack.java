// Min Stack
class MinStack {
    private static class Node { int val, min; Node next;
        Node(int v, int m, Node n) { val = v; min = m; next = n; } }
    private Node top;

    public void push(int x) { top = new Node(x, top == null ? x : Math.min(x, top.min), top); }
    public void pop() { top = top.next; }
    public int top() { return top.val; }
    public int getMin() { return top.min; }
}
