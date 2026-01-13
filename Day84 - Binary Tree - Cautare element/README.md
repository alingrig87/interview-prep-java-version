# Day 84 - Binary Tree: Căutare Element

## 📚 Teorie

### Căutare Element în Binary Tree

Caută un element într-un binary tree (nu BST, deci nu este sortat).

### Analogie din Viața Reală

Imaginează-ți că **cauți un obiect într-o casă**:
- Cauți în fiecare cameră
- Nu știi exact unde este
- Trebuie să verifici toate camerele
- Rezultatul: găsire sau confirmare că nu există

### Căutare Recursivă

```java
TreeNode cautare_recursiv(TreeNode root, int target) {
    if (root == null) {
        return null;
    }
    
    if (root.data == target) {
        return root;  // Găsit
    }
    
    // Caută în subarborele stâng
    TreeNode left = cautare_recursiv(root.left, target);
    if (left != null) {
        return left;
    }
    
    // Caută în subarborele drept
    return cautare_recursiv(root.right, target);
}
```

### Căutare Iterativă (BFS)

```java
TreeNode cautare_BFS(TreeNode root, int target) {
    if (root == null) {
        return null;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        TreeNode current = queue[front];
        front++;
        
        if (current.data == target) {
            return current;  // Găsit
        }
        
        if (current.left != null) {
            rear++;
            queue[rear] = current.left;
        }
        
        if (current.right != null) {
            rear++;
            queue[rear] = current.right;
        }
    }
    
    return null;  // Nu s-a găsit
}
```

### Căutare Iterativă (DFS)

```java
TreeNode cautare_DFS(TreeNode root, int target) {
    if (root == null) {
        return null;
    }
    
    TreeNode stack[1000];
    int top = -1;
    
    top++;
    stack[top] = root;
    
    while (top >= 0) {
        TreeNode current = stack[top];
        top--;
        
        if (current.data == target) {
            return current;  // Găsit
        }
        
        if (current.right != null) {
            top++;
            stack[top] = current.right;
        }
        
        if (current.left != null) {
            top++;
            stack[top] = current.left;
        }
    }
    
    return null;  // Nu s-a găsit
}
```

### Complexitate

- **Timp**: O(n) - în cel mai rău caz parcurge toate nodurile
- **Spațiu DFS**: O(h)
- **Spațiu BFS**: O(w)

### Exemple din Viața Reală

1. **Căutare obiect**: Găsește un obiect în structură
2. **Verificare existență**: Verifică dacă un element există
3. **Localizare**: Găsește poziția unui element

## 🎯 Concepte Cheie

1. **Parcurgere completă**: Poate trebui să parcurgi tot tree-ul
2. **DFS sau BFS**: Ambele funcționează
3. **O(n) worst case**: În cel mai rău caz
4. **Early return**: Oprește când găsește

## 📝 Exemple Practice

```java
// Verifică dacă un element există
public static int exista_element(TreeNode root, int target) {
    return cautare_recursiv(root, target) != null;
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Înălțime și Adâncime (Day 83)
- Concepte următoare: Binary Tree - Probleme de Bază (Day 85)

## 💻 Probleme LeetCode

- [Search in a Binary Tree](https://leetcode.com/problems/search-in-a-binary-tree/)
