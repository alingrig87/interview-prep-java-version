# Day 160 - Recapitulare DP 1D

## 📚 Teorie

### Recapitulare Completă 1D Dynamic Programming

Recapitulează toate conceptele și pattern-urile învățate pentru 1D DP.

### Pattern-uri Cheie

#### 1. Linear DP
- **Climbing Stairs**: dp[i] = dp[i-1] + dp[i-2]
- **House Robber**: dp[i] = max(dp[i-1], dp[i-2] + nums[i])
- **Fibonacci**: dp[i] = dp[i-1] + dp[i-2]

#### 2. Knapsack-like
- **Coin Change**: dp[i] = min(dp[i], dp[i-coins[j]] + 1)
- **Perfect Squares**: dp[i] = min(dp[i], dp[i-j²] + 1)

#### 3. LIS Pattern
- **Longest Increasing Subsequence**: dp[i] = max(dp[j] + 1) pentru j < i

#### 4. String DP
- **Decode Ways**: dp[i] = dp[i-1] + dp[i-2] (cu condiții)
- **Word Break**: dp[i] = true dacă există cuvânt care se termină la i

### Top-down vs Bottom-up

| Abordare | Caracteristici | Când să Folosești |
|----------|---------------|-------------------|
| **Top-down** | Recursiv, memoization | Problema natural recursivă |
| **Bottom-up** | Iterativ, tabulation | Performanță maximă |

### Optimizări Spațiu

- **O(n) → O(1)**: Când depinde doar de ultimele k valori
- **O(n) → O(k)**: Când depinde de o fereastră glisantă

### Probleme Rezolvate

1. ✅ Climbing Stairs
2. ✅ House Robber
3. ✅ Coin Change
4. ✅ Longest Increasing Subsequence
5. ✅ Decode Ways
6. ✅ Word Break
7. ✅ Perfect Squares
8. ✅ Probleme complexe

### Exemple din Viața Reală

1. **Optimizare**: Găsește soluții optime
2. **Combinatorică**: Numără combinații
3. **Scheduling**: Planificare optimă
4. **String processing**: Procesare string-uri

## 🎯 Concepte Cheie

1. **DP patterns**: Diverse pattern-uri
2. **Memoization**: Evită recalculări
3. **Tabulation**: Construiește iterativ
4. **Optimizare**: Reduce spațiul

## 📝 Exemple Practice

```java
// Recapitulare: Toate pattern-urile
public static void recapitulare_1d_dp() {
    // 1. Climbing Stairs
    int stairs = climbing_stairs_bottom_up(5);
    
    // 2. House Robber
    int[] houses = {2, 7, 9, 3, 1};
    int robber = house_robber_bottom_up(houses, 5);
    
    // 3. Coin Change
    int[] coins = {1, 3, 4};
    int change = coin_change_bottom_up(coins, 3, 6);
    
    // 4. LIS
    int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
    int lis = length_of_LIS(nums, 8);
    
    // 5. Decode Ways
    int ways = num_decode_ways("226");
    
    System.out.println("Climbing Stairs: %d\n" + stairs);
    System.out.println("House Robber: %d\n" + robber);
    System.out.println("Coin Change: %d\n" + change);
    System.out.println("LIS: %d\n" + lis);
    System.out.println("Decode Ways: %d\n" + ways);
}
```

## 🔗 Legături

- Concepte anterioare: DP - 1D DP Probleme Complexe (Day 159)
- Concepte următoare: DP - 2D DP Introducere (Day 161)

## 💻 Probleme LeetCode

- [All 1D DP Problems](https://leetcode.com/tag/dynamic-programming/)
