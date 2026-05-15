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
        if (current == null) return 0;
        return 1 + getSizeRecursive(current.left) + getSizeRecursive(current.right);
    }

    public boolean search(K key) {
        return searchRecursive(root, key);
    }

    private boolean searchRecursive(MyBinaryNode<K> current, K key) {
        if (current == null) {
            return false;
        }
        if (key.equals(current.key)) {
            return true;
        }

        int compareResult = key.compareTo(current.key);
        return searchRecursive((compareResult < 0 ? current.left : current.right), key);
    }

    public static void main(String[] args) {
        MyBinaryTree<Integer> binaryTree = new MyBinaryTree<>();

        int[] nodes = {56, 30, 70, 22, 40, 11, 3, 16, 60, 95, 65, 63, 67};
        for (int value : nodes) binaryTree.add(value);

        System.out.println("Total number of nodes (Size): " + binaryTree.getSize());

        int searchKey = 63;
        boolean isFound = binaryTree.search(searchKey);

        if (isFound) {
            System.out.println("Node " + searchKey + " found in the Binary Tree.");
        } else {
            System.out.println("Node " + searchKey + " NOT found in the Binary Tree.");
        }
        
        System.out.println("Search Result for 100: " + binaryTree.search(100));
    }
}