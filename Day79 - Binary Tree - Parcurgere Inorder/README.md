# Day 79 - Binary Tree: Parcurgere Inorder

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Parcurgere Inorder

**Inorder** (Left-Root-Right): Vizitează subarborele stâng, apoi root-ul, apoi subarborele drept.

### Analogie din Viața Reală

Imaginează-ți că **citești o carte**:
- Citești pagina din stânga
- Apoi pagina din mijloc
- Apoi pagina din dreapta
- Rezultatul: citire în ordine naturală

### Algoritm Recursiv

```java
public static void inorder_recursiv(TreeNode root) {
    if (root == null) {
        return;
    }
    
    // Procesează subarborele stâng
    inorder_recursiv(root.left);
    
    // Procesează root
    System.out.println("%d " + root.data);
    
    // Procesează subarborele drept
    inorder_recursiv(root.right);
}
```

### Algoritm Iterativ (cu Stack)

```java
public static void inorder_iterativ(TreeNode root) {
    TreeNode stack[1000];
    int top = -1;
    TreeNode current = root;
    
    while (current != null || top >= 0) {
        // Mergi la cel mai din stânga nod
        while (current != null) {
            top++;
            stack[top] = current;
            current = current.left;
        }
        
        // Procesează nodul curent
        current = stack[top];
        top--;
        System.out.println("%d " + current.data);
        
        // Mergi la subarborele drept
        current = current.right;
    }
}
```

### Cum Funcționează

```
Tree:
    1
   / \
  2   3
 / \
4   5

Inorder: 4 -> 2 -> 5 -> 1 -> 3
```

### Complexitate

- **Timp**: O(n) - vizitează fiecare nod o dată
- **Spațiu Recursiv**: O(h)
- **Spațiu Iterativ**: O(h)

### Exemple din Viața Reală

1. **BST sortat**: Inorder dă elementele sortate
2. **Expresii infix**: Afișează expresii în forma obișnuită
3. **Printare sortată**: Afișează elementele sortate

## 🎯 Concepte Cheie

1. **Left-Root-Right**: Ordinea de vizitare
2. **BST sortat**: Inorder dă elementele sortate pentru BST
3. **Stack pentru iterativ**: Menține nodurile de procesat
4. **O(n) timp**: Parcurge toate nodurile

## 📝 Exemple Practice

```java
// Verifică dacă este BST (inorder trebuie să fie sortat)
public static int este_BST_inorder(TreeNode root, int* prev) {
    if (root == null) {
        return 1;
    }
    
    if (!este_BST_inorder(root.left, prev)) {
        return 0;
    }
    
    if (*prev != -1 && root.data <= *prev) {
        return 0;
    }
    
    *prev = root.data;
    
    return este_BST_inorder(root.right, prev);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Parcurgere Preorder (Day 78)
- Concepte următoare: Binary Tree - Parcurgere Postorder (Day 80)

## 💻 Probleme LeetCode

- [Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/)
- [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/)
