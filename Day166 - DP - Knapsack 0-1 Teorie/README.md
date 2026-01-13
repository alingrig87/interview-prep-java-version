# Day 166 - DP: Knapsack 0-1 Teorie

## 📚 Teorie

### 0-1 Knapsack Problem

Problema rucsacului: alege obiecte cu valori și greutăți pentru a maximiza valoarea fără a depăși capacitatea.

### Analogie din Viața Reală

Imaginează-ți că **împachetezi un rucsac**:
- Ai obiecte cu valori și greutăți
- Rucsacul are o capacitate limitată
- Vrei valoarea maximă
- Rezultatul: selecție optimă

### Problema

**0-1 Knapsack**: Găsește valoarea maximă selectând obiecte (fiecare obiect poate fi luat cel mult o dată) fără a depăși capacitatea.

### Formulare

- **Input**: weights[], values[], capacity
- **Output**: Valoarea maximă posibilă
- **Constraint**: Suma greutăților ≤ capacity

### Soluție Recursivă

```java
public static int knapsack_recursiv(int* weights, int* values, int n, int capacity, int index) {
    if (index == n || capacity == 0) {
        return 0;
    }
    
    // Nu includem obiectul curent
    int exclude = knapsack_recursiv(weights, values, n, capacity, index + 1);
    
    // Includem obiectul curent (dacă este posibil)
    int include = 0;
    if (weights[index] <= capacity) {
        include = values[index] + 
                 knapsack_recursiv(weights, values, n, 
                                  capacity - weights[index], index + 1);
    }
    
    return (exclude > include) ? exclude : include;
}
```

### Soluție cu Memoization

```java
public static int knapsack_memoization(int* weights, int* values, int n, 
                        int capacity, int index, int** memo) {
    if (index == n || capacity == 0) {
        return 0;
    }
    
    if (memo[index][capacity] != -1) {
        return memo[index][capacity];
    }
    
    int exclude = knapsack_memoization(weights, values, n, capacity, index + 1, memo);
    
    int include = 0;
    if (weights[index] <= capacity) {
        include = values[index] + 
                 knapsack_memoization(weights, values, n, 
                                     capacity - weights[index], index + 1, memo);
    }
    
    memo[index][capacity] = (exclude > include) ? exclude : include;
    return memo[index][capacity];
}
```

### Soluție Bottom-Up

```java
public static int knapsack_bottom_up(int* weights, int* values, int n, int capacity) {
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= n; i++) {
        dp[i] = (int*)calloc((capacity + 1), sizeof(int));
    }
    
    for (int i = 1; i <= n; i++) {
        for (int w = 1; w <= capacity; w++) {
            // Nu includem obiectul i-1
            dp[i][w] = dp[i - 1][w];
            
            // Includem obiectul i-1 (dacă este posibil)
            if (weights[i - 1] <= w) {
                int include = values[i - 1] + dp[i - 1][w - weights[i - 1]];
                if (include > dp[i][w]) {
                    dp[i][w] = include;
                }
            }
        }
    }
    
    int result = dp[n][capacity];
    // Cleanup
    return result;
}
```

### Pattern DP

- **dp[i][w]**: Valoarea maximă folosind primele i obiecte cu capacitate w
- **dp[i][w] = max(dp[i-1][w], values[i-1] + dp[i-1][w-weights[i-1]])**
- **Base case**: dp[0][w] = 0 pentru toate w

### Complexitate

- **Recursiv**: O(2^n) timp
- **Memoization**: O(n * capacity) timp, O(n * capacity) spațiu
- **Bottom-up**: O(n * capacity) timp, O(n * capacity) spațiu

### Exemple din Viața Reală

1. **Knapsack**: Optimizare selecție
2. **Resource allocation**: Alocare resurse
3. **Investment**: Investiții optime

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i][w] = max(exclude, include)
2. **Two choices**: Includem sau nu obiectul
3. **O(n * capacity)**: Eficient
4. **0-1**: Fiecare obiect o singură dată

## 📝 Exemple Practice

```java
// Knapsack cu reconstrucție (care obiecte sunt selectate)
public static void knapsack_items(int* weights, int* values, int n, int capacity,
                    int* selected_items, int* num_selected) {
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= n; i++) {
        dp[i] = (int*)calloc((capacity + 1), sizeof(int));
    }
    
    // Calculează dp
    for (int i = 1; i <= n; i++) {
        for (int w = 1; w <= capacity; w++) {
            dp[i][w] = dp[i - 1][w];
            if (weights[i - 1] <= w) {
                int include = values[i - 1] + dp[i - 1][w - weights[i - 1]];
                if (include > dp[i][w]) {
                    dp[i][w] = include;
                }
            }
        }
    }
    
    // Reconstruiește obiectele selectate
    *num_selected = 0;
    int w = capacity;
    for (int i = n; i > 0; i--) {
        if (dp[i][w] != dp[i - 1][w]) {
            selected_items[(*num_selected)++] = i - 1;
            w -= weights[i - 1];
        }
    }
    
    // Cleanup
}
```

## 🔗 Legături

- Concepte anterioare: DP - 2D DP Probleme Complexe (Day 165)
- Concepte următoare: DP - Knapsack 0-1 Implementare (Day 167)

## 💻 Probleme LeetCode

- [0-1 Knapsack](https://www.geeksforgeeks.org/0-1-knapsack-problem-dp-10/)
