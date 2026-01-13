# Day 167 - DP: Knapsack 0-1 Implementare

## 📚 Teorie

### Implementare Completă 0-1 Knapsack

Implementează complet problema 0-1 Knapsack cu toate optimizările.

### Analogie din Viața Reală

Imaginează-ți că **implementezi un sistem de optimizare**:
- Calculezi valoarea maximă
- Găsești obiectele selectate
- Optimizezi spațiul
- Rezultatul: implementare completă

### Implementare Completă

```java
typedef struct {
    int* weights;
    int* values;
    int n;
    int capacity;
} Knapsack;

public static int knapsack_0_1(Knapsack* k) {
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= k.n; i++) {
        dp[i] = (int*)calloc((k.capacity + 1), sizeof(int));
    }
    
    for (int i = 1; i <= k.n; i++) {
        for (int w = 1; w <= k.capacity; w++) {
            dp[i][w] = dp[i - 1][w];
            
            if (k.weights[i - 1] <= w) {
                int include = k.values[i - 1] + dp[i - 1][w - k.weights[i - 1]];
                if (include > dp[i][w]) {
                    dp[i][w] = include;
                }
            }
        }
    }
    
    int result = dp[k.n][k.capacity];
    // Cleanup
    return result;
}
```

### Optimizare Spațiu (1D)

```java
public static int knapsack_0_1_optimizat(Knapsack* k) {
    int* dp = (int*)calloc((k.capacity + 1), sizeof(int));
    
    for (int i = 0; i < k.n; i++) {
        // Iterează invers pentru a evita suprascrierea
        for (int w = k.capacity; w >= k.weights[i]; w--) {
            int include = k.values[i] + dp[w - k.weights[i]];
            if (include > dp[w]) {
                dp[w] = include;
            }
        }
    }
    
    int result = dp[k.capacity];
    // Garbage collector eliberează automat;
    return result;
}
```

### Reconstrucție Obiecte

```java
public static void knapsack_reconstruct(Knapsack* k, int* selected, int* num_selected) {
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= k.n; i++) {
        dp[i] = (int*)calloc((k.capacity + 1), sizeof(int));
    }
    
    // Calculează dp
    for (int i = 1; i <= k.n; i++) {
        for (int w = 1; w <= k.capacity; w++) {
            dp[i][w] = dp[i - 1][w];
            if (k.weights[i - 1] <= w) {
                int include = k.values[i - 1] + dp[i - 1][w - k.weights[i - 1]];
                if (include > dp[i][w]) {
                    dp[i][w] = include;
                }
            }
        }
    }
    
    // Reconstruiește
    *num_selected = 0;
    int w = k.capacity;
    for (int i = k.n; i > 0; i--) {
        if (dp[i][w] != dp[i - 1][w]) {
            selected[(*num_selected)++] = i - 1;
            w -= k.weights[i - 1];
        }
    }
    
    // Cleanup
}
```

### Complexitate

- **2D DP**: O(n * capacity) timp, O(n * capacity) spațiu
- **Optimizat**: O(n * capacity) timp, O(capacity) spațiu

### Exemple din Viața Reală

1. **Knapsack**: Optimizare selecție
2. **Resource allocation**: Alocare resurse
3. **Investment**: Investiții optime

## 🎯 Concepte Cheie

1. **2D DP**: Implementare completă
2. **1D optimization**: Reduce spațiul
3. **Reconstruction**: Găsește obiectele
4. **O(n * capacity)**: Eficient

## 📝 Exemple Practice

```java
// Knapsack cu limită de obiecte
public static int knapsack_with_limit(int* weights, int* values, int n, 
                        int capacity, int max_items) {
    int*** dp = (int***)new Node() * sizeof(int**));
    for (int i = 0; i <= n; i++) {
        dp[i] = (int**)new Node() * sizeof(int*));
        for (int w = 0; w <= capacity; w++) {
            dp[i][w] = (int*)calloc((max_items + 1), sizeof(int));
        }
    }
    
    for (int i = 1; i <= n; i++) {
        for (int w = 1; w <= capacity; w++) {
            for (int count = 1; count <= max_items; count++) {
                dp[i][w][count] = dp[i - 1][w][count];
                
                if (weights[i - 1] <= w) {
                    int include = values[i - 1] + dp[i - 1][w - weights[i - 1]][count - 1];
                    if (include > dp[i][w][count]) {
                        dp[i][w][count] = include;
                    }
                }
            }
        }
    }
    
    int result = dp[n][capacity][max_items];
    // Cleanup
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - Knapsack 0-1 Teorie (Day 166)
- Concepte următoare: DP - Knapsack Variante (Day 168)

## 💻 Probleme LeetCode

- [0-1 Knapsack Implementation](https://www.geeksforgeeks.org/0-1-knapsack-problem-dp-10/)
