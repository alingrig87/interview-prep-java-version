# Day 176 - Backtracking: Introducere

## 📚 Teorie

### Ce este Backtracking?

**Backtracking** este o tehnică de explorare care încearcă toate posibilitățile și revine (backtrack) când o soluție nu funcționează.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi un labirint**:
- Mergi într-o direcție
- Dacă ajungi la fundătura, revii înapoi
- Încearcă altă direcție
- Rezultatul: găsirea căii corecte

### Cum Funcționează

1. **Choose**: Alege o opțiune
2. **Explore**: Explorează recursiv
3. **Unchoose**: Revine (backtrack) dacă nu funcționează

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

### Avantaje

- ✅ Găsește toate soluțiile
- ✅ Natural pentru probleme de căutare
- ✅ Flexibil și puternic

### Dezavantaje

- ❌ Poate fi lent (exponential)
- ❌ Consumă memorie (call stack)
- ❌ Poate genera multe soluții

### Exemple din Viața Reală

1. **N-Queens**: Plasarea reginelor
2. **Sudoku**: Rezolvarea Sudoku
3. **Permutări**: Toate permutările
4. **Subsets**: Toate subset-urile

## 🎯 Concepte Cheie

1. **Choose-Explore-Unchoose**: Pattern de bază
2. **Backtrack**: Revine când nu funcționează
3. **Exponential**: Poate fi costisitor
4. **Complete**: Găsește toate soluțiile

## 📝 Exemple Practice

```java
// Template simplu
public static void backtrack_template(int* solution, int depth, int max_depth, int* result) {
    if (depth == max_depth) {
        // Procesează soluția
        return;
    }
    
    for (int i = 0; i < max_depth; i++) {
        if (is_valid(solution, depth, i)) {
            solution[depth] = i;           // Choose
            backtrack_template(solution, depth + 1, max_depth, result); // Explore
            solution[depth] = -1;          // Unchoose
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Greedy - Probleme Complexe (Day 175)
- Concepte următoare: Backtracking - Permutations (Day 177)

## 💻 Probleme LeetCode

- [Backtracking Tag](https://leetcode.com/tag/backtracking/)
