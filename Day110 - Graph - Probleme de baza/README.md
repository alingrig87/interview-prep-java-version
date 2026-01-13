# Day 110 - Graph: Probleme de Bază

## 📚 Teorie

### Probleme de Bază cu Graphs

Rezolvă probleme fundamentale cu graphs folosind DFS și BFS.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici conceptele învățate
- Rezolvi probleme reale
- Optimizezi soluțiile
- Rezultatul: înțelegere profundă

### 1. Numără Noduri

Numără nodurile dintr-un graph.

```java
public static int numara_noduri(Graph graph) {
    return graph.num_vertices;
}
```

### 2. Numără Muchii

Numără muchiile dintr-un graph.

```java
public static int numara_muchii(Graph graph) {
    int count = 0;
    for (int i = 0; i < graph.num_vertices; i++) {
        Node current = graph.adjacency_list[i];
        while (current != null) {
            count++;
            current = current.next;
        }
    }
    return count / 2;  // Pentru undirected
}
```

### 3. Verifică Path

Verifică dacă există un path între două noduri.

```java
public static int exista_path(Graph graph, int start, int target) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    
    rear++;
    queue[rear] = start;
    vizitat[start] = 1;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        
        if (current == target) {
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            return 1;
        }
        
        Node node = graph.adjacency_list[current];
        while (node != null) {
            if (!vizitat[node.dest]) {
                vizitat[node.dest] = 1;
                rear++;
                queue[rear] = node.dest;
            }
            node = node.next;
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return 0;
}
```

### 4. Găsește Path

Găsește un path între două noduri.

```java
public static int gaseste_path(Graph graph, int start, int target, 
                 int* path, int* path_len) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* parent = (int*)new Node());
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    
    for (int i = 0; i < graph.num_vertices; i++) {
        parent[i] = -1;
    }
    
    rear++;
    queue[rear] = start;
    vizitat[start] = 1;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        
        if (current == target) {
            // Reconstruiește path-ul
            int node = target;
            *path_len = 0;
            while (node != -1) {
                path[*path_len] = node;
                (*path_len)++;
                node = parent[node];
            }
            
            // Inversează path-ul
            for (int i = 0; i < *path_len / 2; i++) {
                int temp = path[i];
                path[i] = path[*path_len - 1 - i];
                path[*path_len - 1 - i] = temp;
            }
            
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            return 1;
        }
        
        Node node = graph.adjacency_list[current];
        while (node != null) {
            if (!vizitat[node.dest]) {
                vizitat[node.dest] = 1;
                parent[node.dest] = current;
                rear++;
                queue[rear] = node.dest;
            }
            node = node.next;
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return 0;
}
```

### Complexitate

- **Numără noduri**: O(1)
- **Numără muchii**: O(V + E)
- **Verifică path**: O(V + E)
- **Găsește path**: O(V + E)

### Exemple din Viața Reală

1. **Numără elemente**: Numără noduri și muchii
2. **Verifică conexiune**: Verifică dacă există path
3. **Găsește cale**: Găsește path între noduri

## 🎯 Concepte Cheie

1. **DFS/BFS**: Pentru parcurgere
2. **Parent tracking**: Pentru path reconstruction
3. **O(V + E)**: Eficient
4. **Probleme fundamentale**: Baza pentru probleme complexe

## 📝 Exemple Practice

```java
// Găsește toate path-urile între două noduri
public static void gaseste_toate_path_urile(Graph graph, int start, int target,
                               int* vizitat, int* path, int path_len) {
    vizitat[start] = 1;
    path[path_len] = start;
    path_len++;
    
    if (start == target) {
        // Afișează path-ul
        for (int i = 0; i < path_len; i++) {
            System.out.println("%d " + path[i]);
        }
        System.out.println("\n");
    } else {
        Node node = graph.adjacency_list[start];
        while (node != null) {
            if (!vizitat[node.dest]) {
                gaseste_toate_path_urile(graph, node.dest, target, 
                                        vizitat, path, path_len);
            }
            node = node.next;
        }
    }
    
    vizitat[start] = 0;  // Backtrack
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Detectare Ciclu (Day 109)
- Concepte următoare: Graph - Shortest Path Concept (Day 111)

## 💻 Probleme LeetCode

- [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/)
- [All Paths From Source to Target](https://leetcode.com/problems/all-paths-from-source-to-target/)
