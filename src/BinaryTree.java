public class BinaryTree {
    Node root;

    public void insertRecord(int key) {
        root = insert(root, key);
    }

    private Node insert(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }

        if (key < root.key) {
            root.left = insert(root.left, key);
        } else if (key > root.key) {
            root.right = insert(root.right, key);
        }
        return root;
    }

    public void printInOrder() {
        print(root);
    }

    private void print(Node root) {
        //Left → Root → Right
        // This order is called In-Order Traversal.

        //      4
        //     / \
        //    2   6
        //   / \ / \
        //  1  3 5  7
        if (root != null) {
            print(root.left);
            System.out.print(root.key + " ");
            print(root.right);
        }
    }
}