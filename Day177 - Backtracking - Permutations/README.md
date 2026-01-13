# Day 177 - Backtracking: Permutations

## 📚 Teorie

### Permutări cu Backtracking

Găsește toate permutările unui array folosind backtracking.

### Analogie din Viața Reală

Imaginează-ți că **aranjezi obiecte**:
- Ai n obiecte
- Vrei toate aranjamentele posibile
- Rezultatul: toate permutările

### Problema

**Permutations**: Găsește toate permutările unui array.

### Soluție Backtracking

```java
public static void permute_helper(int* nums, int n, int* current, int depth,
                   int* used, int** result, int* result_count) {
    if (depth == n) {
        // Adaugă permutarea la rezultat
        for (int i = 0; i < n; i++) {
            result[*result_count][i] = current[i];
        }
        (*result_count)++;
        return;
    }
    
    for (int i = 0; i < n; i++) {
        if (!used[i]) {
            used[i] = 1;              // Choose
            current[depth] = nums[i];
            
            permute_helper(nums, n, current, depth + 1, 
                         used, result, result_count);  // Explore
            
            used[i] = 0;              // Unchoose (backtrack)
        }
    }
}

int** permute(int* nums, int n, int* returnSize, int** returnColumnSizes) {
    int total = 1;
    for (int i = 1; i <= n; i++) {
        total *= i;  // n!
    }
    
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    
    for (int i = 0; i < total; i++) {
        result[i] = (int*)new Node());
        (*returnColumnSizes)[i] = n;
    }
    
    int* current = (int*)new Node());
    int* used = (int*)calloc(n, sizeof(int));
    int result_count = 0;
    
    permute_helper(nums, n, current, 0, used, result, &result_count);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return result;
}
```

### Permutări cu Duplicate

```java
public static int compare_int(const void* a, const void* b) {
    return *(int*)a - *(int*)b;
}

public static void permute_unique_helper(int* nums, int n, int* current, int depth,
                          int* used, int** result, int* result_count) {
    if (depth == n) {
        for (int i = 0; i < n; i++) {
            result[*result_count][i] = current[i];
        }
        (*result_count)++;
        return;
    }
    
    for (int i = 0; i < n; i++) {
        if (used[i] || (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])) {
            continue;  // Skip duplicate
        }
        
        used[i] = 1;
        current[depth] = nums[i];
        
        permute_unique_helper(nums, n, current, depth + 1,
                            used, result, result_count);
        
        used[i] = 0;
    }
}

int** permute_unique(int* nums, int n, int* returnSize, int** returnColumnSizes) {
    // Sortează pentru a gestiona duplicate-urile
    qsort(nums, n, sizeof(int), compare_int);
    
    // Similar cu permute dar cu verificare duplicate
    // ...
}
```

### Complexitate

- **Timp**: O(n! * n) - n! permutări, fiecare cu n elemente
- **Spațiu**: O(n) pentru call stack + O(n! * n) pentru rezultate

### Exemple din Viața Reală

1. **Permutări**: Toate aranjamentele
2. **Anagrame**: Toate anagramele
3. **Combinatorică**: Numără combinații

## 🎯 Concepte Cheie

1. **Backtracking**: Choose-Explore-Unchoose
2. **Used array**: Evită reutilizarea
3. **O(n!)**: Exponential
4. **Complete**: Găsește toate permutările

## 📝 Exemple Practice

```java
// Next Permutation (fără backtracking, algoritm eficient)
public static void next_permutation(int* nums, int n) {
    int i = n - 2;
    while (i >= 0 && nums[i] >= nums[i + 1]) {
        i--;
    }
    
    if (i >= 0) {
        int j = n - 1;
        while (nums[j] <= nums[i]) {
            j--;
        }
        // Swap
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    
    // Reverse de la i+1 la final
    int left = i + 1, right = n - 1;
    while (left < right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
        left++;
        right--;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Introducere (Day 176)
- Concepte următoare: Backtracking - Combinations (Day 178)

## 💻 Probleme LeetCode

- [Permutations](https://leetcode.com/problems/permutations/)
- [Permutations II](https://leetcode.com/problems/permutations-ii/)
