# Day 191 - Probleme Interviu: Google Style

## 📚 Teorie

### Probleme în Stilul Google

Rezolvă probleme care reflectă stilul și dificultatea interviurilor de la Google.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu Google**:
- Primești probleme complexe
- Trebuie să gândești algoritmic
- Optimizezi soluțiile
- Rezultatul: succes la interviu

### 1. Longest Substring Without Repeating Characters

Găsește lungimea celei mai lungi subsecvențe fără caractere duplicate.

```java
public static int length_of_longest_substring(char* s) {
    int len = strlen(s);
    int* last_index = (int*)new Node());
    for (int i = 0; i < 256; i++) {
        last_index[i] = -1;
    }
    
    int max_len = 0;
    int start = 0;
    
    for (int end = 0; end < len; end++) {
        if (last_index[s[end]] >= start) {
            start = last_index[s[end]] + 1;
        }
        
        last_index[s[end]] = end;
        max_len = (max_len > end - start + 1) ? max_len : end - start + 1;
    }
    
    // Garbage collector eliberează automat;
    return max_len;
}
```

### 2. Merge Intervals

Combină intervale care se suprapun.

```java
typedef struct {
    int start;
    int end;
} Interval;

public static int compare_intervals(const void* a, const void* b) {
    Interval* int_a = (Interval*)a;
    Interval* int_b = (Interval*)b;
    return int_a.start - int_b.start;
}

Interval* merge_intervals(Interval* intervals, int intervalsSize, int* returnSize) {
    if (intervalsSize == 0) {
        *returnSize = 0;
        return null;
    }
    
    qsort(intervals, intervalsSize, sizeof(Interval), compare_intervals);
    
    Interval* result = (Interval*)new Node());
    *returnSize = 0;
    
    result[(*returnSize)++] = intervals[0];
    
    for (int i = 1; i < intervalsSize; i++) {
        if (intervals[i].start <= result[*returnSize - 1].end) {
            result[*returnSize - 1].end = 
                (result[*returnSize - 1].end > intervals[i].end) ?
                result[*returnSize - 1].end : intervals[i].end;
        } else {
            result[(*returnSize)++] = intervals[i];
        }
    }
    
    return result;
}
```

### 3. Spiral Matrix

Parcurge o matrice în spirală.

```java
int* spiral_order(int** matrix, int m, int* n, int* returnSize) {
    *returnSize = m * n[0];
    int* result = (int*)new Node() * sizeof(int));
    
    int top = 0, bottom = m - 1, left = 0, right = n[0] - 1;
    int index = 0;
    
    while (top <= bottom && left <= right) {
        // Dreapta
        for (int j = left; j <= right; j++) {
            result[index++] = matrix[top][j];
        }
        top++;
        
        // Jos
        for (int i = top; i <= bottom; i++) {
            result[index++] = matrix[i][right];
        }
        right--;
        
        if (top <= bottom) {
            // Stânga
            for (int j = right; j >= left; j--) {
                result[index++] = matrix[bottom][j];
            }
            bottom--;
        }
        
        if (left <= right) {
            // Sus
            for (int i = bottom; i >= top; i--) {
                result[index++] = matrix[i][left];
            }
            left++;
        }
    }
    
    return result;
}
```

### 4. Group Anagrams

Grupă anagramele împreună.

```java
public static int compare_strings(const void* a, const void* b) {
    return strcmp(*(char**)a, *(char**)b);
}

char*** group_anagrams(char** strs, int strsSize, int* returnSize, int** returnColumnSizes) {
    // Sortează fiecare string și grupează după versiunea sortată
    // Implementare complexă cu hash map
    // ...
}
```

### Complexitate

- **Longest Substring**: O(n) timp, O(1) spațiu
- **Merge Intervals**: O(n log n) timp, O(n) spațiu
- **Spiral Matrix**: O(m * n) timp, O(1) spațiu extra
- **Group Anagrams**: O(n * k log k) timp unde k = lungime medie

### Exemple din Viața Reală

1. **Longest substring**: Găsește subsecvențe unice
2. **Merge intervals**: Combină intervale
3. **Spiral matrix**: Parcurgere matrice
4. **Group anagrams**: Grupare anagrame

## 🎯 Concepte Cheie

1. **Probleme Google**: Stil și dificultate
2. **Optimizare**: Găsește soluții eficiente
3. **O(n) sau O(n log n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Rotate Image
public static void rotate_image(int** matrix, int n) {
    // Transpose
    for (int i = 0; i < n; i++) {
        for (int j = i; j < n; j++) {
            int temp = matrix[i][j];
            matrix[i][j] = matrix[j][i];
            matrix[j][i] = temp;
        }
    }
    
    // Reverse fiecare rând
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n / 2; j++) {
            int temp = matrix[i][j];
            matrix[i][j] = matrix[i][n - 1 - j];
            matrix[i][n - 1 - j] = temp;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Mixte - Interviuri Reale (Day 190)
- Concepte următoare: Probleme Interviu - Facebook Style (Day 192)

## 💻 Probleme LeetCode

- [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [Merge Intervals](https://leetcode.com/problems/merge-intervals/)
