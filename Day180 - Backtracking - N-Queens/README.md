# Day 180 - Backtracking: N-Queens

## 📚 Teorie

### N-Queens Problem

Plasează n regine pe o tablă de șah n×n astfel încât să nu se atace reciproc.

### Analogie din Viața Reală

Imaginează-ți că **plasezi regine pe o tablă**:
- Fiecare regină atacă pe orizontală, verticală și diagonală
- Trebuie să plasezi n regine fără să se atace
- Rezultatul: configurație validă

### Problema

**N-Queens**: Plasează n regine pe o tablă n×n astfel încât să nu se atace.

### Soluție Backtracking

```java
public static int is_safe(int* board, int row, int col, int n) {
    // Verifică coloana
    for (int i = 0; i < row; i++) {
        if (board[i] == col) {
            return 0;
        }
    }
    
    // Verifică diagonala principală (stânga-sus la dreapta-jos)
    for (int i = 0; i < row; i++) {
        if (board[i] - i == col - row) {
            return 0;
        }
    }
    
    // Verifică diagonala secundară (dreapta-sus la stânga-jos)
    for (int i = 0; i < row; i++) {
        if (board[i] + i == col + row) {
            return 0;
        }
    }
    
    return 1;
}

public static void n_queens_helper(int* board, int row, int n,
                     char*** result, int* result_count) {
    if (row == n) {
        // Adaugă soluția
        result[*result_count] = (char**)new Node());
        for (int i = 0; i < n; i++) {
            result[*result_count][i] = (char*)new Node() * sizeof(char));
            for (int j = 0; j < n; j++) {
                result[*result_count][i][j] = (board[i] == j) ? 'Q' : '.';
            }
            result[*result_count][i][n] = '\0';
        }
        (*result_count)++;
        return;
    }
    
    for (int col = 0; col < n; col++) {
        if (is_safe(board, row, col, n)) {
            board[row] = col;  // Choose
            
            n_queens_helper(board, row + 1, n, result, result_count);  // Explore
            
            // Unchoose nu este necesar (board[row] va fi suprascris)
        }
    }
}

char*** solve_n_queens(int n, int* returnSize, int** returnColumnSizes) {
    int* board = (int*)new Node());
    char*** result = (char***)new Node());
    *returnColumnSizes = (int*)new Node());
    int result_count = 0;
    
    n_queens_helper(board, 0, n, result, &result_count);
    
    for (int i = 0; i < result_count; i++) {
        (*returnColumnSizes)[i] = n;
    }
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Optimizare cu Sets

```java
public static void n_queens_optimized(int n, int row, int* cols, int* diag1, int* diag2,
                       int* board, char*** result, int* result_count) {
    if (row == n) {
        // Adaugă soluția (similar cu mai sus)
        return;
    }
    
    for (int col = 0; col < n; col++) {
        int d1 = row - col + n;  // Diagonală principală
        int d2 = row + col;      // Diagonală secundară
        
        if (!cols[col] && !diag1[d1] && !diag2[d2]) {
            cols[col] = 1;
            diag1[d1] = 1;
            diag2[d2] = 1;
            board[row] = col;
            
            n_queens_optimized(n, row + 1, cols, diag1, diag2,
                              board, result, result_count);
            
            cols[col] = 0;
            diag1[d1] = 0;
            diag2[d2] = 0;
        }
    }
}
```

### Complexitate

- **Timp**: O(n!) worst case (dar optimizat este mult mai rapid)
- **Spațiu**: O(n) pentru call stack

### Exemple din Viața Reală

1. **N-Queens**: Puzzle clasic
2. **Constraint satisfaction**: Satisfacere constrângeri
3. **Backtracking**: Exemplu perfect

## 🎯 Concepte Cheie

1. **Backtracking**: Choose-Explore-Unchoose
2. **Constraint checking**: Verifică constrângeri
3. **O(n!)**: Exponential dar optimizat
4. **Complete**: Găsește toate soluțiile

## 📝 Exemple Practice

```java
// N-Queens - numără soluțiile (fără să le construiască)
public static int total_n_queens(int n) {
    int* board = (int*)new Node());
    int count = 0;
    
    public static void count_helper(int row) {
        if (row == n) {
            count++;
            return;
        }
        
        for (int col = 0; col < n; col++) {
            if (is_safe(board, row, col, n)) {
                board[row] = col;
                count_helper(row + 1);
            }
        }
    }
    
    count_helper(0);
    // Garbage collector eliberează automat;
    return count;
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Subsets (Day 179)
- Concepte următoare: Backtracking - String Problems (Day 181)

## 💻 Probleme LeetCode

- [N-Queens](https://leetcode.com/problems/n-queens/)
- [N-Queens II](https://leetcode.com/problems/n-queens-ii/)
