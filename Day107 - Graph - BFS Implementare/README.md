# Day 107 - Graph: BFS Implementare

## 📚 Teorie

### Implementare BFS

Implementează BFS folosind queue pentru explorare nivel cu nivel.

### Analogie din Viața Reală

Imaginează-ți că **organizezi o petrecere**:
- Invită prietenii tăi (nivelul 1)
- Ei invită prietenii lor (nivelul 2)
- Continuă nivel cu nivel
- Rezultatul: organizare sistematică

### Implementare de Bază

```java
public static void BFS(Graph graph, int start) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    
    rear++;
    queue[rear] = start;
    vizitat[start] = 1;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        System.out.println("%d " + current);
        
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
}
```

### BFS cu Level Order

```java
public static void BFS_level_order(Graph graph, int start) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    int nivel = 0;
    
    rear++;
    queue[rear] = start;
    vizitat[start] = 1;
    
    while (front <= rear) {
        int size_nivel = rear - front + 1;
        System.out.println("Nivel %d: " + nivel);
        
        for (int i = 0; i < size_nivel; i++) {
            int current = queue[front];
            front++;
            System.out.println("%d " + current);
            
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
        
        System.out.println("\n");
        nivel++;
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

### BFS Shortest Path

```java
public static int BFS_shortest_path(Graph graph, int start, int target) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    int* distanta = (int*)new Node());
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    
    for (int i = 0; i < graph.num_vertices; i++) {
        distanta[i] = -1;
    }
    
    rear++;
    queue[rear] = start;
    vizitat[start] = 1;
    distanta[start] = 0;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        
        if (current == target) {
            int result = distanta[current];
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            return result;
        }
        
        Node node = graph.adjacency_list[current];
        while (node != null) {
            if (!vizitat[node.dest]) {
                vizitat[node.dest] = 1;
                distanta[node.dest] = distanta[current] + 1;
                rear++;
                queue[rear] = node.dest;
            }
            node = node.next;
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return -1;  // Nu s-a găsit
}
```

### Complexitate

- **Timp**: O(V + E)
- **Spațiu**: O(V)

### Exemple din Viața Reală

1. **Shortest path**: Găsește cea mai scurtă cale
2. **Level order**: Organizare pe nivele
3. **Broadcast**: Transmitere la toți

## 🎯 Concepte Cheie

1. **Queue**: FIFO pentru ordine
2. **Level order**: Nivel cu nivel
3. **Shortest path**: Găsește cea mai scurtă cale
4. **O(V + E)**: Eficient

## 📝 Exemple Practice

```java
// BFS pentru toate componentele
public static void BFS_toate_componentele(Graph graph) {
    int* vizitat = (int*)calloc(graph.num_vertices, sizeof(int));
    
    for (int i = 0; i < graph.num_vertices; i++) {
        if (!vizitat[i]) {
            System.out.println("Componentă nouă: ");
            BFS(graph, i);
            System.out.println("\n");
        }
    }
    
    // Garbage collector eliberează automat;
}
```

## 🔗 Legături

- Concepte anterioare: Graph - BFS Introducere (Day 106)
- Concepte următoare: Graph - DFS vs BFS Comparație (Day 108)

## 💻 Probleme LeetCode

- [Word Ladder](https://leetcode.com/problems/word-ladder/)
- [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/)
