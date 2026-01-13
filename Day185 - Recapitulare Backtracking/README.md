# Day 185 - Recapitulare Backtracking

## 📚 Teorie

### Recapitulare Completă Backtracking

Recapitulează toate conceptele și pattern-urile învățate pentru backtracking.

### Template Backtracking

```java
public static void backtrack(solution, choices, result) {
    if (is_solution(solution)) {
        add_to_result(solution, result);
        return;
    }
    
    for (each choice in choices) {
        if (is_valid(choice)) {
            make_choice(solution, choice);      // Choose
            backtrack(solution, choices, result); // Explore
            undo_choice(solution, choice);      // Unchoose (backtrack)
        }
    }
}
```

### Pattern-uri Cheie

#### 1. Permutations
- **Choose**: Alege un element disponibil
- **Explore**: Continuă cu restul
- **Unchoose**: Revine pentru alte alegeri

#### 2. Combinations
- **Choose**: Alege un element de la start
- **Explore**: Continuă de la start + 1
- **Unchoose**: Nu este necesar (suprascriere)

#### 3. Subsets
- **Choose**: Alege să incluzi sau nu
- **Explore**: Continuă cu următorul element
- **Unchoose**: Nu este necesar

#### 4. Constraint Satisfaction
- **Choose**: Alege o valoare validă
- **Explore**: Continuă cu următoarea constrângere
- **Unchoose**: Revine când constrângerea eșuează

### Probleme Rezolvate

1. ✅ Permutations
2. ✅ Combinations
3. ✅ Subsets
4. ✅ N-Queens
5. ✅ String Problems
6. ✅ Path Problems
7. ✅ Constraint Satisfaction
8. ✅ Probleme Complexe

### Optimizări

- **Pruning**: Elimină ramuri inutile
- **Memoization**: Evită recalculări
- **Constraint propagation**: Propagă constrângeri

### Exemple din Viața Reală

1. **Puzzle solving**: Rezolvare puzzle-uri
2. **Constraint satisfaction**: Satisfacere constrângeri
3. **Combinatorică**: Generare combinații

## 🎯 Concepte Cheie

1. **Choose-Explore-Unchoose**: Pattern de bază
2. **Backtrack**: Revine când nu funcționează
3. **Exponential**: Poate fi costisitor
4. **Complete**: Găsește toate soluțiile

## 📝 Exemple Practice

```java
// Recapitulare: Toate pattern-urile
public static void recapitulare_backtracking() {
    // 1. Permutations
    int[] nums = {1, 2, 3};
    // permute(nums, 3, ...);
    
    // 2. Combinations
    // combine(4, 2, ...);
    
    // 3. Subsets
    // subsets(nums, 3, ...);
    
    // 4. N-Queens
    // solve_n_queens(8, ...);
    
    // 5. Generate Parentheses
    // generate_parenthesis(3, ...);
    
    // 6. Word Search
    // exist_word_search(board, ...);
    
    // 7. Sudoku Solver
    // solve_sudoku(board);
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Probleme Complexe (Day 184)
- Concepte următoare: Probleme Mixte - Arrays și DP (Day 186)

## 💻 Probleme LeetCode

- [All Backtracking Problems](https://leetcode.com/tag/backtracking/)
