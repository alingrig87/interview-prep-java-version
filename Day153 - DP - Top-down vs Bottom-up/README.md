# Day 153 - DP: Top-down vs Bottom-up

## 📚 Teorie

### Top-down vs Bottom-up în Dynamic Programming

Două abordări principale pentru DP: **Top-down** (memoization) și **Bottom-up** (tabulation).

### Analogie din Viața Reală

**Top-down**: Imaginează-ți că **construiești o casă de sus în jos**:
- Începi cu acoperișul
- Construiești etaj cu etaj
- Rezultatul: construcție recursivă

**Bottom-up**: Imaginează-ți că **construiești o casă de jos în sus**:
- Începi cu fundația
- Construiești etaj cu etaj
- Rezultatul: construcție iterativă

### Top-down (Memoization)

```java
public static int fibonacci_top_down(int n, int* memo) {
    if (n <= 1) {
        return n;
    }
    
    if (memo[n] != -1) {
        return memo[n];
    }
    
    memo[n] = fibonacci_top_down(n - 1, memo) + 
              fibonacci_top_down(n - 2, memo);
    
    return memo[n];
}
```

**Caracteristici**:
- ✅ Natural și intuitiv
- ✅ Calculează doar ce este necesar
- ❌ Overhead de call stack
- ❌ Poate cauza stack overflow

### Bottom-up (Tabulation)

```java
public static int fibonacci_bottom_up(int n) {
    if (n <= 1) {
        return n;
    }
    
    int* dp = (int*)new Node() * sizeof(int));
    dp[0] = 0;
    dp[1] = 1;
    
    for (int i = 2; i <= n; i++) {
        dp[i] = dp[i - 1] + dp[i - 2];
    }
    
    int result = dp[n];
    // Garbage collector eliberează automat;
    return result;
}
```

**Caracteristici**:
- ✅ Fără overhead de call stack
- ✅ Mai rapid în practică
- ✅ Nu riscă stack overflow
- ❌ Calculează toate subproblemele

### Comparație

| Caracteristică | Top-down | Bottom-up |
|---------------|----------|-----------|
| **Abordare** | Recursiv | Iterativ |
| **Spațiu** | O(n) call stack | O(n) array |
| **Timp** | O(n) | O(n) |
| **Overhead** | Call stack | Array |
| **Intuitiv** | ✅ | ❌ |

### Când să Folosești Top-down

✅ **Folosește când**:
- Problema este natural recursivă
- Nu toate subproblemele sunt necesare
- Vrei cod mai clar

### Când să Folosești Bottom-up

✅ **Folosește când**:
- Vrei performanță maximă
- Eviti stack overflow
- Toate subproblemele sunt necesare

### Exemple din Viața Reală

1. **Top-down**: Natural pentru probleme recursive
2. **Bottom-up**: Eficient pentru probleme iterative
3. **Ambele**: Rezolvă aceeași problemă

## 🎯 Concepte Cheie

1. **Top-down**: Recursiv cu memoization
2. **Bottom-up**: Iterativ cu tabulation
3. **O(n)**: Ambele eficiente
4. **Trade-off**: Intuitiv vs Performanță

## 📝 Exemple Practice

```java
// Climbing Stairs - Top-down
public static int climbing_stairs_top_down(int n, int* memo) {
    if (n <= 2) {
        return n;
    }
    
    if (memo[n] != -1) {
        return memo[n];
    }
    
    memo[n] = climbing_stairs_top_down(n - 1, memo) + 
              climbing_stairs_top_down(n - 2, memo);
    
    return memo[n];
}

// Climbing Stairs - Bottom-up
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

## 🔗 Legături

- Concepte anterioare: DP - Fibonacci cu Memoization (Day 152)
- Concepte următoare: DP - 1D DP Climbing Stairs (Day 154)

## 💻 Probleme LeetCode

- [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/)
