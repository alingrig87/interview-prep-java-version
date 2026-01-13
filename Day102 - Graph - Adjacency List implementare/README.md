import java.util.ArrayList;
import java.util.Arrays;

# Day 102 - Graph: Adjacency List Implementare

## 📚 Teorie

### Adjacency List

Reprezentare a unui graph folosind liste de adiacență - fiecare nod are o listă cu vecinii săi.

### Analogie din Viața Reală

Imaginează-ți o **agendă de contacte**:
- Fiecare persoană are o listă de prieteni
- Poți vedea rapid cine sunt prietenii
- Rezultatul: structură eficientă pentru grafuri rare

### Implementare

```java
#include <stdlib.h>

class Node {
    int dest;
    Node next;
};

class Graph {
    int num_vertices;
    Node* adjacency_list;
};

// Creează un graph nou
Graph creare_graph(int num_vertices) {
    Graph graph = (Graph)new Node());
    graph.num_vertices = num_vertices;
    graph.adjacency_list = (Node*)new Node());
    
    for (int i = 0; i < num_vertices; i++) {
        graph.adjacency_list[i] = null;
    }
    
    return graph;
}

// Adaugă muchie (undirected)
public static void adauga_muchie(Graph graph, int src, int dest) {
    // Adaugă de la src la dest
    Node nod_nou = (Node)new Node());
    nod_nou.dest = dest;
    nod_nou.next = graph.adjacency_list[src];
    graph.adjacency_list[src] = nod_nou;
    
    // Adaugă de la dest la src (pentru undirected)
    nod_nou = (Node)new Node());
    nod_nou.dest = src;
    nod_nou.next = graph.adjacency_list[dest];
    graph.adjacency_list[dest] = nod_nou;
}

// Adaugă muchie directed
public static void adauga_muchie_directed(Graph graph, int src, int dest) {
    Node nod_nou = (Node)new Node());
    nod_nou.dest = dest;
    nod_nou.next = graph.adjacency_list[src];
    graph.adjacency_list[src] = nod_nou;
}
```

### Complexitate

- **Spațiu**: O(V + E)
- **Adăugare muchie**: O(1)
- **Verificare muchie**: O(V)
- **Parcurgere vecini**: O(degree)

### Exemple din Viața Reală

1. **Rețea socială**: Lista de prieteni
2. **Dependențe**: Lista de dependențe
3. **Rute**: Lista de destinații

## 🎯 Concepte Cheie

1. **Listă de liste**: Fiecare nod are o listă
2. **Eficient spațiu**: O(V + E)
3. **Rapid pentru grafuri rare**: Puține muchii
4. **Implementare simplă**: Linked lists

## 📝 Exemple Practice

```java
// Afișează graph-ul
public static void afiseaza_graph(Graph graph) {
    for (int i = 0; i < graph.num_vertices; i++) {
        System.out.println("Nod %d: " + i);
        Node current = graph.adjacency_list[i];
        while (current != null) {
            System.out.println("%d " + current.dest);
            current = current.next;
        }
        System.out.println("\n");
    }
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Introducere Reprezentări (Day 101)
- Concepte următoare: Graph - Adjacency Matrix Implementare (Day 103)

## 💻 Probleme LeetCode

- [Graph Representation](https://leetcode.com/tag/graph/)
