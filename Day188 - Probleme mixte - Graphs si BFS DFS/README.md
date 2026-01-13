import java.util.ArrayList;
import java.util.Arrays;

# Day 188 - Probleme Mixte: Graphs și BFS DFS

## 📚 Teorie

### Probleme Mixte cu Graphs și BFS/DFS

Rezolvă probleme care combină concepte din graphs, BFS și DFS.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme complexe**:
- Combină multiple tehnici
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

Node clone_graph(Node node) {
    Node* visited = (Node*)calloc(101, sizeof(Node));
    Node result = clone_graph_helper(node, visited);
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Course Schedule

Verifică dacă poți termina toate cursurile (detectare ciclu).

```java
public static int can_finish(int numCourses, int** prerequisites, int prerequisitesSize,
               int* prerequisitesColSize) {
    // Construiește graph-ul
    Node* graph = (Node*)calloc(numCourses, sizeof(Node));
    int* in_degree = (int*)calloc(numCourses, sizeof(int));
    
    for (int i = 0; i < prerequisitesSize; i++) {
        int course = prerequisites[i][0];
        int prereq = prerequisites[i][1];
        in_degree[course]++;
        // Adaugă muchie de la prereq la course
    }
    
    // Topological sort cu BFS
    int* queue = (int*)new Node());
    int front = 0, rear = -1;
    
    for (int i = 0; i < numCourses; i++) {
        if (in_degree[i] == 0) {
            rear++;
            queue[rear] = i;
        }
    }
    
    int count = 0;
    while (front <= rear) {
        int current = queue[front];
        front++;
        count++;
        
        // Reduce in-degree pentru vecini
        // ...
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return count == numCourses;
}
```

### 3. Number of Islands

Numără insulele într-un grid.

```java
public static void dfs_island(char** grid, int gridSize, int* gridColSize,
               int row, int col) {
    if (row < 0 || row >= gridSize || col < 0 || col >= gridColSize[0] ||
        grid[row][col] == '0') {
        return;
    }
    
    grid[row][col] = '0';  // Marchează ca vizitat
    
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int i = 0; i < 4; i++) {
        dfs_island(grid, gridSize, gridColSize,
                  row + directions[i][0],
                  col + directions[i][1]);
    }
}

public static int num_islands(char** grid, int gridSize, int* gridColSize) {
    int count = 0;
    
    for (int i = 0; i < gridSize; i++) {
        for (int j = 0; j < gridColSize[0]; j++) {
            if (grid[i][j] == '1') {
                dfs_island(grid, gridSize, gridColSize, i, j);
                count++;
            }
        }
    }
    
    return count;
}
```

### 4. Word Ladder

Găsește lungimea celei mai scurte secvențe de transformare.

```java
public static int ladder_length(char* beginWord, char* endWord, char** wordList, int wordListSize) {
    // BFS pentru shortest path
    int* queue = (int*)new Node());
    int* visited = (int*)calloc(wordListSize, sizeof(int));
    int* distance = (int*)new Node());
    int front = 0, rear = -1;
    
    // Găsește beginWord în listă sau adaugă-l
    // ...
    
    rear++;
    queue[rear] = begin_index;
    visited[begin_index] = 1;
    distance[begin_index] = 1;
    
    while (front <= rear) {
        int current = queue[front];
        front++;
        
        if (strcmp(wordList[current], endWord) == 0) {
            int result = distance[current];
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            // Garbage collector eliberează automat;
            return result;
        }
        
        // Găsește cuvinte care diferă cu un caracter
        for (int i = 0; i < wordListSize; i++) {
            if (!visited[i]) {
                int diff = 0;
                for (int j = 0; wordList[current][j] != '\0'; j++) {
                    if (wordList[current][j] != wordList[i][j]) {
                        diff++;
                    }
                }
                
                if (diff == 1) {
                    visited[i] = 1;
                    distance[i] = distance[current] + 1;
                    rear++;
                    queue[rear] = i;
                }
            }
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return 0;
}
```

### Complexitate

- **Clone Graph**: O(V + E) timp, O(V) spațiu
- **Course Schedule**: O(V + E) timp, O(V) spațiu
- **Number of Islands**: O(m * n) timp, O(m * n) spațiu
- **Word Ladder**: O(V + E) timp, O(V) spațiu

### Exemple din Viața Reală

1. **Clone graph**: Copiază structură
2. **Course schedule**: Planificare cursuri
3. **Number of islands**: Analiză geografică
4. **Word ladder**: Transformare cuvinte

## 🎯 Concepte Cheie

1. **BFS/DFS**: Parcurgere graphs
2. **Shortest path**: BFS pentru shortest
3. **Cycle detection**: Detectare cicluri
4. **O(V + E)**: Eficient

## 📝 Exemple Practice

```java
// Surrounded Regions
public static void solve_regions(char** board, int boardSize, int* boardColSize) {
    int m = boardSize;
    int n = boardColSize[0];
    
    public static void dfs_mark(int row, int col) {
        if (row < 0 || row >= m || col < 0 || col >= n ||
            board[row][col] != 'O') {
            return;
        }
        
        board[row][col] = 'T';  // Temporar
        
        int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int i = 0; i < 4; i++) {
            dfs_mark(row + directions[i][0], col + directions[i][1]);
        }
    }
    
    // Marchează 'O' de pe margini ca 'T'
    for (int i = 0; i < m; i++) {
        if (board[i][0] == 'O') dfs_mark(i, 0);
        if (board[i][n - 1] == 'O') dfs_mark(i, n - 1);
    }
    for (int j = 0; j < n; j++) {
        if (board[0][j] == 'O') dfs_mark(0, j);
        if (board[m - 1][j] == 'O') dfs_mark(m - 1, j);
    }
    
    // Schimbă 'O' în 'X' și 'T' în 'O'
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (board[i][j] == 'O') {
                board[i][j] = 'X';
            } else if (board[i][j] == 'T') {
                board[i][j] = 'O';
            }
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Mixte - Trees și Recursion (Day 187)
- Concepte următoare: Probleme Mixte - Multiple Patterns (Day 189)

## 💻 Probleme LeetCode

- [Clone Graph](https://leetcode.com/problems/clone-graph/)
- [Number of Islands](https://leetcode.com/problems/number-of-islands/)
