# Day 81 - Binary Tree: Level Order BFS

## 📚 Teorie

### Level Order Traversal (BFS)

Parcurge arborele nivel cu nivel, de la sus în jos, folosind BFS.

### Analogie din Viața Reală

Imaginează-ți că **citești o carte pagină cu pagină**:
- Începi cu pagina 1 (nivelul 0)
- Apoi pagina 2 (nivelul 1)
- Continuă pagină cu pagină
- Rezultatul: citire sistematică nivel cu nivel

### Algoritm cu Queue

```java
public static void level_order_BFS(TreeNode root) {
    if (root == null) {
        return;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        TreeNode current = queue[front];
        front++;
        
        System.out.println("%d " + current.data);
        
        if (current.left != null) {
            rear++;
            queue[rear] = current.left;
        }
        
        if (current.right != null) {
            rear++;
            queue[rear] = current.right;
        }
    }
}
```

### Level Order cu Separare Niveluri

```java
public static void level_order_cu_niveluri(TreeNode root) {
    if (root == null) {
        return;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    int nivel = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        
        System.out.println("Nivel %d: " + nivel);
        
        for (int i = 0; i < size_nivel; i++) {
            TreeNode current = queue[front];
            front++;
            
            System.out.println("%d " + current.data);
            
            if (current.left != null) {
                rear++;
                queue[rear] = current.left;
            }
            
            if (current.right != null) {
                rear++;
                queue[rear] = current.right;
            }
        }
        
        System.out.println("\n");
        nivel++;
    }
}
```

### Complexitate

- **Timp**: O(n)
- **Spațiu**: O(w) - unde w este lățimea maximă

### Exemple din Viața Reală

1. **Printare ierarhie**: Afișează structura nivel cu nivel
2. **BFS**: Explorează în lățime
3. **Analiză niveluri**: Analizează fiecare nivel separat

## 🎯 Concepte Cheie

1. **Queue pentru BFS**: FIFO menține ordinea nivelurilor
2. **Nivel cu nivel**: Procesează sistematic
3. **O(n) timp**: Parcurge toate nodurile
4. **O(w) spațiu**: Lățimea maximă

## 📝 Exemple Practice

```java
// Găsește înălțimea folosind BFS
public static int inaltime_BFS(TreeNode root) {
    if (root == null) return 0;
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    int inaltime = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size = rear - front + 1;
        inaltime++;
        
        for (int i = 0; i < size; i++) {
            TreeNode current = queue[front];
            front++;
            
            if (current.left != null) {
                rear++;
                queue[rear] = current.left;
            }
            
            if (current.right != null) {
                rear++;
                queue[rear] = current.right;
            }
        }
    }
    
    return inaltime;
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Parcurgere Postorder (Day 80)
- Concepte următoare: Binary Tree - DFS vs BFS (Day 82)

## 💻 Probleme LeetCode

- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
