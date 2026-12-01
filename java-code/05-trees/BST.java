import java.util.*;

public class BST {
    private static class Node {
        int key;
        Node left, right;          // two links instead of one
        Node(int key) { this.key = key; }
    }
    private Node root;

    public void insert(int key) { root = insert(root, key); }
    private Node insert(Node node, int key) {
        if (node == null) return new Node(key);
        if (key < node.key) node.left = insert(node.left, key);
        else if (key > node.key) node.right = insert(node.right, key);
        return node;                              // duplicates ignored
    }

    public boolean contains(int key) {           // O(h)
        Node cur = root;
        while (cur != null) {
            if (key == cur.key) return true;
            cur = key < cur.key ? cur.left : cur.right;
        }
        return false;
    }

    public void delete(int key) { root = delete(root, key); }
    private Node delete(Node node, int key) {
        if (node == null) return null;
        if (key < node.key) node.left = delete(node.left, key);
        else if (key > node.key) node.right = delete(node.right, key);
        else {
            if (node.left == null) return node.right;    // 0 or 1 child
            if (node.right == null) return node.left;
            Node succ = node.right;                      // 2 children:
            while (succ.left != null) succ = succ.left;  // smallest on the right
            node.key = succ.key;
            node.right = delete(node.right, succ.key);
        }
        return node;
    }

    // Depth-first traversals
    void inorder(Node n)   { if (n == null) return; inorder(n.left); visit(n); inorder(n.right); }
    void preorder(Node n)  { if (n == null) return; visit(n); preorder(n.left); preorder(n.right); }
    void postorder(Node n) { if (n == null) return; postorder(n.left); postorder(n.right); visit(n); }

    // Breadth-first (level order) uses a queue
    void levelOrder() {
        Queue<Node> q = new LinkedList<>();
        if (root != null) q.offer(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            visit(n);
            if (n.left != null) q.offer(n.left);
            if (n.right != null) q.offer(n.right);
        }
    }

    int height(Node n) { return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right)); }
    void visit(Node n) { System.out.print(n.key + " "); }
}
