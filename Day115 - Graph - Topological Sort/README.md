# Day 115 - Graph: Topological Sort

## 📚 Teorie

### Topological Sort

**Topological Sort** ordonează nodurile unui directed acyclic graph (DAG) astfel încât toate muchiile să meargă de la noduri anterioare la noduri ulterioare.

### Analogie din Viața Reală

Imaginează-ți că **organizezi dependențe de proiecte**:
- Proiectul A trebuie să fie terminat înainte de B
- Proiectul B trebuie să fie terminat înainte de C
- Rezultatul: ordine corectă A → B → C

### Algoritm cu DFS

```java
public static void topological_sort_DFS_helper(Graph graph, int node,
                                  int* vizitat, int* stack, int* top) {
    vizitat[node] = 1;
    
    Node current = graph.adjacency_list[node];
    while (current != null) {
        if (!vizitat[current.dest]) {
            topological_sort_DFS_helper(graph, current.dest, vizitat, stack, top);
        }
        current = current.next;
    }
    
    // Adaugă nodul pe stack după ce toți dependenții sunt procesați
    (*top)++;
    stack[*top] = node;
}

public static void topological_sort_DFS(Graph graph, int* result) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* stack = (int*)new Node());
    int top = -1;
    
    for (int i = 0; i < graph.num_vertices; i++) {
        if (!vizitat[i]) {
            topological_sort_DFS_helper(graph, i, vizitat, stack, &top);
        }
    }
    
    // Inversează stack-ul pentru ordinea corectă
    int index = 0;
    while (top >= 0) {
        result[index++] = stack[top];
        top--;
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

### Algoritm cu Kahn (BFS)

```java
public static void topological_sort_Kahn(Graph graph, int* result) {
    int* in_degree = (int*)calloc(graph.num_vertices, sizeof(int));
    
    // Calculează in-degree pentru fiecare nod
    for (int i = 0; i < graph.num_vertices; i++) {
        Node current = graph.adjacency_list[i];
        while (current != null) {
            in_degree[current.dest]++;
            current = current.next;
        }
    }
    
    // Adaugă nodurile cu in-degree 0 în queue
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    
    for (int i = 0; i < graph.num_vertices; i++) {
        if (in_degree[i] == 0) {
            rear++;
            queue[rear] = i;
        }
    }
    
    int index = 0;
    while (front <= rear) {
        int current = queue[front];
        front++;
        result[index++] = current;
        
        // Reduce in-degree pentru vecini
        Node node = graph.adjacency_list[current];
        while (node != null) {
            in_degree[node.dest]--;
            if (in_degree[node.dest] == 0) {
                rear++;
                queue[rear] = node.dest;
            }
            node = node.next;
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

### Complexitate

- **Timp**: O(V + E)
- **Spațiu**: O(V)

### Exemple din Viața Reală

1. **Dependențe proiecte**: Ordine corectă
2. **Compilare**: Ordine de compilare
3. **Cursuri**: Prerequisite-uri
4. **Task scheduling**: Planificare task-uri

## 🎯 Concepte Cheie

1. **DAG**: Directed Acyclic Graph
2. **DFS**: Natural pentru topological sort
3. **Kahn**: BFS-based
4. **O(V + E)**: Eficient

## 📝 Exemple Practice

```java
// Verifică dacă există ciclu (nu poate face topological sort)
public static int are_ciclu_directed(Graph graph) {
    // Dacă topological sort nu poate procesa toate nodurile, există ciclu
    int* result = (int*)new Node());
    topological_sort_Kahn(graph, result);
    // Verifică dacă toate nodurile sunt în result
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Probleme Shortest Path (Day 114)
- Concepte următoare: Graph - Connected Components (Day 116)

## 💻 Probleme LeetCode

- [Course Schedule](https://leetcode.com/problems/course-schedule/)
- [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/)
