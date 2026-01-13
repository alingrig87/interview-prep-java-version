# Day 156 - DP: 1D DP Coin Change

## 📚 Teorie

### Coin Change cu Dynamic Programming

Găsește numărul minim de monede necesare pentru a face o sumă dată.

### Analogie din Viața Reală

Imaginează-ți că **schimbi bani**:
- Ai monede de diferite valori
- Vrei să faci o sumă cu număr minim de monede
- Rezultatul: combinație optimă

### Problema

**Coin Change**: Găsește numărul minim de monede necesare pentru a face suma `amount`.

### Soluție Recursivă

```java
public static int coin_change_recursiv(int* coins, int coinsSize, int amount) {
    if (amount == 0) {
        return 0;
    }
    
    if (amount < 0) {
        return -1;  // Imposibil
    }
    
    int min_coins = INT_MAX;
    for (int i = 0; i < coinsSize; i++) {
        int result = coin_change_recursiv(coins, coinsSize, amount - coins[i]);
        if (result != -1 && result < min_coins) {
            min_coins = result + 1;
        }
    }
    
    return (min_coins == INT_MAX) ? -1 : min_coins;
}
```

### Soluție cu Memoization

```java
public static int coin_change_memoization(int* coins, int coinsSize, int amount, int* memo) {
    if (amount == 0) {
        return 0;
    }
    
    if (amount < 0) {
        return -1;
    }
    
    if (memo[amount] != -2) {
        return memo[amount];
    }
    
    int min_coins = INT_MAX;
    for (int i = 0; i < coinsSize; i++) {
        int result = coin_change_memoization(coins, coinsSize, amount - coins[i], memo);
        if (result != -1 && result < min_coins) {
            min_coins = result + 1;
        }
    }
    
    memo[amount] = (min_coins == INT_MAX) ? -1 : min_coins;
    return memo[amount];
}

public static int coin_change(int* coins, int coinsSize, int amount) {
    int* memo = (int*)new Node() * sizeof(int));
    for (int i = 0; i <= amount; i++) {
        memo[i] = -2;  // -2 = necalculat
    }
    
    int result = coin_change_memoization(coins, coinsSize, amount, memo);
    // Garbage collector eliberează automat;
    return result;
}
```

### Soluție Bottom-Up

```java
public static int coin_change_bottom_up(int* coins, int coinsSize, int amount) {
    int* dp = (int*)new Node() * sizeof(int));
    
    // Inițializează cu o valoare mare
    for (int i = 1; i <= amount; i++) {
        dp[i] = amount + 1;  // Imposibil inițial
    }
    dp[0] = 0;
    
    for (int i = 1; i <= amount; i++) {
        for (int j = 0; j < coinsSize; j++) {
            if (coins[j] <= i) {
                dp[i] = (dp[i] < dp[i - coins[j]] + 1) ? 
                        dp[i] : dp[i - coins[j]] + 1;
            }
        }
    }
    
    int result = (dp[amount] > amount) ? -1 : dp[amount];
    // Garbage collector eliberează automat;
    return result;
}
```

### Pattern DP

- **dp[i]**: Numărul minim de monede pentru suma i
- **dp[i] = min(dp[i], dp[i - coins[j]] + 1)** pentru toate monedele
- **Base case**: dp[0] = 0

### Complexitate

- **Recursiv**: O(amount^coinsSize) timp
- **Memoization**: O(amount * coinsSize) timp, O(amount) spațiu
- **Bottom-up**: O(amount * coinsSize) timp, O(amount) spațiu

### Exemple din Viața Reală

1. **Coin change**: Schimb bani optim
2. **Minimum coins**: Număr minim de monede
3. **Optimization**: Optimizare combinații

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i] = min(dp[i], dp[i-coins[j]] + 1)
2. **Multiple choices**: Pentru fiecare monedă
3. **O(amount * coinsSize)**: Eficient
4. **Unbounded**: Poți folosi aceeași monedă de mai multe ori

## 📝 Exemple Practice

```java
// Coin Change - numărul de moduri (nu minim)
public static int coin_change_ways(int* coins, int coinsSize, int amount) {
    int* dp = (int*)calloc((amount + 1), sizeof(int));
    dp[0] = 1;  // O modalitate de a face 0
    
    for (int i = 0; i < coinsSize; i++) {
        for (int j = coins[i]; j <= amount; j++) {
            dp[j] += dp[j - coins[i]];
        }
    }
    
    int result = dp[amount];
    // Garbage collector eliberează automat;
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 1D DP House Robber (Day 155)
- Concepte următoare: DP - 1D DP Longest Increasing Subsequence (Day 157)

## 💻 Probleme LeetCode

- [Coin Change](https://leetcode.com/problems/coin-change/)
- [Coin Change 2](https://leetcode.com/problems/coin-change-2/)
