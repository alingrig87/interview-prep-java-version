# Day 162 - DP: 2D DP Unique Paths

## 📚 Teorie

### Unique Paths cu 2D DP

Găsește numărul de căi unice de la (0,0) la (m-1, n-1) într-un grid.

### Analogie din Viața Reală

Imaginează-ți că **navighezi într-un oraș**:
- Poți merge doar dreapta sau jos
- Vrei să știi în câte moduri poți ajunge
- Rezultatul: număr de căi unice

### Problema

**Unique Paths**: În câte moduri poți ajunge de la (0,0) la (m-1, n-1) mergând doar dreapta sau jos?

### Soluție 2D DP

```java
public static int unique_paths(int m, int n) {
    int** dp = (int**)new Node());
    for (int i = 0; i < m; i++) {
        dp[i] = (int*)new Node());
    }
    
    // Base cases: prima linie și prima coloană
    for (int i = 0; i < m; i++) {
        dp[i][0] = 1;
    }
    for (int j = 0; j < n; j++) {
        dp[0][j] = 1;
    }
    
    // Fill restul
    for (int i = 1; i < m; i++) {
        for (int j = 1; j < n; j++) {
            dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
        }
    }
    
    int result = dp[m - 1][n - 1];
    
    // Cleanup
    for (int i = 0; i < m; i++) {
        // Garbage collector eliberează automat;
    }
    // Garbage collector eliberează automat;
    
    return result;
}
```

### Soluție Optimizată (1D)

```java
public static int unique_paths_optimizat(int m, int n) {
    int* dp = (int*)new Node());
    
    // Inițializează prima linie
    for (int j = 0; j < n; j++) {
        dp[j] = 1;
    }
    
    // Calculează pentru fiecare linie
    for (int i = 1; i < m; i++) {
        for (int j = 1; j < n; j++) {
            dp[j] += dp[j - 1];
        }
    }
    
    int result = dp[n - 1];
    // Garbage collector eliberează automat;
    return result;
}
```

### Unique Paths II (cu Obstacole)

```java
public static int unique_paths_with_obstacles(int** obstacleGrid, int m, int n) {
    int** dp = (int**)new Node());
    for (int i = 0; i < m; i++) {
        dp[i] = (int*)calloc(n, sizeof(int));
    }
    
    // Base case: prima celulă
    dp[0][0] = (obstacleGrid[0][0] == 0) ? 1 : 0;
    
    // Prima linie
    for (int j = 1; j < n; j++) {
        dp[0][j] = (obstacleGrid[0][j] == 0 && dp[0][j - 1] == 1) ? 1 : 0;
    }
    
    // Prima coloană
    for (int i = 1; i < m; i++) {
        dp[i][0] = (obstacleGrid[i][0] == 0 && dp[i - 1][0] == 1) ? 1 : 0;
    }
    
    // Restul
    for (int i = 1; i < m; i++) {
        for (int j = 1; j < n; j++) {
            if (obstacleGrid[i][j] == 0) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
    }
    
    int result = dp[m - 1][n - 1];
    // Cleanup
    return result;
}
```

### Pattern DP

- **dp[i][j]**: Numărul de căi până la (i, j)
- **dp[i][j] = dp[i-1][j] + dp[i][j-1]**
- **Base cases**: dp[0][j] = 1, dp[i][0] = 1

### Complexitate

- **2D DP**: O(m * n) timp, O(m * n) spațiu
- **Optimizat**: O(m * n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Unique paths**: Navigare în grid
2. **Obstacole**: Găsește căi evitând obstacole
3. **Combinatorică**: Numără combinații

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i][j] = dp[i-1][j] + dp[i][j-1]
2. **Base cases**: Prima linie și coloană
3. **O(m * n)**: Eficient
4. **Optimizare**: Poate fi redus la 1D

## 📝 Exemple Practice

```java
// Minimum Path Sum
public static int min_path_sum(int** grid, int m, int n) {
    int** dp = (int**)new Node());
    for (int i = 0; i < m; i++) {
        dp[i] = (int*)new Node());
    }
    
    dp[0][0] = grid[0][0];
    
    for (int j = 1; j < n; j++) {
        dp[0][j] = dp[0][j - 1] + grid[0][j];
    }
    
    for (int i = 1; i < m; i++) {
        dp[i][0] = dp[i - 1][0] + grid[i][0];
    }
    
    for (int i = 1; i < m; i++) {
        for (int j = 1; j < n; j++) {
            dp[i][j] = grid[i][j] + 
                      ((dp[i - 1][j] < dp[i][j - 1]) ? 
                       dp[i - 1][j] : dp[i][j - 1]);
        }
    }
    
    int result = dp[m - 1][n - 1];
    // Cleanup
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 2D DP Introducere (Day 161)
- Concepte următoare: DP - 2D DP Edit Distance (Day 163)

## 💻 Probleme LeetCode

- [Unique Paths](https://leetcode.com/problems/unique-paths/)
- [Unique Paths II](https://leetcode.com/problems/unique-paths-ii/)
