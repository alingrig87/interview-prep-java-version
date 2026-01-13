# Day 78 - Binary Tree: Parcurgere Preorder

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


### Parcurgere Preorder

**Preorder** (Root-Left-Right): Vizitează root-ul, apoi subarborele stâng, apoi subarborele drept.

### Analogie din Viața Reală

Imaginează-ți că **explorezi un castel**:
- Intri în cameră (root)
- Explorezi toate camerele din stânga
- Apoi toate camerele din dreapta
- Rezultatul: explorare sistematică de sus în jos

### Algoritm Recursiv

```java
public static void preorder_recursiv(TreeNode root) {
    if (root == null) {
        return;
    }
    
    // Procesează root
    System.out.println("%d " + root.data);
    
    // Procesează subarborele stâng
    preorder_recursiv(root.left);
    
    // Procesează subarborele drept
    preorder_recursiv(root.right);
}
```

### Algoritm Iterativ (cu Stack)

```java
public static void preorder_iterativ(TreeNode root) {
    if (root == null) {
        return;
    }
    
    TreeNode stack[1000];
    int top = -1;
    
    top++;
    stack[top] = root;
    
    while (top >= 0) {
        TreeNode current = stack[top];
        top--;
        
        System.out.println("%d " + current.data);
        
        // Adaugă right primul (pentru a fi procesat ultimul)
        if (current.right != null) {
            top++;
            stack[top] = current.right;
        }
        
        // Adaugă left ultimul (pentru a fi procesat primul)
        if (current.left != null) {
            top++;
            stack[top] = current.left;
        }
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

Preorder: 1 -> 2 -> 4 -> 5 -> 3
```

### Complexitate

- **Timp**: O(n) - vizitează fiecare nod o dată
- **Spațiu Recursiv**: O(h) - unde h este înălțimea
- **Spațiu Iterativ**: O(h) - stack

### Exemple din Viața Reală

1. **Printare expresii**: Afișează expresii prefix
2. **Copiere structură**: Copiază structura de sus în jos
3. **Serializare**: Serializează arborele

## 🎯 Concepte Cheie

1. **Root-Left-Right**: Ordinea de vizitare
2. **Recursivitate**: Natural pentru tree-uri
3. **Stack pentru iterativ**: Simulează recursivitatea
4. **O(n) timp**: Parcurge toate nodurile

## 📝 Exemple Practice

```java
// Calculează suma tuturor nodurilor
public static int suma_preorder(TreeNode root) {
    if (root == null) {
        return 0;
    }
    
    return root.data + 
           suma_preorder(root.left) + 
           suma_preorder(root.right);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Creare și Inserare (Day 77)
- Concepte următoare: Binary Tree - Parcurgere Inorder (Day 79)

## 💻 Probleme LeetCode

- [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/)
