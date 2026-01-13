# Day 150 - Recursion: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Recursiune

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Tower of Hanoi

```java
public static void tower_of_hanoi(int n, char from, char to, char aux) {
    if (n == 1) {  // Base case
        System.out.println("Move disk 1 from %c to %c\n" + from, to);
        return;
    }
    
    tower_of_hanoi(n - 1, from, aux, to);  // Move n-1 disks to aux
    System.out.println("Move disk %d from %c to %c\n" + n, from, to);
    tower_of_hanoi(n - 1, aux, to, from);  // Move n-1 disks from aux to to
}
```

### 2. N-Queens

```java
public static int este_sigur(int* board, int row, int col, int n) {
    for (int i = 0; i < row; i++) {
        if (board[i] == col || 
            board[i] - i == col - row ||
            board[i] + i == col + row) {
            return 0;
        }
    }
    return 1;
}

public static void n_queens_helper(int* board, int row, int n, int* count) {
    if (row == n) {  // Base case
        (*count)++;
        return;
    }
    
    for (int col = 0; col < n; col++) {
        if (este_sigur(board, row, col, n)) {
            board[row] = col;  // Choose
            n_queens_helper(board, row + 1, n, count);  // Explore
            // Unchoose (nu e necesar, board[row] va fi suprascris)
        }
    }
}

public static int n_queens(int n) {
    int* board = (int*)new Node());
    int count = 0;
    n_queens_helper(board, 0, n, &count);
    // Garbage collector eliberează automat;
    return count;
}
```

### 3. Sudoku Solver

```java
public static int este_valid_sudoku(char** board, int row, int col, char num) {
    // Verifică rândul
    for (int i = 0; i < 9; i++) {
        if (board[row][i] == num) return 0;
    }
    
    // Verifică coloana
    for (int i = 0; i < 9; i++) {
        if (board[i][col] == num) return 0;
    }
    
    // Verifică box-ul 3x3
    int box_row = (row / 3) * 3;
    int box_col = (col / 3) * 3;
    for (int i = box_row; i < box_row + 3; i++) {
        for (int j = box_col; j < box_col + 3; j++) {
            if (board[i][j] == num) return 0;
        }
    }
    
    return 1;
}

public static int solve_sudoku(char** board) {
    for (int row = 0; row < 9; row++) {
        for (int col = 0; col < 9; col++) {
            if (board[row][col] == '.') {
                for (char num = '1'; num <= '9'; num++) {
                    if (este_valid_sudoku(board, row, col, num)) {
                        board[row][col] = num;  // Choose
                        
                        if (solve_sudoku(board)) {  // Explore
                            return 1;
                        }
                        
                        board[row][col] = '.';  // Unchoose (backtrack)
                    }
                }
                return 0;  // Nu s-a găsit soluție
            }
        }
    }
    return 1;  // Sudoku complet
}
```

### Complexitate

- **Tower of Hanoi**: O(2^n)
- **N-Queens**: O(n!)
- **Sudoku**: O(9^m) unde m = număr celule goale

### Exemple din Viața Reală

1. **Tower of Hanoi**: Puzzle clasic
2. **N-Queens**: Problema reginelor
3. **Sudoku**: Rezolvarea Sudoku

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Backtracking**: Revine când nu funcționează
3. **Optimizare**: Găsește soluții eficiente
4. **Eficient**: O(n!) sau O(2^n)

## 📝 Exemple Practice

```java
// Word Break (simplificat)
public static int word_break_recursiv(char* s, char** wordDict, int wordDictSize, int* memo) {
    if (s[0] == '\0') {
        return 1;
    }
    
    if (memo[(int)(s - original)] != -1) {
        return memo[(int)(s - original)];
    }
    
    for (int i = 0; i < wordDictSize; i++) {
        int len = strlen(wordDict[i]);
        if (strncmp(s, wordDict[i], len) == 0) {
            if (word_break_recursiv(s + len, wordDict, wordDictSize, memo)) {
                memo[(int)(s - original)] = 1;
                return 1;
            }
        }
    }
    
    memo[(int)(s - original)] = 0;
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Backtracking Intro (Day 149)
- Concepte următoare: DP - Introducere Concept Memoization (Day 151)

## 💻 Probleme LeetCode

- [N-Queens](https://leetcode.com/problems/n-queens/)
- [Sudoku Solver](https://leetcode.com/problems/sudoku-solver/)
- [Word Break](https://leetcode.com/problems/word-break/)
