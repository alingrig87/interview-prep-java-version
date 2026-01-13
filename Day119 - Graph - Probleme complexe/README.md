# Day 119 - Graph: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Graphs

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Clone Graph

Clonează un graph complet.

```java
Node clone_graph_helper(Node node, Node* visited) {
    if (node == null) {
        return null;
    }
    
    if (visited[node.val] != null) {
        return visited[node.val];
    }
    
    Node clone = (Node)new Node());
    clone.val = node.val;
    clone.numNeighbors = node.numNeighbors;
    clone.neighbors = (Node*)new Node());
    
    visited[node.val] = clone;
    
    for (int i = 0; i < node.numNeighbors; i++) {
        clone.neighbors[i] = clone_graph_helper(node.neighbors[i], visited);
    }
    
    return clone;
}
```

### 2. Critical Connections

Găsește muchiile critice (bridge-uri) într-un graph.

```java
public static void critical_connections_helper(Graph graph, int node, int parent,
                                 int* disc, int* low, int* time,
                                 int** result, int* result_size) {
    disc[node] = *time;
    low[node] = *time;
    (*time)++;
    
    Node current = graph.adjacency_list[node];
    while (current != null) {
        if (current.dest == parent) {
            current = current.next;
            continue;
        }
        
        if (disc[current.dest] == -1) {
            critical_connections_helper(graph, current.dest, node,
                                       disc, low, time, result, result_size);
            low[node] = (low[node] < low[current.dest]) ? low[node] : low[current.dest];
            
            if (low[current.dest] > disc[node]) {
                // Bridge găsit
                result[*result_size][0] = node;
                result[*result_size][1] = current.dest;
                (*result_size)++;
            }
        } else {
            low[node] = (low[node] < disc[current.dest]) ? low[node] : disc[current.dest];
        }
        
        current = current.next;
    }
}
```

### 3. Network Delay Time

Găsește timpul minim pentru ca toate nodurile să primească semnalul.

```java
public static int network_delay_time(int** times, int timesSize, int n, int k) {
    // Dijkstra pentru a găsi shortest path de la k la toate nodurile
    // Returnează maximum dintre distanțe
}
```

### 4. Redundant Connection

Găsește prima muchie redundantă care creează ciclu.

```java
int* redundant_connection(int** edges, int edgesSize, int* edgesColSize) {
    // Union-Find pentru a detecta prima muchie care creează ciclu
}
```

### Complexitate

- **Clone Graph**: O(V + E)
- **Critical Connections**: O(V + E)
- **Network Delay**: O((V + E) log V)
- **Redundant Connection**: O(V)

### Exemple din Viața Reală

1. **Clone graph**: Copiază structură
2. **Critical connections**: Găsește puncte slabe
3. **Network delay**: Optimizează rețea
4. **Redundant connection**: Găsește redundanțe

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Optimizare**: Găsește soluții eficiente
3. **Cazuri speciale**: Gestionează edge cases
4. **Eficient**: O(V + E) sau O((V + E) log V)

## 📝 Exemple Practice

```java
// Găsește toate nodurile critice (articulation points)
public static void articulation_points(Graph graph, int* result, int* result_size) {
    // Folosește DFS cu disc și low pentru a găsi articulation points
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Path Problems (Day 118)
- Concepte următoare: Recapitulare Graph (Day 120)

## 💻 Probleme LeetCode

- [Clone Graph](https://leetcode.com/problems/clone-graph/)
- [Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/)
- [Network Delay Time](https://leetcode.com/problems/network-delay-time/)
