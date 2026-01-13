# Day 77 - Binary Tree: Creare și Inserare

## 📚 Teorie

### Creare și Inserare în Binary Tree

Învață cum să creezi și să inserezi noduri într-un binary tree.

### Analogie din Viața Reală

Imaginează-ți că **construiești un arbore genealogic**:
- Adaugi persoane una câte una
- Fiecare persoană are locul ei în ierarhie
- Poți adăuga la stânga sau la dreapta
- Rezultatul: arbore complet și organizat

### Creare Nod

```java
TreeNode creare_nod(int data) {
    TreeNode nod = (TreeNode)new Node());
    nod.data = data;
    nod.left = null;
    nod.right = null;
    return nod;
}
```

### Inserare Level Order

```java
TreeNode inserare_level_order(int[] arr, int n) {
    if (n == 0) return null;
    
    TreeNode root = creare_nod(arr[0]);
    TreeNode queue[1000];
    int front = 0, rear = -1;
    
    rear++;
    queue[rear] = root;
    int index = 1;
    
    while (front <= rear && index < n) {
        TreeNode current = queue[front];
        front++;
        
        // Adaugă copil stâng
        if (index < n) {
            current.left = creare_nod(arr[index++]);
            rear++;
            queue[rear] = current.left;
        }
        
        // Adaugă copil drept
        if (index < n) {
            current.right = creare_nod(arr[index++]);
            rear++;
            queue[rear] = current.right;
        }
    }
    
    return root;
}
```

### Inserare Recursivă (Simplă)

```java
TreeNode inserare_recursiv(TreeNode root, int data) {
    if (root == null) {
        return creare_nod(data);
    }
    
    // Inserare simplă (nu respectă BST)
    if (root.left == null) {
        root.left = creare_nod(data);
    } else if (root.right == null) {
        root.right = creare_nod(data);
    } else {
        // Ambele copii există, inserează recursiv
        if (rand() % 2 == 0) {
            root.left = inserare_recursiv(root.left, data);
        } else {
            root.right = inserare_recursiv(root.right, data);
        }
    }
    
    return root;
}
```

### Complexitate

- **Creare nod**: O(1)
- **Inserare level order**: O(n) timp, O(n) spațiu
- **Inserare recursivă**: O(n) timp, O(h) spațiu

### Exemple din Viața Reală

1. **Construire arbore**: Creezi structura pas cu pas
2. **Adăugare noduri**: Adaugi elemente în ierarhie
3. **Organizare date**: Structurezi datele ierarhic

## 🎯 Concepte Cheie

1. **Creare nod**: Alocare memorie și inițializare
2. **Level order**: Inserare nivel cu nivel
3. **Recursivitate**: Inserare naturală recursivă
4. **Queue pentru BFS**: Folosește queue pentru level order

## 📝 Exemple Practice

```java
// Creează un binary tree complet din array
TreeNode creare_din_array(int[] arr, int n, int index) {
    if (index >= n || arr[index] == -1) {
        return null;  // -1 indică null
    }
    
    TreeNode root = creare_nod(arr[index]);
    root.left = creare_din_array(arr, n, 2 * index + 1);
    root.right = creare_din_array(arr, n, 2 * index + 2);
    
    return root;
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Introducere Structură (Day 76)
- Concepte următoare: Binary Tree - Parcurgere Preorder (Day 78)

## 💻 Probleme LeetCode

- [Construct Binary Tree from Array](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/)
