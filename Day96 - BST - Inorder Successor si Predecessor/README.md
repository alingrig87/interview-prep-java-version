# Day 96 - BST: Inorder Successor și Predecessor

## 📚 Teorie

### Inorder Successor și Predecessor

**Successor**: Cel mai mic element mai mare decât nodul dat
**Predecessor**: Cel mai mare element mai mic decât nodul dat

### Analogie din Viața Reală

Imaginează-ți că **găsești următorul și anteriorul cuvânt din dicționar**:
- Successor: următorul cuvânt alfabetic
- Predecessor: anteriorul cuvânt alfabetic
- Rezultatul: navigare în structură sortată

### Inorder Successor

```java
BSTNode inorder_successor(BSTNode root, int target) {
    BSTNode successor = null;
    BSTNode current = root;
    
    while (current != null) {
        if (target < current.data) {
            successor = current;  // Potențial successor
            current = current.left;
        } else {
            current = current.right;
        }
    }
    
    return successor;
}
```

### Inorder Predecessor

```java
BSTNode inorder_predecessor(BSTNode root, int target) {
    BSTNode predecessor = null;
    BSTNode current = root;
    
    while (current != null) {
        if (target > current.data) {
            predecessor = current;  // Potențial predecessor
            current = current.right;
        } else {
            current = current.left;
        }
    }
    
    return predecessor;
}
```

### Successor când ai acces la nod

```java
BSTNode inorder_successor_nod(BSTNode nod) {
    if (nod == null) {
        return null;
    }
    
    // Dacă are copil drept, successor este minimul din subarborele drept
    if (nod.right != null) {
        return minim_BST(nod.right);
    }
    
    // Altfel, successor este primul părinte care are nodul în subarborele stâng
    BSTNode parent = nod.parent;  // Presupunem că avem parent pointer
    while (parent != null && nod == parent.right) {
        nod = parent;
        parent = parent.parent;
    }
    
    return parent;
}
```

### Complexitate

- **Timp**: O(h)
  - Best case: O(log n)
  - Worst case: O(n)
- **Spațiu**: O(1)

### Exemple din Viața Reală

1. **Successor**: Următorul element sortat
2. **Predecessor**: Anteriorul element sortat
3. **Navigare**: Parcurgere ordonată

## 🎯 Concepte Cheie

1. **Successor**: Cel mai mic element mai mare
2. **Predecessor**: Cel mai mare element mai mic
3. **O(h) timp**: Depinde de înălțime
4. **Navigare**: Parcurgere ordonată

## 📝 Exemple Practice

```java
// Găsește toate perechile successor-predecessor
public static void perechi_successor_predecessor(BSTNode root, int target) {
    BSTNode successor = inorder_successor(root, target);
    BSTNode predecessor = inorder_predecessor(root, target);
    
    if (successor != null) {
        System.out.println("Successor: %d\n" + successor.data);
    }
    
    if (predecessor != null) {
        System.out.println("Predecessor: %d\n" + predecessor.data);
    }
}
```

## 🔗 Legături

- Concepte anterioare: BST - Min și Max (Day 95)
- Concepte următoare: BST - Range Queries (Day 97)

## 💻 Probleme LeetCode

- [Inorder Successor in BST](https://leetcode.com/problems/inorder-successor-in-bst/)

