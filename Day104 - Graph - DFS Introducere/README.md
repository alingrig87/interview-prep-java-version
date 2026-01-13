# Day 104 - Graph: DFS Introducere

## 📚 Teorie

### Depth-First Search (DFS)

**DFS** explorează un graph mergând cât mai adânc posibil înainte de a reveni (backtracking).

### Analogie din Viața Reală

Imaginează-ți că **explorezi un labirint**:
- Mergi cât mai departe posibil
- Când nu mai poți merge, revii înapoi
- Explorezi toate căile posibile
- Rezultatul: explorare completă adâncă

### Cum Funcționează

1. **Start**: Începe de la un nod
2. **Explorează**: Mergi la primul vecin nevizitat
3. **Recursivitate**: Continuă recursiv
4. **Backtrack**: Revii când nu mai sunt vecini

### Algoritm

```
DFS(graph, start):
    1. Marchează start ca vizitat
    2. Procesează start
    3. Pentru fiecare vecin nevizitat:
        4. DFS(graph, vecin)
```

### Proprietăți

- **Completitudine**: Explorează toate nodurile accesibile
- **Spațiu**: O(V) pentru stivă
- **Timp**: O(V + E)
- **Backtracking**: Revine automat

### Exemple din Viața Reală

1. **Explorare labirint**: Găsește toate căile
2. **Căutare fișiere**: Explorează directoare
3. **Rezolvare puzzle**: Explorează toate posibilitățile
4. **Detectare cicluri**: Găsește cicluri în graph

## 🎯 Concepte Cheie

1. **Adâncime**: Mergi cât mai departe
2. **Backtracking**: Revii automat
3. **Recursivitate**: Natural pentru DFS
4. **O(V + E)**: Eficient

## 📝 Exemple Practice

```java
// DFS recursiv
public static void DFS_recursiv(Graph graph, int start, int* vizitat) {
    vizitat[start] = 1;
    System.out.println("%d " + start);
    
    Node current = graph.adjacency_list[start];
    while (current != null) {
        if (!vizitat[current.dest]) {
            DFS_recursiv(graph, current.dest, vizitat);
        }
        current = current.next;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Adjacency Matrix Implementare (Day 103)
- Concepte următoare: Graph - DFS Implementare (Day 105)

## 💻 Probleme LeetCode

- [Depth-First Search Tag](https://leetcode.com/tag/depth-first-search/)
