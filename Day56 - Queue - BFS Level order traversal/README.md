# Day 56 - Queue: BFS Level Order Traversal

## 📚 Teorie

### Level Order Traversal

Parcurge un binary tree nivel cu nivel, de la sus în jos, folosind BFS.

### Analogie din Viața Reală

Imaginează-ți că **citești o carte pagină cu pagină**:
- Începi cu pagina 1 (nivelul 0 - root)
- Apoi pagina 2 (nivelul 1)
- Apoi pagina 3 (nivelul 2)
- Continuă pagină cu pagină
- Rezultatul: citire sistematică nivel cu nivel

### Structură Binary Tree

```java
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
};
```

### Level Order Traversal

```java
public static void level_order_traversal(TreeNode root) {
    if (root == null) {
        return;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    
    // Adaugă root-ul
    rear++;
    queue[rear] = root;
    
    System.out.println("Level Order: ");
    
    while (front <= rear) {
        TreeNode current = queue[front];
        front++;
        
        System.out.println("%d " + current.data);
        
        // Adaugă copiii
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
    
    rear++;
    queue[rear] = root;
    
    int nivel = 0;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        
        System.out.println("Nivel %d: " + nivel);
        
        // Procesează toate nodurile de la nivelul curent
        for (int i = 0; i < size_nivel; i++) {
            TreeNode current = queue[front];
            front++;
            
            System.out.println("%d " + current.data);
            
            // Adaugă copiii pentru următorul nivel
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

### Level Order cu Rezultat pe Niveluri

```java
public static void level_order_liste_niveluri(TreeNode root, int** rezultat, 
                                 int* returnSize, int** returnColumnSizes) {
    if (root == null) {
        *returnSize = 0;
        *returnColumnSizes = null;
        return;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    
    int** nivele = (int**)new Node());
    int* dimensiuni = (int*)new Node());
    int num_niveluri = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        int* nivel_curent = (int*)new Node());
        
        // Procesează nivelul curent
        for (int i = 0; i < size_nivel; i++) {
            TreeNode current = queue[front];
            front++;
            
            nivel_curent[i] = current.data;
            
            // Adaugă copiii
            if (current.left != null) {
                rear++;
                queue[rear] = current.left;
            }
            if (current.right != null) {
                rear++;
                queue[rear] = current.right;
            }
        }
        
        nivele[num_niveluri] = nivel_curent;
        dimensiuni[num_niveluri] = size_nivel;
        num_niveluri++;
    }
    
    *rezultat = nivele;
    *returnSize = num_niveluri;
    *returnColumnSizes = dimensiuni;
}
```

### Level Order Invers (de jos în sus)

```java
public static void level_order_invers(TreeNode root) {
    if (root == null) {
        return;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    int[] stack[1000];
    int[] stack_sizes;
    int stack_top = -1;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        int* nivel_curent = (int*)new Node());
        int index = 0;
        
        for (int i = 0; i < size_nivel; i++) {
            TreeNode current = queue[front];
            front++;
            
            nivel_curent[index++] = current.data;
            
            if (current.left != null) {
                rear++;
                queue[rear] = current.left;
            }
            if (current.right != null) {
                rear++;
                queue[rear] = current.right;
            }
        }
        
        // Pune nivelul în stack
        stack_top++;
        for (int i = 0; i < size_nivel; i++) {
            stack[stack_top][i] = nivel_curent[i];
        }
        stack_sizes[stack_top] = size_nivel;
    }
    
    // Afișează nivelurile invers
    System.out.println("Level Order Invers:\n");
    while (stack_top >= 0) {
        System.out.println("Nivel %d: " + stack_top);
        for (int i = 0; i < stack_sizes[stack_top]; i++) {
            System.out.println("%d " + stack[stack_top][i]);
        }
        System.out.println("\n");
        stack_top--;
    }
}
```

### Complexitate

- **Timp**: O(n) - unde n este numărul de noduri
- **Spațiu**: O(n) - pentru queue (cel mai rău caz: nivelul complet)

### Exemple din Viața Reală

1. **Organizare ierarhie**: Parcurge o ierarhie nivel cu nivel
2. **Printare structură**: Afișează structura nivel cu nivel
3. **Analiză niveluri**: Analizează fiecare nivel separat
4. **Breadth-first**: Explorează în lățime

### Aplicații

#### Găsește Lățimea Maximă

```java
public static int latime_maxima(TreeNode root) {
    if (root == null) {
        return 0;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    int max_latime = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        if (size_nivel > max_latime) {
            max_latime = size_nivel;
        }
        
        for (int i = 0; i < size_nivel; i++) {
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
    
    return max_latime;
}
```

## 🎯 Concepte Cheie

1. **Queue pentru BFS**: FIFO menține ordinea nivelurilor
2. **Separare niveluri**: Procesează un nivel complet înainte de următorul
3. **O(n) timp**: Parcurge fiecare nod o singură dată
4. **Level by level**: Sistematic și predictibil

## 📝 Exemple Practice

```java
// Găsește înălțimea arborelui folosind BFS
public static int inaltime_arbore_BFS(TreeNode root) {
    if (root == null) {
        return 0;
    }
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    int inaltime = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        inaltime++;
        
        for (int i = 0; i < size_nivel; i++) {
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

- Concepte anterioare: Queue - BFS Introducere (Day 55)
- Concepte următoare: Queue - Sliding Window cu Queue (Day 57)

## 💻 Probleme LeetCode

- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
- [Binary Tree Level Order Traversal II](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/)
- [Maximum Width of Binary Tree](https://leetcode.com/problems/maximum-width-of-binary-tree/)
