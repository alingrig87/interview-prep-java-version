# Day 154 - DP: 1D DP Climbing Stairs

## 📚 Teorie

### Climbing Stairs cu Dynamic Programming

Găsește numărul de moduri de a urca n trepte, poți face 1 sau 2 trepte odată.

### Analogie din Viața Reală

Imaginează-ți că **urci scări**:
- Poți urca 1 treaptă sau 2 trepte odată
- Vrei să știi în câte moduri poți ajunge la vârf
- Rezultatul: număr de combinații posibile

### Problema

**Climbing Stairs**: În câte moduri poți urca n trepte dacă poți face 1 sau 2 trepte odată?

### Soluție Recursivă (Ineficientă)

```java
public static int climbing_stairs_recursiv(int n) {
    if (n <= 2) {
        return n;
    }
    
    return climbing_stairs_recursiv(n - 1) + 
           climbing_stairs_recursiv(n - 2);
    // O(2^n) - ineficient!
}
```

### Soluție cu Memoization

```java
public static int climbing_stairs_memoization(int n, int* memo) {
    if (n <= 2) {
        return n;
    }
    
    if (memo[n] != -1) {
        return memo[n];
    }
    
    memo[n] = climbing_stairs_memoization(n - 1, memo) + 
              climbing_stairs_memoization(n - 2, memo);
    
    return memo[n];
}

public static int climbing_stairs(int n) {
    int* memo = (int*)new Node() * sizeof(int));
    for (int i = 0; i <= n; i++) {
        memo[i] = -1;
    }
    
    int result = climbing_stairs_memoization(n, memo);
    // Garbage collector eliberează automat;
    return result;
}
```

### Soluție Bottom-Up

```java
public static int climbing_stairs_bottom_up(int n) {
    if (n <= 2) {
        return n;
    }
    
    int* dp = (int*)new Node() * sizeof(int));
    dp[1] = 1;
    dp[2] = 2;
    
    for (int i = 3; i <= n; i++) {
        dp[i] = dp[i - 1] + dp[i - 2];
    }
    
    int result = dp[n];
    // Garbage collector eliberează automat;
    return result;
}
```

### Soluție Optimizată (O(1) spațiu)

```java
public static int climbing_stairs_optimizat(int n) {
    if (n <= 2) {
        return n;
    }
    
    int prev = 1, current = 2;
    for (int i = 3; i <= n; i++) {
        int next = prev + current;
        prev = current;
        current = next;
    }
    
    return current;
}
```

### Observație

Această problemă este **identică cu Fibonacci**!
- dp[n] = dp[n-1] + dp[n-2]
- dp[1] = 1, dp[2] = 2

### Complexitate

- **Recursiv**: O(2^n) timp, O(n) spațiu
- **Memoization**: O(n) timp, O(n) spațiu
- **Bottom-up**: O(n) timp, O(n) spațiu
- **Optimizat**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Climbing stairs**: Urcare scări
2. **Fibonacci**: Secvență similară
3. **Combinatorică**: Număr de combinații

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i] = dp[i-1] + dp[i-2]
2. **Base cases**: dp[1] = 1, dp[2] = 2
3. **O(n)**: Eficient
4. **Fibonacci**: Identic cu Fibonacci

## 📝 Exemple Practice

```java
// Climbing Stairs cu 3 opțiuni (1, 2, sau 3 trepte)
public static int climbing_stairs_3(int n) {
    if (n <= 3) {
        return n;
    }
    
    int* dp = (int*)new Node() * sizeof(int));
    dp[1] = 1;
    dp[2] = 2;
    dp[3] = 3;
    
    for (int i = 4; i <= n; i++) {
        dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
    }
    
    int result = dp[n];
    // Garbage collector eliberează automat;
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - Top-down vs Bottom-up (Day 153)
- Concepte următoare: DP - 1D DP House Robber (Day 155)

## 💻 Probleme LeetCode

- [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/)
