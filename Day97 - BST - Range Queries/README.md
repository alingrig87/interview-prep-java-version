# Day 97 - BST: Range Queries

## 📚 Teorie

### Range Queries în BST

Găsește toate elementele dintr-un interval [min, max] într-un BST.

### Analogie din Viața Reală

Imaginează-ți că **cauți toate cuvintele între "apple" și "banana" în dicționar**:
- Găsești toate cuvintele din interval
- Rezultatul: lista sortată de elemente

### Algoritm Recursiv

```java
public static void range_query_BST(BSTNode root, int min, int max, int[] rezultat, int* count) {
    if (root == null) {
        return;
    }
    
    // Dacă min < root.data, caută în subarborele stâng
    if (min < root.data) {
        range_query_BST(root.left, min, max, rezultat, count);
    }
    
    // Dacă root.data este în interval, adaugă-l
    if (root.data >= min && root.data <= max) {
        rezultat[(*count)++] = root.data;
    }
    
    // Dacă max > root.data, caută în subarborele drept
    if (max > root.data) {
        range_query_BST(root.right, min, max, rezultat, count);
    }
}
```

### Algoritm Iterativ

```java
public static void range_query_BST_iterativ(BSTNode root, int min, int max, 
                               int[] rezultat, int* count) {
    BSTNode stack[1000];
    int top = -1;
    BSTNode current = root;
    
    while (current != null || top >= 0) {
        while (current != null) {
            top++;
            stack[top] = current;
            current = current.left;
        }
        
        current = stack[top];
        top--;
        
        if (current.data >= min && current.data <= max) {
            rezultat[(*count)++] = current.data;
        }
        
        if (current.data > max) {
            break;  // Toate elementele următoare sunt > max
        }
        
        current = current.right;
    }
}
```

### Complexitate

- **Timp**: O(n) worst case, O(k + log n) best case (k = numărul de elemente în interval)
- **Spațiu**: O(h)

### Exemple din Viața Reală

1. **Range query**: Găsește elemente din interval
2. **Filtrare**: Filtrează elemente
3. **Raportare**: Generează rapoarte

## 🎯 Concepte Cheie

1. **Interval**: [min, max]
2. **Pruning**: Oprește când nu mai sunt elemente în interval
3. **O(k + log n)**: Eficient pentru k mic
4. **Sortat**: Rezultatul este sortat

## 📝 Exemple Practice

```java
// Numără elementele din interval
public static int numara_range_BST(BSTNode root, int min, int max) {
    if (root == null) {
        return 0;
    }
    
    int count = 0;
    
    if (min < root.data) {
        count += numara_range_BST(root.left, min, max);
    }
    
    if (root.data >= min && root.data <= max) {
        count++;
    }
    
    if (max > root.data) {
        count += numara_range_BST(root.right, min, max);
    }
    
    return count;
}
```

## 🔗 Legături

- Concepte anterioare: BST - Inorder Successor și Predecessor (Day 96)
- Concepte următoare: BST - Kth Smallest/Largest (Day 98)

## 💻 Probleme LeetCode

- [Range Sum of BST](https://leetcode.com/problems/range-sum-of-bst/)

