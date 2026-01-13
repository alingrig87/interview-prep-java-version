# Day 178 - Backtracking: Combinations

## 📚 Teorie

### Combinații cu Backtracking

Găsește toate combinațiile de k elemente dintr-un array folosind backtracking.

### Analogie din Viața Reală

Imaginează-ți că **alegi o echipă**:
- Ai n persoane
- Vrei să alegi k persoane
- Rezultatul: toate combinațiile posibile

### Problema

**Combinations**: Găsește toate combinațiile de k elemente din n.

### Soluție Backtracking

```java
public static void combine_helper(int n, int k, int start, int* current, int depth,
                   int** result, int* result_count) {
    if (depth == k) {
        // Adaugă combinația la rezultat
        for (int i = 0; i < k; i++) {
            result[*result_count][i] = current[i];
        }
        (*result_count)++;
        return;
    }
    
    for (int i = start; i <= n; i++) {
        current[depth] = i;           // Choose
        
        combine_helper(n, k, i + 1, current, depth + 1,
                      result, result_count);  // Explore
        
        // Unchoose nu este necesar (current[depth] va fi suprascris)
    }
}

int** combine(int n, int k, int* returnSize, int** returnColumnSizes) {
    // Calculează numărul de combinații: C(n, k)
    int total = 1;
    for (int i = 0; i < k; i++) {
        total = total * (n - i) / (i + 1);
    }
    
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    
    for (int i = 0; i < total; i++) {
        result[i] = (int*)new Node());
        (*returnColumnSizes)[i] = k;
    }
    
    int* current = (int*)new Node());
    int result_count = 0;
    
    combine_helper(n, k, 1, current, 0, result, &result_count);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Combination Sum

Găsește toate combinațiile care sumă la target.

```java
public static void combination_sum_helper(int* candidates, int candidatesSize, int target,
                          int start, int* current, int depth,
                          int** result, int* result_count, int* returnColumnSizes) {
    if (target == 0) {
        result[*result_count] = (int*)new Node());
        for (int i = 0; i < depth; i++) {
            result[*result_count][i] = current[i];
        }
        returnColumnSizes[*result_count] = depth;
        (*result_count)++;
        return;
    }
    
    if (target < 0) {
        return;
    }
    
    for (int i = start; i < candidatesSize; i++) {
        current[depth] = candidates[i];  // Choose
        
        combination_sum_helper(candidates, candidatesSize, target - candidates[i],
                              i, current, depth + 1,
                              result, result_count, returnColumnSizes);  // Explore
        
        // Unchoose nu este necesar
    }
}

int** combination_sum(int* candidates, int candidatesSize, int target,
                     int* returnSize, int** returnColumnSizes) {
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    int* current = (int*)new Node());
    int result_count = 0;
    
    combination_sum_helper(candidates, candidatesSize, target, 0, current, 0,
                          result, &result_count, *returnColumnSizes);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Combinations**: O(C(n, k) * k) timp
- **Combination Sum**: O(2^n) worst case
- **Spațiu**: O(k) pentru call stack

### Exemple din Viața Reală

1. **Combinations**: Toate combinațiile
2. **Combination sum**: Găsește sume țintă
3. **Selection**: Selecție optimă

## 🎯 Concepte Cheie

1. **Backtracking**: Choose-Explore-Unchoose
2. **Start index**: Evită duplicate-uri
3. **O(C(n, k))**: Eficient pentru combinații
4. **Complete**: Găsește toate combinațiile

## 📝 Exemple Practice

```java
// Combination Sum II (fără duplicate)
public static void combination_sum_ii_helper(int* candidates, int candidatesSize, int target,
                               int start, int* current, int depth,
                               int** result, int* result_count, int* returnColumnSizes) {
    if (target == 0) {
        result[*result_count] = (int*)new Node());
        for (int i = 0; i < depth; i++) {
            result[*result_count][i] = current[i];
        }
        returnColumnSizes[*result_count] = depth;
        (*result_count)++;
        return;
    }
    
    for (int i = start; i < candidatesSize; i++) {
        if (i > start && candidates[i] == candidates[i - 1]) {
            continue;  // Skip duplicate
        }
        
        if (candidates[i] > target) {
            break;
        }
        
        current[depth] = candidates[i];
        combination_sum_ii_helper(candidates, candidatesSize, target - candidates[i],
                                 i + 1, current, depth + 1,
                                 result, result_count, returnColumnSizes);
    }
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Permutations (Day 177)
- Concepte următoare: Backtracking - Subsets (Day 179)

## 💻 Probleme LeetCode

- [Combinations](https://leetcode.com/problems/combinations/)
- [Combination Sum](https://leetcode.com/problems/combination-sum/)
