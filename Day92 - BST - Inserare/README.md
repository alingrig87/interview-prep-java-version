# Day 92 - BST: Inserare

## 📚 Teorie

### Inserare în BST

Inserează un element nou în BST păstrând proprietățile BST.

### Analogie din Viața Reală

Imaginează-ți că **adăugi un cuvânt nou în dicționar**:
- Găsești locul corect (sortat)
- Inserezi la poziția potrivită
- Păstrezi ordinea alfabetică
- Rezultatul: dicționar actualizat și sortat

### Algoritm Recursiv

```java
BSTNode inserare_BST_recursiv(BSTNode root, int data) {
    if (root == null) {
        return creare_nod(data);
    }
    
    if (data < root.data) {
        root.left = inserare_BST_recursiv(root.left, data);
    } else if (data > root.data) {
        root.right = inserare_BST_recursiv(root.right, data);
    }
    // Dacă data == root.data, nu inserăm (sau inserăm, depinde de implementare)
    
    return root;
}
```

### Algoritm Iterativ

```java
BSTNode inserare_BST_iterativ(BSTNode root, int data) {
    BSTNode nod_nou = creare_nod(data);
    
    if (root == null) {
        return nod_nou;
    }
    
    BSTNode current = root;
    BSTNode parent = null;
    
    while (current != null) {
        parent = current;
        
        if (data < current.data) {
            current = current.left;
        } else if (data > current.data) {
            current = current.right;
        } else {
            // Duplicate, nu inserăm (sau inserăm, depinde)
            // Garbage collector eliberează automat;
            return root;
        }
    }
    
    // Inserează la locul potrivit
    if (data < parent.data) {
        parent.left = nod_nou;
    } else {
        parent.right = nod_nou;
    }
    
    return root;
}
```

### Complexitate

- **Timp**: O(h) - unde h este înălțimea
  - Best case: O(log n) - tree balanced
  - Worst case: O(n) - tree dezechilibrat
- **Spațiu Recursiv**: O(h)
- **Spațiu Iterativ**: O(1)

### Exemple din Viața Reală

1. **Adăugare cuvânt**: Adaugi în dicționar
2. **Inserare contact**: Adaugi în agendă
3. **Adăugare element**: Adaugi în structură sortată

## 🎯 Concepte Cheie

1. **Păstrează proprietatea**: BST rămâne valid
2. **Recursivitate**: Natural pentru tree-uri
3. **O(h) timp**: Depinde de înălțime
4. **Iterativ**: O(1) spațiu extra

## 📝 Exemple Practice

```java
// Inserează multiple elemente
BSTNode inserare_multiple(BSTNode root, int[] arr, int n) {
    for (int i = 0; i < n; i++) {
        root = inserare_BST_recursiv(root, arr[i]);
    }
    return root;
}
```

## 🔗 Legături

- Concepte anterioare: BST - Introducere și Proprietăți (Day 91)
- Concepte următoare: BST - Căutare (Day 93)

## 💻 Probleme LeetCode

- [Insert into a Binary Search Tree](https://leetcode.com/problems/insert-into-a-binary-search-tree/)

