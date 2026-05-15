class MyBinaryNode<K extends Comparable<K>> {
    K key;
    MyBinaryNode<K> left;
    MyBinaryNode<K> right;

    public MyBinaryNode(K key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }
}

public class MyBinaryTree<K extends Comparable<K>> {
    private MyBinaryNode<K> root;

    public void add(K key) {
        this.root = this.addRecursive(root, key);
    }

    private MyBinaryNode<K> addRecursive(MyBinaryNode<K> current, K key) {
        if (current == null) {
            return new MyBinaryNode<>(key);
        }
        
        int compareResult = key.compareTo(current.key);
        
        if (compareResult < 0) {
            current.left = addRecursive(current.left, key);
        } else if (compareResult > 0) {
            current.right = addRecursive(current.right, key);
        }
        
        return current;
    }

    public void printInOrder(MyBinaryNode<K> node) {
        if (node != null) {
            printInOrder(node.left);
            System.out.print(node.key + " ");
            printInOrder(node.right);
        }
    }

    public MyBinaryNode<K> getRoot() {
        return root;
    }

    public static void main(String[] args) {
        MyBinaryTree<Integer> binaryTree = new MyBinaryTree<>();

        binaryTree.add(56);
        binaryTree.add(30);
        binaryTree.add(70);

        System.out.println("BST Created successfully.");
        System.out.print("In-order traversal: ");
        binaryTree.printInOrder(binaryTree.getRoot());
    }
}