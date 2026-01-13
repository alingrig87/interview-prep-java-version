# Day 113 - Graph: Dijkstra Teorie

## 📚 Teorie

### Algoritmul Dijkstra

Algoritm pentru găsirea shortest path într-un graph weighted cu costuri pozitive.

### Analogie din Viața Reală

Imaginează-ți că **găsești cea mai scurtă rută cu trafic**:
- Fiecare stradă are un timp diferit
- Alege mereu ruta cea mai rapidă disponibilă
- Continuă până ajungi la destinație
- Rezultatul: shortest path cu costuri

### Cum Funcționează

1. **Inițializare**: Distanța start = 0, restul = ∞
2. **Priority Queue**: Ține noduri sortate după distanță
3. **Relaxation**: Actualizează distanțe pentru vecini
4. **Greedy**: Alege mereu nodul cu distanța minimă
5. **Repetă**: Până când toate nodurile sunt procesate

### Algoritm

```
Dijkstra(graph, start):
    1. dist[start] = 0
    2. dist[all others] = ∞
    3. priority_queue = {start}
    4. while priority_queue nu este goală:
        5. u = nodul cu distanța minimă
        6. Elimină u din queue
        7. Pentru fiecare vecin v al lui u:
            8. new_dist = dist[u] + weight(u, v)
            9. if new_dist < dist[v]:
                10. dist[v] = new_dist
                11. Adaugă v în queue
```

### Proprietăți

- **Greedy**: Alege mereu optimul local
- **Funcționează**: Doar pentru costuri pozitive
- **Optimal**: Găsește shortest path
- **Timp**: O((V + E) log V) cu priority queue

### Exemple din Viața Reală

1. **GPS**: Găsește cea mai scurtă rută
2. **Retele**: Routing în rețele
3. **Logistică**: Optimizare rute
4. **Jocuri**: Pathfinding în jocuri

## 🎯 Concepte Cheie

1. **Greedy**: Alege mereu optimul local
2. **Priority queue**: Pentru eficiență
3. **Relaxation**: Actualizează distanțe
4. **O((V + E) log V)**: Eficient

## 📝 Exemple Practice

```java
// Concept Dijkstra (implementare completă în ziua următoare)
public static void dijkstra_concept(Graph graph, int start, int* distanta) {
    // Inițializează distanțe
    for (int i = 0; i < graph.num_vertices; i++) {
        distanta[i] = INT_MAX;
    }
    distanta[start] = 0;
    
    // Priority queue pentru noduri
    // Relaxation pentru vecini
    // Continuă până procesează toate nodurile
}
```

## 🔗 Legături

- Concepte anterioare: Graph - BFS Shortest Path Unweighted (Day 112)
- Concepte următoare: Graph - Probleme Shortest Path (Day 114)

## 💻 Probleme LeetCode

- [Network Delay Time](https://leetcode.com/problems/network-delay-time/)
- [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/)
