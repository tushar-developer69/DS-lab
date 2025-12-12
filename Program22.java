class Program22 {

    // Node class for Binary Tree
    class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    Node root;

    // Insert nodes manually (Binary Tree - not BST)
    Node createNode(int data) {
        return new Node(data);
    }

    // Pre-order Traversal (Root → Left → Right)
    void preorder(Node node) {
        if (node == null)
            return;

        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // In-order Traversal (Left → Root → Right)
    void inorder(Node node) {
        if (node == null)
            return;

        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    // Post-order Traversal (Left → Right → Root)
    void postorder(Node node) {
        if (node == null)
            return;

        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // Main Method
    public static void main(String[] args) {

        Program22 tree = new Program22();

        // Creating a simple binary tree manually
        tree.root = tree.createNode(1);
        tree.root.left = tree.createNode(2);
        tree.root.right = tree.createNode(3);
        tree.root.left.left = tree.createNode(4);
        tree.root.left.right = tree.createNode(5);
        tree.root.right.left = tree.createNode(6);
        tree.root.right.right = tree.createNode(7);

        System.out.println("Pre-order Traversal:");
        tree.preorder(tree.root);

        System.out.println("\nIn-order Traversal:");
        tree.inorder(tree.root);

        System.out.println("\nPost-order Traversal:");
        tree.postorder(tree.root);
    }
}
