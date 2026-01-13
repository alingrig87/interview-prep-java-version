# Day 109 - Graph: Detectare Ciclu

## 📚 Teorie

### Detectare Ciclu în Graph

Detectează dacă un graph conține un ciclu (directed sau undirected).

### Analogie din Viața Reală

Imaginează-ți că **verifici dependențe circulare**:
- Proiectul A depinde de B
- Proiectul B depinde de A
- Rezultatul: dependență circulară (ciclu)

### Detectare Ciclu în Undirected Graph

```java
public static int DFS_detectare_ciclu_undirected(Graph graph, int start, 
                                   int* vizitat, int parent) {
    vizitat[start] = 1;
    
    Node node = graph.adjacency_list[start];
    while (node != null) {
        if (!vizitat[node.dest]) {
            if (DFS_detectare_ciclu_undirected(graph, node.dest, vizitat, start)) {
                return 1;
            }
        } else if (node.dest != parent) {
            return 1;  // Ciclu găsit
        }
        node = node.next;
    }
    
    return 0;
}

public static int are_ciclu_undirected(Graph graph) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    
    for (int i = 0; i < graph.num_vertices; i++) {
        if (!vizitat[i]) {
            if (DFS_detectare_ciclu_undirected(graph, i, vizitat, -1)) {
                // Garbage collector eliberează automat;
                return 1;
            }
        }
    }
    
    // Garbage collector eliberează automat;
    return 0;
}
```

### Detectare Ciclu în Directed Graph

```java
public static int DFS_detectare_ciclu_directed(Graph graph, int start, 
                                 int* vizitat, int* in_stack) {
    vizitat[start] = 1;
    in_stack[start] = 1;
    
    Node node = graph.adjacency_list[start];
    while (node != null) {
        if (!vizitat[node.dest]) {
            if (DFS_detectare_ciclu_directed(graph, node.dest, vizitat, in_stack)) {
                return 1;
            }
        } else if (in_stack[node.dest]) {
            return 1;  // Ciclu găsit
        }
        node = node.next;
    }
    
    in_stack[start] = 0;
    return 0;
}

public static int are_ciclu_directed(Graph graph) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* in_stack = (int*)calloc(graph.num_vertices, sizeof(int));
    
    for (int i = 0; i < graph.num_vertices; i++) {
        if (!vizitat[i]) {
            if (DFS_detectare_ciclu_directed(graph, i, vizitat, in_stack)) {
                // Garbage collector eliberează automat;
                // Garbage collector eliberează automat;
                return 1;
            }
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return 0;
}
```

### Complexitate

- **Timp**: O(V + E)
- **Spațiu**: O(V)

### Exemple din Viața Reală

1. **Dependențe circulare**: Proiecte cu dependențe
2. **Deadlock**: Blocare circulară
3. **Validare**: Verifică validitatea structurii

## 🎯 Concepte Cheie

1. **Parent tracking**: Pentru undirected
2. **In-stack tracking**: Pentru directed
3. **DFS**: Natural pentru detectare ciclu
4. **O(V + E)**: Eficient

## 📝 Exemple Practice

```java
// Găsește toate ciclurile
public static void gaseste_cicluri(Graph graph, int start, int* vizitat, 
                     int* path, int path_len) {
    vizitat[start] = 1;
    path[path_len] = start;
    path_len++;
    
    Node node = graph.adjacency_list[start];
    while (node != null) {
        if (!vizitat[node.dest]) {
            gaseste_cicluri(graph, node.dest, vizitat, path, path_len);
        } else {
            // Găsit ciclu - afișează path-ul
            for (int i = 0; i < path_len; i++) {
                if (path[i] == node.dest) {
                    System.out.println("Ciclu: ");
                    for (int j = i; j < path_len; j++) {
                        System.out.println("%d " + path[j]);
                    }
                    System.out.println("%d\n" + node.dest);
                    break;
                }
            }
        }
        node = node.next;
    }
    
    vizitat[start] = 0;  // Backtrack
}
```

## 🔗 Legături

- Concepte anterioare: Graph - DFS vs BFS Comparație (Day 108)
- Concepte următoare: Graph - Probleme de Bază (Day 110)

## 💻 Probleme LeetCode

- [Course Schedule](https://leetcode.com/problems/course-schedule/) - Detectare ciclu directed
- [Graph Valid Tree](https://leetcode.com/problems/graph-valid-tree/) - Detectare ciclu undirected
