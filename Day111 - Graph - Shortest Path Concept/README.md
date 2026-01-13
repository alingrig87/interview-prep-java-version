# Day 111 - Graph: Shortest Path Concept

## 📚 Teorie

### Shortest Path în Graphs

Găsește cea mai scurtă cale între două noduri într-un graph.

### Analogie din Viața Reală

Imaginează-ți că **găsești cea mai scurtă rută**:
- Vrei să ajungi de la A la B
- Există multiple rute
- Cauți cea mai scurtă
- Rezultatul: drum optim

### Tipuri de Shortest Path

1. **Unweighted Graph**: BFS
2. **Weighted Graph (pozitive)**: Dijkstra
3. **Weighted Graph (negative)**: Bellman-Ford
4. **All pairs**: Floyd-Warshall

### BFS pentru Unweighted

- **Când**: Graph fără costuri
- **Cum**: BFS explorează nivel cu nivel
- **Rezultat**: Shortest path automat

### Dijkstra pentru Weighted

- **Când**: Graph cu costuri pozitive
- **Cum**: Greedy - alege mereu cel mai apropiat nod
- **Rezultat**: Shortest path cu costuri

### Concepte Cheie

- **Distance array**: Ține distanțele minime
- **Priority queue**: Pentru Dijkstra
- **Relaxation**: Actualizează distanțe
- **Path reconstruction**: Reconstruiește path-ul

### Exemple din Viața Reală

1. **Navigare GPS**: Găsește cea mai scurtă rută
2. **Retele**: Routing în rețele
3. **Logistică**: Optimizare rute
4. **Jocuri**: Pathfinding în jocuri

## 🎯 Concepte Cheie

1. **BFS**: Pentru unweighted
2. **Dijkstra**: Pentru weighted pozitive
3. **Distance tracking**: Ține distanțele
4. **Path reconstruction**: Reconstruiește calea

## 📝 Exemple Practice

```java
// Concept de bază pentru shortest path
public static void shortest_path_concept(Graph graph, int start, int* distanta) {
    // Inițializează distanțe
    for (int i = 0; i < graph.num_vertices; i++) {
        distanta[i] = INT_MAX;
    }
    distanta[start] = 0;
    
    // BFS sau Dijkstra pentru a calcula distanțe
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Probleme de Bază (Day 110)
- Concepte următoare: Graph - BFS Shortest Path Unweighted (Day 112)

## 💻 Probleme LeetCode

- [Shortest Path Tag](https://leetcode.com/tag/shortest-path/)
