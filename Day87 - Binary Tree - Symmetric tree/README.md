# Day 87 - Binary Tree: Symmetric Tree

## 📚 Teorie

### Symmetric Tree

Un tree este **symmetric** dacă este oglindit față de centru (left = right inversat).

### Analogie din Viața Reală

Imaginează-ți un **oglinzi**:
- Partea stângă este oglindirea părții drepte
- Totul este simetric față de centru
- Rezultatul: structură frumoasă și echilibrată

### Algoritm Recursiv

```java
public static int este_simetric_helper(TreeNode left, TreeNode right) {
    if (left == null && right == null) {
        return 1;  // Ambele null
    }
    
    if (left == null || right == null) {
        return 0;  // Unul null, altul nu
    }
    
    return (left.data == right.data) &&
           este_simetric_helper(left.left, right.right) &&
           este_simetric_helper(left.right, right.left);
}

public static int este_simetric(TreeNode root) {
    if (root == null) {
        return 1;
    }
    
    return este_simetric_helper(root.left, root.right);
}
```

### Algoritm Iterativ (BFS)

```java
public static int este_simetric_BFS(TreeNode root) {
    if (root == null) {
        return 1;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    
    rear++;
    queue[rear] = root.left;
    rear++;
    queue[rear] = root.right;
    
    while (front <= rear) {
        TreeNode left = queue[front];
        front++;
        TreeNode right = queue[front];
        front++;
        
        if (left == null && right == null) {
            continue;
        }
        
        if (left == null || right == null) {
            return 0;
        }
        
        if (left.data != right.data) {
            return 0;
        }
        
        // Adaugă în ordine simetrică
        rear++;
        queue[rear] = left.left;
        rear++;
        queue[rear] = right.right;
        rear++;
        queue[rear] = left.right;
        rear++;
        queue[rear] = right.left;
    }
    
    return 1;
}
```

### Complexitate

- **Timp**: O(n) - parcurge toate nodurile
- **Spațiu Recursiv**: O(h)
- **Spațiu BFS**: O(n)

### Exemple din Viața Reală

1. **Simetrie**: Verifică dacă structura este simetrică
2. **Oglindire**: Găsește structuri oglindite
3. **Echilibru**: Verifică echilibrul structurii

## 🎯 Concepte Cheie

1. **Comparare simetrică**: Left cu right inversat
2. **Recursivitate**: Verifică subarborii simetric
3. **O(n) timp**: Parcurge toate nodurile
4. **Elegant**: Soluție simplă și frumoasă

## 📝 Exemple Practice

```java
// Găsește toate nodurile care încalcă simetria
public static void noduri_asimetrice(TreeNode left, TreeNode right, 
                       int[] rezultat, int* count) {
    if (left == null && right == null) {
        return;
    }
    
    if (left == null || right == null || left.data != right.data) {
        if (left != null) rezultat[(*count)++] = left.data;
        if (right != null) rezultat[(*count)++] = right.data;
    }
    
    noduri_asimetrice(left.left, right.right, rezultat, count);
    noduri_asimetrice(left.right, right.left, rezultat, count);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Validare BST (Day 86)
- Concepte următoare: Binary Tree - Balanced Tree (Day 88)

## 💻 Probleme LeetCode

- [Symmetric Tree](https://leetcode.com/problems/symmetric-tree/)
