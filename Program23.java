class Program23 {

    // Node class for BST
    class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
            left = right = null;
        }
    }

    Node root;

    // INSERT operation
    Node insert(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }

        if (key < root.key)
            root.left = insert(root.left, key);
        else if (key > root.key)
            root.right = insert(root.right, key);

        return root;
    }

    // SEARCH operation
    boolean search(Node root, int key) {
        if (root == null)
            return false;

        if (key == root.key)
            return true;
        else if (key < root.key)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    // Find minimum value node (helper for delete)
    Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    // DELETE operation
    Node delete(Node root, int key) {
        if (root == null)
            return root;

        if (key < root.key)
            root.left = delete(root.left, key);
        else if (key > root.key)
            root.right = delete(root.right, key);
        else {
            // Case 1: Node with only one child or no child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // Case 2: Node with two children
            Node temp = minValueNode(root.right);
            root.key = temp.key;
            root.right = delete(root.right, temp.key);
        }
        return root;
    }

    // INORDER Traversal (sorted output)
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Program23 bst = new Program23();

        // Insert sample nodes
        bst.root = bst.insert(bst.root, 50);
        bst.insert(bst.root, 30);
        bst.insert(bst.root, 20);
        bst.insert(bst.root, 40);
        bst.insert(bst.root, 70);
        bst.insert(bst.root, 60);
        bst.insert(bst.root, 80);

        System.out.println("Inorder Traversal (BST):");
        bst.inorder(bst.root);

        // Search
        System.out.println("\n\nSearching 40: " + bst.search(bst.root, 40));
        System.out.println("Searching 100: " + bst.search(bst.root, 100));

        // Delete a node
        System.out.println("\nDeleting 20...");
        bst.root = bst.delete(bst.root, 20);

        System.out.println("Inorder after deletion:");
        bst.inorder(bst.root);

        System.out.println("\nDeleting 30...");
        bst.root = bst.delete(bst.root, 30);

        System.out.println("Inorder after deletion:");
        bst.inorder(bst.root);

        System.out.println("\nDeleting 50...");
        bst.root = bst.delete(bst.root, 50);

        System.out.println("Inorder after deletion:");
        bst.inorder(bst.root);
    }
}
