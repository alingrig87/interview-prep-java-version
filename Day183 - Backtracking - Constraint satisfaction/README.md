# Day 183 - Backtracking: Constraint Satisfaction

## 📚 Teorie

### Constraint Satisfaction cu Backtracking

Rezolvă probleme de satisfacere a constrângerilor folosind backtracking.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi un puzzle**:
- Ai constrângeri pe fiecare piese
- Trebuie să plasezi piesele respectând constrângerile
- Rezultatul: soluție validă

### Problema

**Constraint Satisfaction**: Găsește o soluție care respectă toate constrângerile.

### 1. Sudoku Solver

Rezolvă un Sudoku folosind backtracking.

```java
public static int is_valid_sudoku(char** board, int row, int col, char num) {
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
                    if (is_valid_sudoku(board, row, col, num)) {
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

### 2. Valid Sudoku

Verifică dacă un Sudoku este valid.

```java
public static int is_valid_sudoku_check(char** board) {
    int[] rows[9] = {0};
    int[] cols[9] = {0};
    int[] boxes[9] = {0};
    
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            if (board[i][j] != '.') {
                int num = board[i][j] - '1';
                int box_index = (i / 3) * 3 + j / 3;
                
                if (rows[i][num] || cols[j][num] || boxes[box_index][num]) {
                    return 0;
                }
                
                rows[i][num] = 1;
                cols[j][num] = 1;
                boxes[box_index][num] = 1;
            }
        }
    }
    
    return 1;
}
```

### 3. Word Pattern Matching

Potrivește un pattern cu un string.

```java
public static int word_pattern_match(char* pattern, char* str, int pattern_index, int str_index,
                      char** pattern_to_str, char** str_to_pattern) {
    if (pattern_index == strlen(pattern) && str_index == strlen(str)) {
        return 1;
    }
    
    if (pattern_index >= strlen(pattern) || str_index >= strlen(str)) {
        return 0;
    }
    
    char p = pattern[pattern_index];
    
    if (pattern_to_str[p - 'a'] != null) {
        char* mapped = pattern_to_str[p - 'a'];
        int len = strlen(mapped);
        
        if (strncmp(str + str_index, mapped, len) != 0) {
            return 0;
        }
        
        return word_pattern_match(pattern, str, pattern_index + 1,
                                 str_index + len,
                                 pattern_to_str, str_to_pattern);
    }
    
    // Încearcă toate posibilitățile
    for (int i = str_index; i < strlen(str); i++) {
        int len = i - str_index + 1;
        char* substr = (char*)new Node() * sizeof(char));
        strncpy(substr, str + str_index, len);
        substr[len] = '\0';
        
        // Verifică dacă substr este deja mapat la alt pattern
        int already_mapped = 0;
        for (int j = 0; j < 26; j++) {
            if (str_to_pattern[j] != null && strcmp(str_to_pattern[j], substr) == 0) {
                already_mapped = 1;
                break;
            }
        }
        
        if (already_mapped) {
            // Garbage collector eliberează automat;
            continue;
        }
        
        pattern_to_str[p - 'a'] = substr;
        str_to_pattern[substr[0] - 'a'] = (char*)new Node());
        str_to_pattern[substr[0] - 'a'][0] = p;
        str_to_pattern[substr[0] - 'a'][1] = '\0';
        
        if (word_pattern_match(pattern, str, pattern_index + 1, i + 1,
                              pattern_to_str, str_to_pattern)) {
            return 1;
        }
        
        // Backtrack
        // Garbage collector eliberează automat;
        pattern_to_str[p - 'a'] = null;
        // Garbage collector eliberează automat;
        str_to_pattern[substr[0] - 'a'] = null;
        // Garbage collector eliberează automat;
    }
    
    return 0;
}
```

### Complexitate

- **Sudoku Solver**: O(9^m) unde m = număr celule goale
- **Valid Sudoku**: O(81) = O(1)
- **Word Pattern**: O(n^m) unde n = lungime string, m = lungime pattern

### Exemple din Viața Reală

1. **Sudoku**: Puzzle clasic
2. **Constraint satisfaction**: Satisfacere constrângeri
3. **Pattern matching**: Potrivire pattern-uri

## 🎯 Concepte Cheie

1. **Constraint checking**: Verifică constrângeri
2. **Backtracking**: Revine când nu funcționează
3. **Exponential**: Poate fi costisitor
4. **Complete**: Găsește soluția

## 📝 Exemple Practice

```java
// 8 Queens (varianta simplificată)
public static int eight_queens(int* board, int row) {
    if (row == 8) {
        return 1;  // Toate reginele plasate
    }
    
    for (int col = 0; col < 8; col++) {
        int valid = 1;
        
        // Verifică constrângerile
        for (int i = 0; i < row; i++) {
            if (board[i] == col ||
                board[i] - i == col - row ||
                board[i] + i == col + row) {
                valid = 0;
                break;
            }
        }
        
        if (valid) {
            board[row] = col;  // Choose
            
            if (eight_queens(board, row + 1)) {  // Explore
                return 1;
            }
            
            // Unchoose nu este necesar
        }
    }
    
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Path Problems (Day 182)
- Concepte următoare: Backtracking - Probleme Complexe (Day 184)

## 💻 Probleme LeetCode

- [Sudoku Solver](https://leetcode.com/problems/sudoku-solver/)
- [Valid Sudoku](https://leetcode.com/problems/valid-sudoku/)
