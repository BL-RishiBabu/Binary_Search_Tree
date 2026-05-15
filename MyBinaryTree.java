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

    public int getSize() {
        return this.getSizeRecursive(root);
    }

    private int getSizeRecursive(MyBinaryNode<K> current) {
        if (current == null) {
            return 0;
        }
        return 1 + getSizeRecursive(current.left) + getSizeRecursive(current.right);
    }

    public MyBinaryNode<K> getRoot() {
        return root;
    }

    public static void main(String[] args) {
        MyBinaryTree<Integer> binaryTree = new MyBinaryTree<>();

        binaryTree.add(56);
        binaryTree.add(30);
        binaryTree.add(70);
        binaryTree.add(22);
        binaryTree.add(40);
        binaryTree.add(11);
        binaryTree.add(3);
        binaryTree.add(16);
        binaryTree.add(60);
        binaryTree.add(95);
        binaryTree.add(65);
        binaryTree.add(63);
        binaryTree.add(67);

        int size = binaryTree.getSize();
        System.out.println("Binary Tree created with the provided figure nodes.");
        System.out.println("Total number of nodes (Size): " + size);
        
        if (size == 13) {
            System.out.println("Verification Successful: All 13 nodes are present.");
        } else {
            System.out.println("Verification Failed: Expected 13 nodes.");
        }
    }
}