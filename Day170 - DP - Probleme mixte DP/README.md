# Day 170 - DP: Probleme Mixte DP

## 📚 Teorie

### Probleme Mixte cu Dynamic Programming

Rezolvă probleme diverse care combină multiple concepte DP.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple pattern-uri
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Best Time to Buy and Sell Stock

Găsește profitul maxim din tranzacții de acțiuni.

```java
public static int max_profit(int* prices, int n) {
    if (n <= 1) {
        return 0;
    }
    
    int min_price = prices[0];
    int max_profit = 0;
    
    for (int i = 1; i < n; i++) {
        if (prices[i] < min_price) {
            min_price = prices[i];
        } else {
            int profit = prices[i] - min_price;
            if (profit > max_profit) {
                max_profit = profit;
            }
        }
    }
    
    return max_profit;
}
```

### 2. Best Time to Buy and Sell Stock II (Multiple Transactions)

```java
public static int max_profit_multiple(int* prices, int n) {
    int profit = 0;
    
    for (int i = 1; i < n; i++) {
        if (prices[i] > prices[i - 1]) {
            profit += prices[i] - prices[i - 1];
        }
    }
    
    return profit;
}
```

### 3. Best Time to Buy and Sell Stock III (At Most 2 Transactions)

```java
public static int max_profit_two_transactions(int* prices, int n) {
    if (n <= 1) {
        return 0;
    }
    
    int* left_profit = (int*)new Node());
    int* right_profit = (int*)new Node());
    
    // Profit maxim de la 0 la i
    int min_price = prices[0];
    left_profit[0] = 0;
    for (int i = 1; i < n; i++) {
        min_price = (prices[i] < min_price) ? prices[i] : min_price;
        left_profit[i] = (left_profit[i - 1] > prices[i] - min_price) ?
                        left_profit[i - 1] : prices[i] - min_price;
    }
    
    // Profit maxim de la i la n-1
    int max_price = prices[n - 1];
    right_profit[n - 1] = 0;
    for (int i = n - 2; i >= 0; i--) {
        max_price = (prices[i] > max_price) ? prices[i] : max_price;
        right_profit[i] = (right_profit[i + 1] > max_price - prices[i]) ?
                         right_profit[i + 1] : max_price - prices[i];
    }
    
    int max_total = 0;
    for (int i = 0; i < n; i++) {
        int total = left_profit[i] + right_profit[i];
        if (total > max_total) {
            max_total = total;
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return max_total;
}
```

### 4. Paint House

Găsește costul minim de vopsire a caselor.

```java
public static int min_cost_paint_house(int** costs, int costsSize, int* costsColSize) {
    int n = costsSize;
    int** dp = (int**)new Node());
    for (int i = 0; i < n; i++) {
        dp[i] = (int*)new Node());
    }
    
    dp[0][0] = costs[0][0];
    dp[0][1] = costs[0][1];
    dp[0][2] = costs[0][2];
    
    for (int i = 1; i < n; i++) {
        dp[i][0] = costs[i][0] + ((dp[i - 1][1] < dp[i - 1][2]) ? 
                                  dp[i - 1][1] : dp[i - 1][2]);
        dp[i][1] = costs[i][1] + ((dp[i - 1][0] < dp[i - 1][2]) ? 
                                  dp[i - 1][0] : dp[i - 1][2]);
        dp[i][2] = costs[i][2] + ((dp[i - 1][0] < dp[i - 1][1]) ? 
                                  dp[i - 1][0] : dp[i - 1][1]);
    }
    
    int result = ((dp[n - 1][0] < dp[n - 1][1]) ?
                 ((dp[n - 1][0] < dp[n - 1][2]) ? dp[n - 1][0] : dp[n - 1][2]) :
                 ((dp[n - 1][1] < dp[n - 1][2]) ? dp[n - 1][1] : dp[n - 1][2]));
    
    // Cleanup
    return result;
}
```

### Complexitate

- **Stock I**: O(n) timp, O(1) spațiu
- **Stock II**: O(n) timp, O(1) spațiu
- **Stock III**: O(n) timp, O(n) spațiu
- **Paint House**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Stock trading**: Optimizare tranzacții
2. **Paint house**: Optimizare costuri
3. **Multiple patterns**: Combină pattern-uri

## 🎯 Concepte Cheie

1. **Multiple patterns**: Combină pattern-uri
2. **Optimizare**: Găsește soluții eficiente
3. **O(n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Paint House II (k culori)
public static int min_cost_paint_house_ii(int** costs, int costsSize, int* costsColSize, int k) {
    int n = costsSize;
    int** dp = (int**)new Node());
    for (int i = 0; i < n; i++) {
        dp[i] = (int*)new Node());
    }
    
    for (int j = 0; j < k; j++) {
        dp[0][j] = costs[0][j];
    }
    
    for (int i = 1; i < n; i++) {
        for (int j = 0; j < k; j++) {
            int min_prev = INT_MAX;
            for (int prev = 0; prev < k; prev++) {
                if (prev != j && dp[i - 1][prev] < min_prev) {
                    min_prev = dp[i - 1][prev];
                }
            }
            dp[i][j] = costs[i][j] + min_prev;
        }
    }
    
    int result = INT_MAX;
    for (int j = 0; j < k; j++) {
        if (dp[n - 1][j] < result) {
            result = dp[n - 1][j];
        }
    }
    
    // Cleanup
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - Probleme Knapsack (Day 169)
- Concepte următoare: Greedy - Introducere Concept (Day 171)

## 💻 Probleme LeetCode

- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
- [Paint House](https://leetcode.com/problems/paint-house/)
