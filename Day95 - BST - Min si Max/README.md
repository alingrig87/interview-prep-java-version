# Day 95 - BST: Min și Max

## 📚 Teorie

### Găsire Min și Max în BST

Găsește elementul minim și maxim într-un BST.

### Analogie din Viața Reală

Imaginează-ți că **găsești primul și ultimul cuvânt din dicționar**:
- Primul cuvânt este cel mai mic (A)
- Ultimul cuvânt este cel mai mare (Z)
- Rezultatul: limitele structurii

### Găsire Minim

```java
BSTNode minim_BST(BSTNode root) {
    if (root == null) {
        return null;
    }
    
    // Minimul este cel mai din stânga nod
    while (root.left != null) {
        root = root.left;
    }
    
    return root;
}
```

### Găsire Maxim

```java
BSTNode maxim_BST(BSTNode root) {
    if (root == null) {
        return null;
    }
    
    // Maximul este cel mai din dreapta nod
    while (root.right != null) {
        root = root.right;
    }
    
    return root;
}
```

### Recursiv

```java
BSTNode minim_BST_recursiv(BSTNode root) {
    if (root == null || root.left == null) {
        return root;
    }
    
    return minim_BST_recursiv(root.left);
}

BSTNode maxim_BST_recursiv(BSTNode root) {
    if (root == null || root.right == null) {
        return root;
    }
    
    return maxim_BST_recursiv(root.right);
}
```

### Complexitate

- **Timp**: O(h)
  - Best case: O(log n)
  - Worst case: O(n)
- **Spațiu Iterativ**: O(1)
- **Spațiu Recursiv**: O(h)

### Exemple din Viața Reală

1. **Minim**: Primul element sortat
2. **Maxim**: Ultimul element sortat
3. **Limite**: Găsește limitele structurii

## 🎯 Concepte Cheie

1. **Minim**: Cel mai din stânga nod
2. **Maxim**: Cel mai din dreapta nod
3. **O(h) timp**: Depinde de înălțime
4. **Iterativ eficient**: O(1) spațiu

## 📝 Exemple Practice

```java
// Găsește valoarea minimă
public static int valoare_minima_BST(BSTNode root) {
    BSTNode min = minim_BST(root);
    return min != null ? min.data : INT_MIN;
}

// Găsește valoarea maximă
public static int valoare_maxima_BST(BSTNode root) {
    BSTNode max = maxim_BST(root);
    return max != null ? max.data : INT_MAX;
}
```

## 🔗 Legături

- Concepte anterioare: BST - Ștergere (Day 94)
- Concepte următoare: BST - Inorder Successor și Predecessor (Day 96)

## 💻 Probleme LeetCode

- [Minimum Absolute Difference in BST](https://leetcode.com/problems/minimum-absolute-difference-in-bst/)

