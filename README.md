# 🌳 Binary Search Tree (BST) Implementation

> A robust and elegant implementation of Binary Search Tree data structure with comprehensive functionality for creation, insertion, and searching operations.

---

## 📋 Overview

This project implements a **Binary Search Tree (BST)** - a fundamental data structure that enables efficient searching, insertion, and deletion of elements. Each node maintains a comparable key value that determines its position in the tree, ensuring left child values are smaller and right child values are larger than the parent node.

---

## 🎯 Key Features

### ✨ INode Interface
- Define a custom **Binary Node** structure
- Ensure keys are **Comparable** for proper ordering
- Support for generic type implementation
- Extensible for custom data types

### 🔧 Core Functionality
- **Create Binary Search Tree** - Initialize and build BST from scratch
- **Insert Nodes** - Add elements with automatic left/right placement
- **Search Operations** - Efficiently find elements using recursive traversal
- **Size Calculation** - Track total number of nodes in the tree

---

## 📖 Use Cases

### 🔹 UC 1: Create BST by Adding 56, then 30 & 70

**Objective:** Build a BST by inserting values in sequence  
**Description:** Create a binary tree structure with nodes containing comparable keys

**Requirements:**
- ✅ Use `INode` to create a custom Binary Node
- ✅ Implement key comparison to determine left/right placement
- ✅ First node (56) becomes the **root**
- ✅ Smaller value (30) places to the **left**
- ✅ Larger value (70) places to the **right**

**Tree Structure:**
```
        56
       /  \
      30   70
```

---

### 🔹 UC 2: Create Binary Tree from Figure

**Objective:** Verify the binary tree structure with multiple nodes  
**Description:** Build a complete binary search tree and validate all insertions

**Requirements:**
- ✅ Insert all nodes as per the provided binary tree diagram
- ✅ Use `size()` method to verify tree integrity
- ✅ Ensure all nodes are properly added
- ✅ Validate complete structure matches the figure

**Validation:**
- Count total nodes using the `size()` method
- Verify proper BST ordering (left < parent < right)

---

### 🔹 UC 3: Search Element (63) in Binary Tree

**Objective:** Implement efficient search functionality  
**Description:** Locate a specific value within the BST

**Requirements:**
- ✅ Implement `search()` method
- ✅ Use recursive traversal algorithm
- ✅ Search left subtree if target < current node
- ✅ Search right subtree if target > current node
- ✅ Return success when element is found

**Search Algorithm:**
```
1. Compare target with current node
2. If match found → return true
3. If target < node → search left subtree
4. If target > node → search right subtree
5. If no match → return false
```

---

## 🏗️ Project Structure

```
Binary_Search_Tree/
├── README.md                 # Project documentation
├── INode.java               # Node interface definition
├── BinaryNode.java          # Node implementation
├── BinaryTree.java          # BST implementation
├── BinarySearchTree.java    # Main BST operations
└── Test/                    # Test cases
```

---

## 💡 Implementation Highlights

| Feature | Description |
|---------|-------------|
| **Comparable Keys** | Nodes use comparable keys for automatic ordering |
| **Recursive Search** | Efficient O(log n) average search complexity |
| **Generic Types** | Support for any comparable data type |
| **Size Tracking** | Maintain accurate node count |
| **Clean API** | Simple and intuitive methods |

---

## 🚀 Getting Started

### Compilation
```bash
javac *.java
```

### Running Tests
```bash
java BinaryTree
```

### Example Usage
```java
BinaryTree tree = new BinaryTree();
tree.add(56);  // Root node
tree.add(30);  // Added to left
tree.add(70);  // Added to right

System.out.println("Tree Size: " + tree.size());      // Output: 3
System.out.println("Search 63: " + tree.search(63));  // Output: true/false
```

---

## 🎓 Learning Outcomes

✅ Understand **Binary Tree** fundamentals  
✅ Implement **BST insertion** logic  
✅ Master **recursive search** algorithms  
✅ Practice **comparable interface** usage  
✅ Develop **tree traversal** techniques  

---

## 📝 Notes

- **Comparable Interface:** Keys must extend `Comparable` to support ordering
- **Tree Balance:** This implementation supports unbalanced trees
- **Complexity:** 
  - Best Case: O(log n)
  - Worst Case: O(n) for skewed trees
- **Space Complexity:** O(n) for storing all nodes

---

## 🏆 Bridgelabz RFP

This project is part of the Bridgelabz curriculum for understanding fundamental data structures and algorithms.

---