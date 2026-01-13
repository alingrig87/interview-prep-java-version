# Day 161 - DP: 2D DP Introducere

## 📚 Teorie

### Introducere 2D Dynamic Programming

**2D DP** folosește o matrice 2D pentru a stoca rezultatele subproblemelor.

### Analogie din Viața Reală

Imaginează-ți o **tabelă de rezultate**:
- Fiecare celulă reprezintă o subproblemă
- Rezultatele se construiesc progresiv
- Rezultatul: soluție completă

### Diferențe față de 1D DP

| Caracteristică | 1D DP | 2D DP |
|---------------|-------|-------|
| **Structură** | Array 1D | Matrice 2D |
| **Subprobleme** | dp[i] | dp[i][j] |
| **Dependențe** | De valori anterioare | De valori din mai multe direcții |
| **Spațiu** | O(n) | O(n * m) |

### Exemplu Simplu: Path Counting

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

### Pattern-uri 2D DP

1. **Grid Problems**: Unique Paths, Minimum Path Sum
2. **String Problems**: Longest Common Subsequence, Edit Distance
3. **Matrix Problems**: Matrix Chain Multiplication

### Avantaje

- ✅ Natural pentru probleme 2D
- ✅ Clar și intuitiv
- ✅ Eficient pentru subprobleme multiple

### Dezavantaje

- ❌ Consumă mai mult spațiu
- ❌ Poate fi optimizat la 1D în unele cazuri

### Exemple din Viața Reală

1. **Grid navigation**: Navigare în grid
2. **String matching**: Potrivire string-uri
3. **Matrix operations**: Operații pe matrice

## 🎯 Concepte Cheie

1. **2D array**: Matrice pentru rezultate
2. **Multiple direcții**: Dependențe din mai multe direcții
3. **O(n * m)**: Eficient
4. **Grid problems**: Natural pentru probleme 2D

## 📝 Exemple Practice

```java
// Minimum Path Sum
public static int min_path_sum(int** grid, int m, int n) {
    int** dp = (int**)new Node());
    for (int i = 0; i < m; i++) {
        dp[i] = (int*)new Node());
    }
    
    dp[0][0] = grid[0][0];
    
    // Prima linie
    for (int j = 1; j < n; j++) {
        dp[0][j] = dp[0][j - 1] + grid[0][j];
    }
    
    // Prima coloană
    for (int i = 1; i < m; i++) {
        dp[i][0] = dp[i - 1][0] + grid[i][0];
    }
    
    // Restul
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

- Concepte anterioare: Recapitulare DP 1D (Day 160)
- Concepte următoare: DP - 2D DP Unique Paths (Day 162)

## 💻 Probleme LeetCode

- [Unique Paths](https://leetcode.com/problems/unique-paths/)
- [Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/)
