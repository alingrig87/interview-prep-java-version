# Day 168 - DP: Knapsack Variante

## 📚 Teorie

### Variante ale Problemei Knapsack

Învață diferite variante ale problemei Knapsack: unbounded, fractional, etc.

### Analogie din Viața Reală

Imaginează-ți **diferite scenarii de optimizare**:
- Poți lua același obiect de mai multe ori
- Poți lua fracțiuni din obiecte
- Rezultatul: variante flexibile

### 1. Unbounded Knapsack

Poți lua același obiect de mai multe ori.

```java
public static int unbounded_knapsack(int* weights, int* values, int n, int capacity) {
    int* dp = (int*)calloc((capacity + 1), sizeof(int));
    
    for (int w = 1; w <= capacity; w++) {
        for (int i = 0; i < n; i++) {
            if (weights[i] <= w) {
                int include = values[i] + dp[w - weights[i]];
                if (include > dp[w]) {
                    dp[w] = include;
                }
            }
        }
    }
    
    int result = dp[capacity];
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Fractional Knapsack (Greedy)

Poți lua fracțiuni din obiecte (nu este DP, este Greedy).

```java
typedef struct {
    int weight;
    int value;
    double ratio;
} Item;

public static int compare_items(const void* a, const void* b) {
    Item* item_a = (Item*)a;
    Item* item_b = (Item*)b;
    if (item_b.ratio > item_a.ratio) return 1;
    if (item_b.ratio < item_a.ratio) return -1;
    return 0;
}

double fractional_knapsack(int* weights, int* values, int n, int capacity) {
    Item* items = (Item*)new Node());
    
    for (int i = 0; i < n; i++) {
        items[i].weight = weights[i];
        items[i].value = values[i];
        items[i].ratio = (double)values[i] / weights[i];
    }
    
    qsort(items, n, sizeof(Item), compare_items);
    
    double total_value = 0.0;
    int remaining = capacity;
    
    for (int i = 0; i < n && remaining > 0; i++) {
        if (items[i].weight <= remaining) {
            total_value += items[i].value;
            remaining -= items[i].weight;
        } else {
            total_value += items[i].ratio * remaining;
            remaining = 0;
        }
    }
    
    // Garbage collector eliberează automat;
    return total_value;
}
```

### 3. Subset Sum

Verifică dacă există un subset cu suma țintă.

```java
public static int subset_sum(int* nums, int n, int target) {
    int* dp = (int*)calloc((target + 1), sizeof(int));
    dp[0] = 1;  // Suma 0 este întotdeauna posibilă
    
    for (int i = 0; i < n; i++) {
        for (int j = target; j >= nums[i]; j--) {
            dp[j] |= dp[j - nums[i]];
        }
    }
    
    int result = dp[target];
    // Garbage collector eliberează automat;
    return result;
}
```

### 4. Partition Equal Subset Sum

Verifică dacă array-ul poate fi împărțit în două subset-uri cu sume egale.

```java
public static int can_partition(int* nums, int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        sum += nums[i];
    }
    
    if (sum % 2 != 0) {
        return 0;
    }
    
    int target = sum / 2;
    return subset_sum(nums, n, target);
}
```

### Complexitate

- **Unbounded Knapsack**: O(n * capacity) timp, O(capacity) spațiu
- **Fractional Knapsack**: O(n log n) timp (sortare)
- **Subset Sum**: O(n * target) timp, O(target) spațiu

### Exemple din Viața Reală

1. **Unbounded**: Poți lua același obiect de mai multe ori
2. **Fractional**: Poți lua fracțiuni
3. **Subset Sum**: Găsește subset-uri cu sumă specifică

## 🎯 Concepte Cheie

1. **Unbounded**: Același obiect de mai multe ori
2. **Fractional**: Fracțiuni din obiecte
3. **Subset Sum**: Găsește subset-uri
4. **O(n * capacity)**: Eficient

## 📝 Exemple Practice

```java
// Count Subset Sum (numără subset-urile cu sumă țintă)
public static int count_subset_sum(int* nums, int n, int target) {
    int* dp = (int*)calloc((target + 1), sizeof(int));
    dp[0] = 1;
    
    for (int i = 0; i < n; i++) {
        for (int j = target; j >= nums[i]; j--) {
            dp[j] += dp[j - nums[i]];
        }
    }
    
    int result = dp[target];
    // Garbage collector eliberează automat;
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - Knapsack 0-1 Implementare (Day 167)
- Concepte următoare: DP - Probleme Knapsack (Day 169)

## 💻 Probleme LeetCode

- [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/)
- [Coin Change](https://leetcode.com/problems/coin-change/) (Unbounded)
