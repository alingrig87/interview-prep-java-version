# Day 182 - Backtracking: Path Problems

## 📚 Teorie

### Probleme cu Path-uri folosind Backtracking

Rezolvă probleme despre găsirea path-urilor folosind backtracking.

### Analogie din Viața Reală

Imaginează-ți că **găsești toate căile**:
- Ai un labirint sau grid
- Vrei să găsești toate căile posibile
- Rezultatul: toate path-urile valide

### 1. Word Search

Găsește dacă un cuvânt există într-un grid.

```java
public static int word_search_helper(char** board, int boardSize, int* boardColSize,
                     char* word, int word_index, int row, int col) {
    if (word_index == strlen(word)) {
        return 1;  // Cuvânt găsit
    }
    
    if (row < 0 || row >= boardSize || col < 0 || col >= boardColSize[0] ||
        board[row][col] != word[word_index]) {
        return 0;
    }
    
    char temp = board[row][col];
    board[row][col] = '#';  // Marchează ca vizitat
    
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int i = 0; i < 4; i++) {
        if (word_search_helper(board, boardSize, boardColSize,
                              word, word_index + 1,
                              row + directions[i][0],
                              col + directions[i][1])) {
            board[row][col] = temp;  // Restaurează
            return 1;
        }
    }
    
    board[row][col] = temp;  // Backtrack
    return 0;
}

public static int exist_word_search(char** board, int boardSize, int* boardColSize, char* word) {
    for (int i = 0; i < boardSize; i++) {
        for (int j = 0; j < boardColSize[0]; j++) {
            if (word_search_helper(board, boardSize, boardColSize, word, 0, i, j)) {
                return 1;
            }
        }
    }
    return 0;
}
```

### 2. Unique Paths III

Găsește numărul de căi unice care vizitează toate celulele libere.

```java
public static int unique_paths_iii_helper(int** grid, int m, int n, int row, int col,
                           int empty_count) {
    if (row < 0 || row >= m || col < 0 || col >= n || grid[row][col] == -1) {
        return 0;
    }
    
    if (grid[row][col] == 2) {
        return (empty_count == 0) ? 1 : 0;
    }
    
    grid[row][col] = -1;  // Marchează ca vizitat
    empty_count--;
    
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    int paths = 0;
    
    for (int i = 0; i < 4; i++) {
        paths += unique_paths_iii_helper(grid, m, n,
                                        row + directions[i][0],
                                        col + directions[i][1],
                                        empty_count);
    }
    
    grid[row][col] = 0;  // Backtrack
    return paths;
}

public static int unique_paths_iii(int** grid, int m, int* n) {
    int start_row = -1, start_col = -1;
    int empty_count = 0;
    
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n[0]; j++) {
            if (grid[i][j] == 1) {
                start_row = i;
                start_col = j;
            } else if (grid[i][j] == 0) {
                empty_count++;
            }
        }
    }
    
    return unique_paths_iii_helper(grid, m, n[0], start_row, start_col, empty_count);
}
```

### 3. All Paths from Source to Target

Găsește toate path-urile de la source la target într-un graph.

```java
public static void all_paths_helper(int** graph, int* graphColSize, int node, int target,
                      int* path, int path_len,
                      int** result, int* result_count, int* returnColumnSizes) {
    path[path_len] = node;
    path_len++;
    
    if (node == target) {
        result[*result_count] = (int*)new Node());
        for (int i = 0; i < path_len; i++) {
            result[*result_count][i] = path[i];
        }
        returnColumnSizes[*result_count] = path_len;
        (*result_count)++;
        return;
    }
    
    for (int i = 0; i < graphColSize[node]; i++) {
        int next = graph[node][i];
        all_paths_helper(graph, graphColSize, next, target,
                        path, path_len, result, result_count, returnColumnSizes);
    }
}

int** all_paths_source_target(int** graph, int graphSize, int* graphColSize,
                              int* returnSize, int** returnColumnSizes) {
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    int* path = (int*)new Node());
    int result_count = 0;
    
    all_paths_helper(graph, graphColSize, 0, graphSize - 1,
                    path, 0, result, &result_count, *returnColumnSizes);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Word Search**: O(m * n * 4^L) unde L = lungime cuvânt
- **Unique Paths III**: O(4^(m*n)) worst case
- **All Paths**: O(2^n) worst case

### Exemple din Viața Reală

1. **Word search**: Găsește cuvinte în grid
2. **Unique paths**: Găsește căi unice
3. **All paths**: Găsește toate căile

## 🎯 Concepte Cheie

1. **Backtracking**: Choose-Explore-Unchoose
2. **Grid navigation**: Navigare în grid
3. **Path reconstruction**: Reconstruiește path-ul
4. **Exponential**: Poate fi costisitor

## 📝 Exemple Practice

```java
// Rat in a Maze (simplificat)
public static int rat_in_maze(int** maze, int n, int row, int col,
                int* path, int path_len) {
    if (row == n - 1 && col == n - 1 && maze[row][col] == 1) {
        path[path_len * 2] = row;
        path[path_len * 2 + 1] = col;
        return 1;
    }
    
    if (row < 0 || row >= n || col < 0 || col >= n || maze[row][col] == 0) {
        return 0;
    }
    
    maze[row][col] = 0;  // Marchează ca vizitat
    
    int[] directions[2] = {{0, 1}, {1, 0}};  // Doar dreapta și jos
    for (int i = 0; i < 2; i++) {
        path[path_len * 2] = row;
        path[path_len * 2 + 1] = col;
        
        if (rat_in_maze(maze, n, row + directions[i][0],
                       col + directions[i][1], path, path_len + 1)) {
            maze[row][col] = 1;  // Restaurează
            return 1;
        }
    }
    
    maze[row][col] = 1;  // Backtrack
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - String Problems (Day 181)
- Concepte următoare: Backtracking - Constraint Satisfaction (Day 183)

## 💻 Probleme LeetCode

- [Word Search](https://leetcode.com/problems/word-search/)
- [Unique Paths III](https://leetcode.com/problems/unique-paths-iii/)
