# Day 169 - DP: Probleme Knapsack

## 📚 Teorie

### Probleme Practice cu Knapsack

Rezolvă probleme practice folosind pattern-urile Knapsack.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici pattern-urile învățate
- Rezolvi probleme reale
- Optimizezi soluțiile
- Rezultatul: înțelegere profundă

### 1. Target Sum

Găsește numărul de moduri de a atribui '+' și '-' pentru a obține suma țintă.

```java
public static int find_target_sum_ways(int* nums, int n, int target) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        sum += nums[i];
    }
    
    if (target > sum || target < -sum || (target + sum) % 2 != 0) {
        return 0;
    }
    
    int subset_sum = (target + sum) / 2;
    return count_subset_sum(nums, n, subset_sum);
}
```

### 2. Last Stone Weight II

Găsește greutatea minimă posibilă a ultimului piatra.

```java
public static int last_stone_weight_ii(int* stones, int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        sum += stones[i];
    }
    
    int target = sum / 2;
    int* dp = (int*)calloc((target + 1), sizeof(int));
    dp[0] = 1;
    
    for (int i = 0; i < n; i++) {
        for (int j = target; j >= stones[i]; j--) {
            dp[j] |= dp[j - stones[i]];
        }
    }
    
    for (int j = target; j >= 0; j--) {
        if (dp[j]) {
            // Garbage collector eliberează automat;
            return sum - 2 * j;
        }
    }
    
    // Garbage collector eliberează automat;
    return 0;
}
```

### 3. Ones and Zeroes

Găsește numărul maxim de string-uri care pot fi formate cu m zerouri și n unu.

```java
public static int find_max_form(char** strs, int strsSize, int m, int n) {
    int*** dp = (int***)new Node() * sizeof(int**));
    for (int i = 0; i <= strsSize; i++) {
        dp[i] = (int**)new Node() * sizeof(int*));
        for (int j = 0; j <= m; j++) {
            dp[i][j] = (int*)calloc((n + 1), sizeof(int));
        }
    }
    
    for (int i = 1; i <= strsSize; i++) {
        int zeros = 0, ones = 0;
        for (int k = 0; strs[i - 1][k] != '\0'; k++) {
            if (strs[i - 1][k] == '0') zeros++;
            else ones++;
        }
        
        for (int j = 0; j <= m; j++) {
            for (int k = 0; k <= n; k++) {
                dp[i][j][k] = dp[i - 1][j][k];
                
                if (j >= zeros && k >= ones) {
                    int include = 1 + dp[i - 1][j - zeros][k - ones];
                    if (include > dp[i][j][k]) {
                        dp[i][j][k] = include;
                    }
                }
            }
        }
    }
    
    int result = dp[strsSize][m][n];
    // Cleanup
    return result;
}
```

### Complexitate

- **Target Sum**: O(n * sum) timp, O(sum) spațiu
- **Last Stone Weight**: O(n * sum) timp, O(sum) spațiu
- **Ones and Zeroes**: O(strsSize * m * n) timp, O(strsSize * m * n) spațiu

### Exemple din Viața Reală

1. **Target Sum**: Găsește combinații
2. **Last Stone Weight**: Optimizare greutăți
3. **Ones and Zeroes**: Optimizare resurse

## 🎯 Concepte Cheie

1. **Knapsack patterns**: Aplică pattern-urile
2. **Transformări**: Transformă probleme în Knapsack
3. **O(n * capacity)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Profitable Schemes
public static int profitable_schemes(int n, int minProfit, int* group, int groupSize,
                       int* profit, int profitSize) {
    int mod = 1000000007;
    int*** dp = (int***)new Node() * sizeof(int**));
    for (int i = 0; i <= groupSize; i++) {
        dp[i] = (int**)new Node() * sizeof(int*));
        for (int j = 0; j <= n; j++) {
            dp[i][j] = (int*)calloc((minProfit + 1), sizeof(int));
        }
    }
    
    dp[0][0][0] = 1;
    
    for (int i = 1; i <= groupSize; i++) {
        for (int j = 0; j <= n; j++) {
            for (int k = 0; k <= minProfit; k++) {
                dp[i][j][k] = dp[i - 1][j][k];
                
                if (j >= group[i - 1]) {
                    int prev_profit = (k - profit[i - 1] < 0) ? 0 : k - profit[i - 1];
                    dp[i][j][k] = (dp[i][j][k] + dp[i - 1][j - group[i - 1]][prev_profit]) % mod;
                }
            }
        }
    }
    
    int result = 0;
    for (int j = 0; j <= n; j++) {
        result = (result + dp[groupSize][j][minProfit]) % mod;
    }
    
    // Cleanup
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - Knapsack Variante (Day 168)
- Concepte următoare: DP - Probleme Mixte DP (Day 170)

## 💻 Probleme LeetCode

- [Target Sum](https://leetcode.com/problems/target-sum/)
- [Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/)
