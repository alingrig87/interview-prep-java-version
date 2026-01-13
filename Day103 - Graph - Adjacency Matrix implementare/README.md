import java.util.ArrayList;
import java.util.Arrays;

# Day 103 - Graph: Adjacency Matrix Implementare

## 📚 Teorie

### Adjacency Matrix

Reprezentare a unui graph folosind o matrice 2D - matrix[i][j] = 1 dacă există muchie de la i la j.

### Analogie din Viața Reală

Imaginează-ți o **tabelă de conexiuni**:
- Fiecare rând și coloană reprezintă un nod
- Valoarea indică dacă există conexiune
- Rezultatul: verificare rapidă O(1)

### Implementare

```java
#include <stdlib.h>

class Graph {
    int num_vertices;
    int** adjacency_matrix;
};

// Creează un graph nou
Graph creare_graph(int num_vertices) {
    Graph graph = (Graph)new Node());
    graph.num_vertices = num_vertices;
    
    // Alocă matricea
    graph.adjacency_matrix = (int**)new Node());
    for (int i = 0; i < num_vertices; i++) {
        graph.adjacency_matrix[i] = (int*)calloc(num_vertices, sizeof(int));
    }
    
    return graph;
}

// Adaugă muchie (undirected)
public static void adauga_muchie(Graph graph, int src, int dest) {
    graph.adjacency_matrix[src][dest] = 1;
    graph.adjacency_matrix[dest][src] = 1;  // Pentru undirected
}

// Adaugă muchie directed
public static void adauga_muchie_directed(Graph graph, int src, int dest) {
    graph.adjacency_matrix[src][dest] = 1;
}

// Adaugă muchie weighted
public static void adauga_muchie_weighted(Graph graph, int src, int dest, int weight) {
    graph.adjacency_matrix[src][dest] = weight;
    graph.adjacency_matrix[dest][src] = weight;  // Pentru undirected
}

// Verifică dacă există muchie
public static int exista_muchie(Graph graph, int src, int dest) {
    return graph.adjacency_matrix[src][dest] != 0;
}
```

### Complexitate

- **Spațiu**: O(V²)
- **Adăugare muchie**: O(1)
- **Verificare muchie**: O(1)
- **Parcurgere vecini**: O(V)

### Exemple din Viața Reală

1. **Tabelă conexiuni**: Verificare rapidă
2. **Matrice distanțe**: Distanțe între orașe
3. **Tabelă dependențe**: Dependențe între proiecte

## 🎯 Concepte Cheie

1. **Matrice 2D**: Reprezentare simplă
2. **O(1) verificare**: Rapid pentru verificare muchie
3. **O(V²) spațiu**: Mai mult spațiu
4. **Bun pentru grafuri dense**: Multe muchii

## 📝 Exemple Practice

```java
// Afișează graph-ul
public static void afiseaza_graph(Graph graph) {
    System.out.println("   ");
    for (int i = 0; i < graph.num_vertices; i++) {
        System.out.println("%d " + i);
    }
    System.out.println("\n");
    
    for (int i = 0; i < graph.num_vertices; i++) {
        System.out.println("%d: " + i);
        for (int j = 0; j < graph.num_vertices; j++) {
            System.out.println("%d " + graph.adjacency_matrix[i][j]);
        }
        System.out.println("\n");
    }
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Adjacency List Implementare (Day 102)
- Concepte următoare: Graph - DFS Introducere (Day 104)

## 💻 Probleme LeetCode

- [Graph Representation](https://leetcode.com/tag/graph/)
