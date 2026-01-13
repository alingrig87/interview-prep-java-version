# Day 117 - Graph: Island Problems

## 📚 Teorie

### Probleme cu Islands în Grid

Rezolvă probleme despre "insule" (regiuni conectate) într-un grid 2D.

### Analogie din Viața Reală

Imaginează-ți o **hartă cu insule**:
- Apa (0) și pământ (1)
- Insulele sunt regiuni de pământ conectate
- Numără insulele sau găsește cea mai mare insulă
- Rezultatul: analiză geografică

### Numără Insulele

```java
public static void DFS_island(int[] grid[100], int rows, int cols, int row, int col,
                int[] vizitat[100]) {
    if (row < 0 || row >= rows || col < 0 || col >= cols ||
        grid[row][col] == 0 || vizitat[row][col]) {
        return;
    }
    
    vizitat[row][col] = 1;
    
    // Explorează în toate direcțiile (4 sau 8)
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int i = 0; i < 4; i++) {
        int new_row = row + directions[i][0];
        int new_col = col + directions[i][1];
        DFS_island(grid, rows, cols, new_row, new_col, vizitat);
    }
}

public static int numara_insule(int[] grid[100], int rows, int cols) {
    int[] vizitat[100] = {0};
    int count = 0;
    
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (grid[i][j] == 1 && !vizitat[i][j]) {
                DFS_island(grid, rows, cols, i, j, vizitat);
                count++;
            }
        }
    }
    
    return count;
}
```

### Găsește Cea Mai Mare Insulă

```java
public static int DFS_island_size(int[] grid[100], int rows, int cols, int row, int col,
                    int[] vizitat[100]) {
    if (row < 0 || row >= rows || col < 0 || col >= cols ||
        grid[row][col] == 0 || vizitat[row][col]) {
        return 0;
    }
    
    vizitat[row][col] = 1;
    int size = 1;
    
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int i = 0; i < 4; i++) {
        int new_row = row + directions[i][0];
        int new_col = col + directions[i][1];
        size += DFS_island_size(grid, rows, cols, new_row, new_col, vizitat);
    }
    
    return size;
}

public static int cea_mai_mare_insula(int[] grid[100], int rows, int cols) {
    int[] vizitat[100] = {0};
    int max_size = 0;
    
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (grid[i][j] == 1 && !vizitat[i][j]) {
                int size = DFS_island_size(grid, rows, cols, i, j, vizitat);
                if (size > max_size) {
                    max_size = size;
                }
            }
        }
    }
    
    return max_size;
}
```

### Complexitate

- **Timp**: O(rows * cols)
- **Spațiu**: O(rows * cols) pentru vizitat array

### Exemple din Viața Reală

1. **Numără insule**: Analiză geografică
2. **Cea mai mare insulă**: Găsește regiunea cea mai mare
3. **Connected regions**: Regiuni conectate
4. **Image processing**: Procesare imagini

## 🎯 Concepte Cheie

1. **DFS pe grid**: Explorează regiuni
2. **Vizitat array**: Evită procesare dublă
3. **4 sau 8 direcții**: Vecini în grid
4. **O(rows * cols)**: Eficient

## 📝 Exemple Practice

```java
// Găsește perimetrul insulelor
public static int perimetru_insule(int[] grid[100], int rows, int cols) {
    int perimetru = 0;
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    
    for (int i = 0; i < rows; i++) {
        for (int j = 0; j < cols; j++) {
            if (grid[i][j] == 1) {
                for (int k = 0; k < 4; k++) {
                    int new_row = i + directions[k][0];
                    int new_col = j + directions[k][1];
                    
                    if (new_row < 0 || new_row >= rows ||
                        new_col < 0 || new_col >= cols ||
                        grid[new_row][new_col] == 0) {
                        perimetru++;
                    }
                }
            }
        }
    }
    
    return perimetru;
}
```

## 🔗 Legături

- Concepte anterioare: Graph - Connected Components (Day 116)
- Concepte următoare: Graph - Path Problems (Day 118)

## 💻 Probleme LeetCode

- [Number of Islands](https://leetcode.com/problems/number-of-islands/)
- [Max Area of Island](https://leetcode.com/problems/max-area-of-island/)
- [Island Perimeter](https://leetcode.com/problems/island-perimeter/)
