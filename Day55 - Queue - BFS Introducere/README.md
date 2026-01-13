# Day 55 - Queue: BFS Introducere

## 📚 Teorie

### Ce este BFS?

**BFS** (Breadth-First Search) este un algoritm de parcurgere a grafurilor care explorează toate nodurile la același nivel înainte de a trece la următorul nivel.

### Analogie din Viața Reală

Imaginează-ți că **explorezi o casă pe etaje**:
- Începi de la intrare (nivelul 0)
- Explorezi toate camerele de la parter (nivelul 1)
- Apoi toate camerele de la primul etaj (nivelul 2)
- Continuă nivel cu nivel
- Rezultatul: explorare sistematică nivel cu nivel

### Caracteristici BFS

- **Folosește Queue**: FIFO pentru a menține ordinea
- **Nivel cu nivel**: Explorează toate nodurile la același nivel
- **Shortest path**: Găsește cel mai scurt drum în grafuri neponderate
- **Complet**: Explorează toate nodurile accesibile

### Algoritm BFS

```java
public static void BFS(int[] graph[MAX], int start, int n) {
    int visited[MAX] = {0};
    int queue[MAX];
    int front = 0, rear = -1;
    
    // Adaugă nodul de start
    rear++;
    queue[rear] = start;
    visited[start] = 1;
    
    System.out.println("BFS: ");
    
    while (front <= rear) {
        // Extrage nodul curent
        int current = queue[front];
        front++;
        System.out.println("%d " + current);
        
        // Adaugă vecinii nevizitați
        for (int i = 0; i < n; i++) {
            if (graph[current][i] == 1 && !visited[i]) {
                rear++;
                queue[rear] = i;
                visited[i] = 1;
            }
        }
    }
    
    System.out.println("\n");
}
```

### Cum Funcționează

```
Graful:
    0
   / \
  1   2
 / \   \
3   4   5

BFS începând de la 0:

Nivel 0: [0]
Nivel 1: [1, 2]  (vecinii lui 0)
Nivel 2: [3, 4, 5]  (vecinii lui 1 și 2)

Ordine: 0 -> 1 -> 2 -> 3 -> 4 -> 5
```

### BFS cu Distanțe

```java
public static void BFS_cu_distante(int[] graph[MAX], int start, int n, int[] distante) {
    int visited[MAX] = {0};
    int queue[MAX];
    int front = 0, rear = -1;
    
    // Inițializează distanțele
    for (int i = 0; i < n; i++) {
        distante[i] = -1;  // -1 = inaccesibil
    }
    
    // Adaugă nodul de start
    rear++;
    queue[rear] = start;
    visited[start] = 1;
    distante[start] = 0;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        
        // Procesează vecinii
        for (int i = 0; i < n; i++) {
            if (graph[current][i] == 1 && !visited[i]) {
                rear++;
                queue[rear] = i;
                visited[i] = 1;
                distante[i] = distante[current] + 1;
            }
        }
    }
}
```

### BFS cu Path (Drum)

```java
public static void BFS_cu_path(int[] graph[MAX], int start, int end, int n, int[] path) {
    int visited[MAX] = {0};
    int parent[MAX];
    int queue[MAX];
    int front = 0, rear = -1;
    
    for (int i = 0; i < n; i++) {
        parent[i] = -1;
    }
    
    rear++;
    queue[rear] = start;
    visited[start] = 1;
    parent[start] = -1;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        
        if (current == end) {
            // Reconstruiește drumul
            int node = end;
            int path_len = 0;
            
            while (node != -1) {
                path[path_len++] = node;
                node = parent[node];
            }
            
            // Inversează pentru a obține drumul de la start la end
            for (int i = 0; i < path_len / 2; i++) {
                int temp = path[i];
                path[i] = path[path_len - 1 - i];
                path[path_len - 1 - i] = temp;
            }
            
            return;
        }
        
        for (int i = 0; i < n; i++) {
            if (graph[current][i] == 1 && !visited[i]) {
                rear++;
                queue[rear] = i;
                visited[i] = 1;
                parent[i] = current;
            }
        }
    }
    
    // Nu s-a găsit drum
    path[0] = -1;
}
```

### Complexitate

- **Timp**: O(V + E) - unde V este numărul de noduri, E este numărul de muchii
- **Spațiu**: O(V) - pentru queue și visited

### Exemple din Viața Reală

1. **Explorare labirint**: Găsește ieșirea dintr-un labirint
2. **Social networks**: Găsește conexiuni între persoane
3. **Web crawling**: Parcurge pagini web nivel cu nivel
4. **Shortest path**: Găsește cel mai scurt drum

### Avantaje

- ✅ Găsește cel mai scurt drum în grafuri neponderate
- ✅ Complet (explorează toate nodurile)
- ✅ Simplu de implementat
- ✅ Optimal pentru multe probleme

### Dezavantaje

- ❌ Poate consuma multă memorie pentru grafuri mari
- ❌ Nu este optimal pentru grafuri ponderate
- ❌ Poate fi lent pentru grafuri foarte mari

## 🎯 Concepte Cheie

1. **Queue pentru BFS**: FIFO menține ordinea nivelurilor
2. **Nivel cu nivel**: Explorează sistematic
3. **Shortest path**: Găsește drumul minim în grafuri neponderate
4. **Visited array**: Evită cicluri infinite

## 📝 Exemple Practice

```java
// Numără componentele conexe folosind BFS
public static int numara_componente_conexe(int[] graph[MAX], int n) {
    int visited[MAX] = {0};
    int count = 0;
    
    for (int i = 0; i < n; i++) {
        if (!visited[i]) {
            // BFS pentru fiecare componentă
            BFS(graph, i, n);
            count++;
        }
    }
    
    return count;
}
```

## 🔗 Legături

- Concepte anterioare: Queue - Deque Introducere (Day 54)
- Concepte următoare: Queue - BFS Level Order Traversal (Day 56)

## 💻 Probleme LeetCode

- [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
- [Word Ladder](https://leetcode.com/problems/word-ladder/)
- [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/)
