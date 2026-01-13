import java.util.ArrayList;
import java.util.Arrays;

# Day 194 - Probleme Interviu: Microsoft Style

## 📚 Teorie

### Probleme în Stilul Microsoft

Rezolvă probleme care reflectă stilul și dificultatea interviurilor de la Microsoft.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu Microsoft**:
- Primești probleme despre trees și linked lists
- Trebuie să gândești algoritmic
- Optimizezi soluțiile
- Rezultatul: succes la interviu

### 1. Reverse Linked List II

Inversează o porțiune dintr-o listă linked.

```java
ListNode reverse_between(ListNode head, int left, int right) {
    if (head == null || left == right) {
        return head;
    }
    
    struct ListNode dummy;
    dummy.next = head;
    ListNode prev = &dummy;
    
    for (int i = 1; i < left; i++) {
        prev = prev.next;
    }
    
    ListNode current = prev.next;
    for (int i = 0; i < right - left; i++) {
        ListNode next = current.next;
        current.next = next.next;
        next.next = prev.next;
        prev.next = next;
    }
    
    return dummy.next;
}
```

### 2. Copy List with Random Pointer

Clonează o listă linked cu pointer random.

```java
Node copy_random_list(Node head) {
    if (head == null) {
        return null;
    }
    
    // Creează copii între nodurile originale
    Node current = head;
    while (current != null) {
        Node copy = (Node)new Node());
        copy.val = current.val;
        copy.next = current.next;
        current.next = copy;
        current = copy.next;
    }
    
    // Setează random pointer-urile
    current = head;
    while (current != null) {
        if (current.random != null) {
            current.next->random = current.random->next;
        }
        current = current.next->next;
    }
    
    // Separă listele
    current = head;
    Node copy_head = head.next;
    while (current != null) {
        Node copy = current.next;
        current.next = copy.next;
        if (copy.next != null) {
            copy.next = copy.next->next;
        }
        current = current.next;
    }
    
    return copy_head;
}
```

### 3. Binary Tree Level Order Traversal

Parcurge un binary tree nivel cu nivel.

```java
int** level_order(TreeNode root, int* returnSize, int** returnColumnSizes) {
    if (root == null) {
        *returnSize = 0;
        return null;
    }
    
    TreeNode* queue = (TreeNode*)new Node());
    int front = 0, rear = -1;
    
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    *returnSize = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int level_size = rear - front + 1;
        result[*returnSize] = (int*)new Node());
        (*returnColumnSizes)[*returnSize] = level_size;
        
        for (int i = 0; i < level_size; i++) {
            TreeNode node = queue[front];
            front++;
            
            result[*returnSize][i] = node.val;
            
            if (node.left != null) {
                rear++;
                queue[rear] = node.left;
            }
            if (node.right != null) {
                rear++;
                queue[rear] = node.right;
            }
        }
        
        (*returnSize)++;
    }
    
    // Garbage collector eliberează automat;
    return result;
}
```

### 4. Validate Binary Search Tree

Verifică dacă un binary tree este un BST valid.

```java
public static int is_valid_bst_helper(TreeNode root, long min, long max) {
    if (root == null) {
        return 1;
    }
    
    if (root.val <= min || root.val >= max) {
        return 0;
    }
    
    return is_valid_bst_helper(root.left, min, root.val) &&
           is_valid_bst_helper(root.right, root.val, max);
}

public static int is_valid_bst(TreeNode root) {
    return is_valid_bst_helper(root, LONG_MIN, LONG_MAX);
}
```

### Complexitate

- **Reverse List II**: O(n) timp, O(1) spațiu
- **Copy Random List**: O(n) timp, O(1) spațiu extra
- **Level Order**: O(n) timp, O(n) spațiu
- **Validate BST**: O(n) timp, O(h) spațiu

### Exemple din Viața Reală

1. **Reverse list**: Manipulare liste
2. **Copy list**: Clonare structuri
3. **Level order**: Parcurgere trees
4. **Validate BST**: Validare structuri

## 🎯 Concepte Cheie

1. **Probleme Microsoft**: Stil și dificultate
2. **Trees și Lists**: Focus pe structuri
3. **O(n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Flatten Binary Tree to Linked List
public static void flatten_tree(TreeNode root) {
    if (root == null) {
        return;
    }
    
    flatten_tree(root.left);
    flatten_tree(root.right);
    
    TreeNode left = root.left;
    TreeNode right = root.right;
    
    root.left = null;
    root.right = left;
    
    TreeNode current = root;
    while (current.right != null) {
        current = current.right;
    }
    current.right = right;
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Interviu - Amazon Style (Day 193)
- Concepte următoare: Probleme Interviu - Apple Style (Day 195)

## 💻 Probleme LeetCode

- [Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)
- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
