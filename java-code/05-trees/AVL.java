int height(Node n) { return n == null ? 0 : n.height; }
int balance(Node n) { return height(n.left) - height(n.right); }

Node rotateRight(Node y) {
    Node x = y.left;
    y.left = x.right;
    x.right = y;
    y.height = 1 + Math.max(height(y.left), height(y.right));
    x.height = 1 + Math.max(height(x.left), height(x.right));
    return x;                                   // new subtree root
}
// rotateLeft is the mirror image

Node insert(Node node, int key) {
    if (node == null) return new Node(key);
    if (key < node.key) node.left = insert(node.left, key);
    else if (key > node.key) node.right = insert(node.right, key);
    else return node;
    node.height = 1 + Math.max(height(node.left), height(node.right));
    int b = balance(node);
    if (b > 1 && key < node.left.key) return rotateRight(node);             // LL
    if (b < -1 && key > node.right.key) return rotateLeft(node);            // RR
    if (b > 1) { node.left = rotateLeft(node.left); return rotateRight(node); }   // LR
    if (b < -1) { node.right = rotateRight(node.right); return rotateLeft(node); } // RL
    return node;
}
