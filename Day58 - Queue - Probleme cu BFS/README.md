import java.util.ArrayList;
import java.util.Arrays;

# Day 58 - Queue: Probleme cu BFS

## 📚 Teorie

### Probleme Avansate cu BFS

Rezolvă probleme complexe folosind BFS și queue.

### Analogie din Viața Reală

Imaginează-ți că **explorezi un labirint**:
- Începi de la intrare
- Explorezi toate camerele la același nivel
- Găsești ieșirea pe cel mai scurt drum
- Rezultatul: navigare eficientă și optimă

### 1. Shortest Path in Binary Matrix

Găsește cel mai scurt drum într-o matrice binară.

```java
public static int shortest_path_binary_matrix(int** grid, int n, int m) {
    if (grid[0][0] == 1 || grid[n-1][m-1] == 1) {
        return -1;
    }
    
    int[] directions[2] = {{-1,-1}, {-1,0}, {-1,1}, {0,-1}, 
                            {0,1}, {1,-1}, {1,0}, {1,1}};
    
    int queue[n * m][3];  // [row, col, distance]
    int front = 0, rear = -1;
    
    rear++;
    queue[rear][0] = 0;
    queue[rear][1] = 0;
    queue[rear][2] = 1;
    
    grid[0][0] = 1;  // Marchează ca vizitat
    
    while (front <= rear) {
        int row = queue[front][0];
        int col = queue[front][1];
        int dist = queue[front][2];
        front++;
        
        if (row == n - 1 && col == m - 1) {
            return dist;
        }
        
        // Explorează toate direcțiile
        for (int i = 0; i < 8; i++) {
            int new_row = row + directions[i][0];
            int new_col = col + directions[i][1];
            
            if (new_row >= 0 && new_row < n && 
                new_col >= 0 && new_col < m && 
                grid[new_row][new_col] == 0) {
                
                rear++;
                queue[rear][0] = new_row;
                queue[rear][1] = new_col;
                queue[rear][2] = dist + 1;
                
                grid[new_row][new_col] = 1;  // Marchează ca vizitat
            }
        }
    }
    
    return -1;  // Nu s-a găsit drum
}
```

### 2. Word Ladder

Găsește cea mai scurtă secvență de transformări între două cuvinte.

```java
public static int word_ladder(char** wordList, int wordListSize, 
                char* beginWord, char* endWord) {
    // Creează set de cuvinte pentru lookup rapid
    int* visited = (int*)calloc(wordListSize, sizeof(int));
    
    int queue[wordListSize + 1][2];  // [index, level]
    int front = 0, rear = -1;
    
    // Găsește beginWord în listă
    int start_index = -1;
    for (int i = 0; i < wordListSize; i++) {
        if (strcmp(wordList[i], beginWord) == 0) {
            start_index = i;
            break;
        }
    }
    
    if (start_index == -1) {
        // Adaugă beginWord la început
        rear++;
        queue[rear][0] = wordListSize;  // Index special
        queue[rear][1] = 1;
    } else {
        rear++;
        queue[rear][0] = start_index;
        queue[rear][1] = 1;
        visited[start_index] = 1;
    }
    
    while (front <= rear) {
        int current_index = queue[front][0];
        int level = queue[front][1];
        front++;
        
        char* current_word;
        if (current_index == wordListSize) {
            current_word = beginWord;
        } else {
            current_word = wordList[current_index];
        }
        
        if (strcmp(current_word, endWord) == 0) {
            // Garbage collector eliberează automat;
            return level;
        }
        
        // Găsește cuvinte care diferă cu un caracter
        for (int i = 0; i < wordListSize; i++) {
            if (visited[i]) {
                continue;
            }
            
            int diferenta = 0;
            for (int j = 0; j < strlen(current_word); j++) {
                if (current_word[j] != wordList[i][j]) {
                    diferenta++;
                }
            }
            
            if (diferenta == 1) {
                rear++;
                queue[rear][0] = i;
                queue[rear][1] = level + 1;
                visited[i] = 1;
            }
        }
    }
    
    // Garbage collector eliberează automat;
    return 0;  // Nu s-a găsit
}
```

### 3. Rotting Oranges

Simulează putrezirea portocalelor într-o matrice.

```java
public static int oranges_rotting(int** grid, int n, int m) {
    int queue[n * m][2];  // [row, col]
    int front = 0, rear = -1;
    int fresh_count = 0;
    
    // Găsește toate portocalele putrezite
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            if (grid[i][j] == 2) {
                rear++;
                queue[rear][0] = i;
                queue[rear][1] = j;
            } else if (grid[i][j] == 1) {
                fresh_count++;
            }
        }
    }
    
    if (fresh_count == 0) {
        return 0;  // Nu sunt portocale proaspete
    }
    
    int[] directions[2] = {{-1,0}, {1,0}, {0,-1}, {0,1}};
    int minutes = 0;
    
    while (front <= rear) {
        int size = rear - front + 1;
        int infected = 0;
        
        // Procesează toate portocalele putrezite de la acest nivel
        for (int i = 0; i < size; i++) {
            int row = queue[front][0];
            int col = queue[front][1];
            front++;
            
            // Infectează vecinii
            for (int j = 0; j < 4; j++) {
                int new_row = row + directions[j][0];
                int new_col = col + directions[j][1];
                
                if (new_row >= 0 && new_row < n && 
                    new_col >= 0 && new_col < m && 
                    grid[new_row][new_col] == 1) {
                    
                    grid[new_row][new_col] = 2;
                    fresh_count--;
                    infected = 1;
                    
                    rear++;
                    queue[rear][0] = new_row;
                    queue[rear][1] = new_col;
                }
            }
        }
        
        if (infected) {
            minutes++;
        }
    }
    
    return (fresh_count == 0) ? minutes : -1;
}
```

### 4. Perfect Squares

Găsește numărul minim de pătrate perfecte care sumă n.

```java
public static int perfect_squares(int n) {
    int[] queue;
    int front = 0, rear = -1;
    int[] visited = {0};
    
    rear++;
    queue[rear] = n;
    visited[n] = 1;
    int level = 0;
    
    while (front <= rear) {
        int size = rear - front + 1;
        level++;
        
        for (int i = 0; i < size; i++) {
            int current = queue[front];
            front++;
            
            // Generează toate pătratele perfecte <= current
            for (int j = 1; j * j <= current; j++) {
                int next = current - j * j;
                
                if (next == 0) {
                    return level;
                }
                
                if (!visited[next]) {
                    visited[next] = 1;
                    rear++;
                    queue[rear] = next;
                }
            }
        }
    }
    
    return level;
}
```

### Complexitate

- **Shortest Path**: O(n * m) timp, O(n * m) spațiu
- **Word Ladder**: O(N * M) timp - unde N este numărul de cuvinte, M este lungimea
- **Rotting Oranges**: O(n * m) timp, O(n * m) spațiu
- **Perfect Squares**: O(n * √n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Shortest path**: Găsește cel mai scurt drum
2. **Word ladder**: Transformă un cuvânt în altul
3. **Rotting oranges**: Simulează propagarea unei stări
4. **Perfect squares**: Optimizează descompunerea în sumă

## 🎯 Concepte Cheie

1. **BFS pentru shortest path**: Găsește drumul minim
2. **Level tracking**: Menține nivelul pentru distanță
3. **Visited array**: Evită procesarea duplicată
4. **Multi-source BFS**: Poate începe de la multiple surse

## 📝 Exemple Practice

```java
// Găsește toate drumurile de lungime minimă
public static void toate_drumurile_minime(int** graph, int n, int start, int end) {
    // Folosește BFS pentru a găsi distanța minimă
    // Apoi folosește DFS pentru a găsi toate drumurile de acea distanță
}
```

## 🔗 Legături

- Concepte anterioare: Queue - Sliding Window cu Queue (Day 57)
- Concepte următoare: Queue - Probleme Complexe (Day 59)

## 💻 Probleme LeetCode

- [Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/)
- [Word Ladder](https://leetcode.com/problems/word-ladder/)
- [Rotting Oranges](https://leetcode.com/problems/rotting-oranges/)
