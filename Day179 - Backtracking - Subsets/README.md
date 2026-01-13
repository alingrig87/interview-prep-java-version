# Day 179 - Backtracking: Subsets

## 📚 Teorie

### Subsets cu Backtracking

Găsește toate subset-urile unui array folosind backtracking.

### Analogie din Viața Reală

Imaginează-ți că **alegi elemente**:
- Ai n elemente
- Vrei toate combinațiile posibile (inclusiv subset-ul gol)
- Rezultatul: toate subset-urile

### Problema

**Subsets**: Găsește toate subset-urile unui array.

### Soluție Backtracking

```java
public static void subsets_helper(int* nums, int n, int start, int* current, int depth,
                   int** result, int* result_count, int* returnColumnSizes) {
    // Adaugă subset-ul curent
    result[*result_count] = (int*)new Node());
    for (int i = 0; i < depth; i++) {
        result[*result_count][i] = current[i];
    }
    returnColumnSizes[*result_count] = depth;
    (*result_count)++;
    
    for (int i = start; i < n; i++) {
        current[depth] = nums[i];  // Choose
        
        subsets_helper(nums, n, i + 1, current, depth + 1,
                      result, result_count, returnColumnSizes);  // Explore
        
        // Unchoose nu este necesar
    }
}

int** subsets(int* nums, int n, int* returnSize, int** returnColumnSizes) {
    int total = 1 << n;  // 2^n subset-uri
    
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    int* current = (int*)new Node());
    int result_count = 0;
    
    subsets_helper(nums, n, 0, current, 0, result, &result_count, *returnColumnSizes);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Subsets II (cu Duplicate)

```java
public static int compare_int(const void* a, const void* b) {
    return *(int*)a - *(int*)b;
}

public static void subsets_ii_helper(int* nums, int n, int start, int* current, int depth,
                      int** result, int* result_count, int* returnColumnSizes) {
    result[*result_count] = (int*)new Node());
    for (int i = 0; i < depth; i++) {
        result[*result_count][i] = current[i];
    }
    returnColumnSizes[*result_count] = depth;
    (*result_count)++;
    
    for (int i = start; i < n; i++) {
        if (i > start && nums[i] == nums[i - 1]) {
            continue;  // Skip duplicate
        }
        
        current[depth] = nums[i];
        subsets_ii_helper(nums, n, i + 1, current, depth + 1,
                         result, result_count, returnColumnSizes);
    }
}

int** subsets_with_dup(int* nums, int n, int* returnSize, int** returnColumnSizes) {
    qsort(nums, n, sizeof(int), compare_int);
    
    int total = 1 << n;
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    int* current = (int*)new Node());
    int result_count = 0;
    
    subsets_ii_helper(nums, n, 0, current, 0, result, &result_count, *returnColumnSizes);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Timp**: O(2^n * n) - 2^n subset-uri, fiecare cu n elemente
- **Spațiu**: O(n) pentru call stack + O(2^n * n) pentru rezultate

### Exemple din Viața Reală

1. **Subsets**: Toate subset-urile
2. **Power set**: Mulțimea părților
3. **Combinatorică**: Numără combinații

## 🎯 Concepte Cheie

1. **Backtracking**: Choose-Explore-Unchoose
2. **2^n subset-uri**: Exponential
3. **Start index**: Evită duplicate-uri
4. **Complete**: Găsește toate subset-urile

## 📝 Exemple Practice

```java
// Subset Sum (găsește subset-uri cu sumă țintă)
public static void subset_sum_helper(int* nums, int n, int target, int start,
                      int* current, int depth, int current_sum,
                      int** result, int* result_count, int* returnColumnSizes) {
    if (current_sum == target) {
        result[*result_count] = (int*)new Node());
        for (int i = 0; i < depth; i++) {
            result[*result_count][i] = current[i];
        }
        returnColumnSizes[*result_count] = depth;
        (*result_count)++;
        return;
    }
    
    if (current_sum > target) {
        return;
    }
    
    for (int i = start; i < n; i++) {
        current[depth] = nums[i];
        subset_sum_helper(nums, n, target, i + 1, current, depth + 1,
                         current_sum + nums[i], result, result_count, returnColumnSizes);
    }
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Combinations (Day 178)
- Concepte următoare: Backtracking - N-Queens (Day 180)

## 💻 Probleme LeetCode

- [Subsets](https://leetcode.com/problems/subsets/)
- [Subsets II](https://leetcode.com/problems/subsets-ii/)
