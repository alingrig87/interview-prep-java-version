# Day 82 - Binary Tree: DFS vs BFS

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


### Comparație DFS vs BFS

Compară Depth-First Search (DFS) și Breadth-First Search (BFS) pentru binary trees.

### Analogie din Viața Reală

**DFS**: Explorezi un castel **adânc** - mergi cât mai departe posibil înainte de a reveni
**BFS**: Explorezi un castel **lățime** - explorezi toate camerele de la un nivel înainte de a trece la următorul

### DFS (Depth-First Search)

#### Caracteristici
- **Parcurgere adâncă**: Mergi cât mai departe posibil
- **Folosește Stack**: Recursivitate sau stack explicit
- **Tipuri**: Preorder, Inorder, Postorder
- **Spațiu**: O(h) - unde h este înălțimea

#### Avantaje
- ✅ Memorie eficientă O(h)
- ✅ Simplu de implementat (recursiv)
- ✅ Natural pentru tree-uri
- ✅ Bun pentru probleme de căutare adâncă

#### Dezavantaje
- ❌ Poate fi lent pentru tree-uri largi
- ❌ Nu găsește cel mai scurt drum direct

### BFS (Breadth-First Search)

#### Caracteristici
- **Parcurgere lățime**: Nivel cu nivel
- **Folosește Queue**: FIFO pentru ordine
- **Level order**: Parcurge nivel cu nivel
- **Spațiu**: O(w) - unde w este lățimea maximă

#### Avantaje
- ✅ Găsește cel mai scurt drum
- ✅ Explorează sistematic nivel cu nivel
- ✅ Bun pentru tree-uri largi
- ✅ Natural pentru level order

#### Dezavantaje
- ❌ Memorie O(w) - poate fi mare pentru tree-uri largi
- ❌ Mai complex de implementat

### Comparație

| Caracteristică | DFS | BFS |
|---------------|-----|-----|
| **Structură** | Stack | Queue |
| **Spațiu** | O(h) | O(w) |
| **Timp** | O(n) | O(n) |
| **Shortest path** | ❌ | ✅ |
| **Memorie** | Eficient | Poate fi mare |
| **Implementare** | Simplă (recursiv) | Mai complexă |

### Când să Folosești DFS

✅ **Folosește când**:
- Tree-uri adânci
- Memorie limitată
- Căutare adâncă
- Probleme recursive

### Când să Folosești BFS

✅ **Folosește când**:
- Tree-uri largi
- Cel mai scurt drum
- Level order necesar
- Tree-uri dezechilibrate

### Exemple din Viața Reală

1. **DFS**: Căutare în adâncime, backtracking
2. **BFS**: Căutare în lățime, shortest path
3. **Ambele**: Parcurgere completă a tree-ului

## 🎯 Concepte Cheie

1. **DFS adânc**: Mergi cât mai departe
2. **BFS lățime**: Nivel cu nivel
3. **Trade-off**: Memorie vs shortest path
4. **O(n) ambele**: Parcurg toate nodurile

## 📝 Exemple Practice

```java
// Compară implementările
public static void compara_DFS_BFS(TreeNode root) {
    System.out.println("DFS (Preorder): ");
    preorder_recursiv(root);
    System.out.println("\n");
    
    System.out.println("BFS (Level Order): ");
    level_order_BFS(root);
    System.out.println("\n");
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Level Order BFS (Day 81)
- Concepte următoare: Binary Tree - Înălțime și Adâncime (Day 83)

## 💻 Probleme LeetCode

- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
- [Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/)
