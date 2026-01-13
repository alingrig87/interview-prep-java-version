import java.util.ArrayList;
import java.util.Arrays;

# Day 101 - Graph: Introducere Reprezentări

## 📚 Teorie

### Ce este un Graph?

Un **Graph** este o structură de date formată din noduri (vertices) și muchii (edges) care le conectează.

### Analogie din Viața Reală

Imaginează-ți o **hartă a orașului**:
- Intersecțiile sunt nodurile
- Străzile sunt muchiile
- Poți ajunge de la orice intersecție la alta
- Rezultatul: rețea de conexiuni

### Terminologie

- **Vertex (Nod)**: Punct în graph
- **Edge (Muchie)**: Conexiune între două noduri
- **Directed Graph**: Muchii cu direcție (A → B)
- **Undirected Graph**: Muchii fără direcție (A ↔ B)
- **Weighted Graph**: Muchii cu costuri/ponderi
- **Unweighted Graph**: Muchii fără costuri

### Tipuri de Reprezentări

1. **Adjacency List**: Listă de adiacență
2. **Adjacency Matrix**: Matrice de adiacență
3. **Edge List**: Listă de muchii

### Avantaje și Dezavantaje

#### Adjacency List
- ✅ Eficient pentru grafuri rare (puține muchii)
- ✅ O(V + E) spațiu
- ❌ Verificare muchie: O(V)

#### Adjacency Matrix
- ✅ Verificare muchie: O(1)
- ✅ Simplu de implementat
- ❌ O(V²) spațiu
- ❌ Ineficient pentru grafuri rare

### Exemple din Viața Reală

1. **Rețea socială**: Prietenii sunt muchii
2. **Internet**: Router-urile sunt noduri
3. **Harta rutieră**: Orașele sunt noduri
4. **Dependențe**: Proiecte cu dependențe

## 🎯 Concepte Cheie

1. **Noduri și Muchii**: Componentele de bază
2. **Directed vs Undirected**: Cu sau fără direcție
3. **Weighted vs Unweighted**: Cu sau fără costuri
4. **Reprezentări**: List vs Matrix

## 📝 Exemple Practice

```java
// Structură pentru nod
class Node {
    int data;
    Node next;
};

// Graph cu adjacency list
class Graph {
    int num_vertices;
    Node* adjacency_list;
};
```

## 🔗 Legături

- Concepte anterioare: BST - Probleme Complexe (Day 100)
- Concepte următoare: Graph - Adjacency List Implementare (Day 102)

## 💻 Probleme LeetCode

- [Graph Tag](https://leetcode.com/tag/graph/)
