# Day 105 - Graph: DFS Implementare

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


### Implementare DFS

Implementează DFS atât recursiv cât și iterativ folosind stack.

### Analogie din Viața Reală

Imaginează-ți că **explorezi un castel**:
- **Recursiv**: Mergi automat în adâncime
- **Iterativ**: Ții o listă de camere de explorat
- Rezultatul: explorare completă

### Implementare Recursivă

```java
public static void DFS_recursiv(Graph graph, int start, int* vizitat) {
    vizitat[start] = 1;
    System.out.println("%d " + start);
    
    Node current = graph.adjacency_list[start];
    while (current != null) {
        if (!vizitat[current.dest]) {
            DFS_recursiv(graph, current.dest, vizitat);
        }
        current = current.next;
    }
}

public static void DFS_wrapper(Graph graph, int start) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    DFS_recursiv(graph, start, vizitat);
    // Garbage collector eliberează automat;
}
```

### Implementare Iterativă (cu Stack)

```java
public static void DFS_iterativ(Graph graph, int start) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* stack = (int*)new Node());
    int top = -1;
    
    top++;
    stack[top] = start;
    
    while (top >= 0) {
        int current = stack[top];
        top--;
        
        if (!vizitat[current]) {
            vizitat[current] = 1;
            System.out.println("%d " + current);
            
            // Adaugă vecinii pe stack
            Node node = graph.adjacency_list[current];
            while (node != null) {
                if (!vizitat[node.dest]) {
                    top++;
                    stack[top] = node.dest;
                }
                node = node.next;
            }
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

### DFS pentru Toate Componentele

```java
public static void DFS_toate_componentele(Graph graph) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    
    for (int i = 0; i < graph.num_vertices; i++) {
        if (!vizitat[i]) {
            System.out.println("Componentă nouă: ");
            DFS_recursiv(graph, i, vizitat);
            System.out.println("\n");
        }
    }
    
    // Garbage collector eliberează automat;
}
```

### Complexitate

- **Timp**: O(V + E)
- **Spațiu Recursiv**: O(V)
- **Spațiu Iterativ**: O(V)

### Exemple din Viața Reală

1. **Explorare completă**: Explorează tot graph-ul
2. **Componente conexe**: Găsește componente
3. **Căutare path**: Găsește un path între noduri

## 🎯 Concepte Cheie

1. **Recursiv**: Simplu și natural
2. **Iterativ**: Cu stack explicit
3. **Vizitat array**: Evită cicluri infinite
4. **O(V + E)**: Eficient

## 📝 Exemple Practice

```java
// DFS care returnează path
public static int DFS_path(Graph graph, int start, int target, 
             int* vizitat, int* path, int path_len) {
    vizitat[start] = 1;
    path[path_len] = start;
    path_len++;
    
    if (start == target) {
        return 1;  // Găsit
    }
    
    Node current = graph.adjacency_list[start];
    while (current != null) {
        if (!vizitat[current.dest]) {
            if (DFS_path(graph, current.dest, target, vizitat, path, path_len)) {
                return 1;
            }
        }
        current = current.next;
    }
    
    return 0;  // Nu s-a găsit
}
```

## 🔗 Legături

- Concepte anterioare: Graph - DFS Introducere (Day 104)
- Concepte următoare: Graph - BFS Introducere (Day 106)

## 💻 Probleme LeetCode

- [Number of Islands](https://leetcode.com/problems/number-of-islands/)
- [Clone Graph](https://leetcode.com/problems/clone-graph/)
