# Day 152 - DP: Fibonacci cu Memoization

## 📚 Teorie

### Fibonacci cu Memoization

Optimizează calculul Fibonacci folosind memoization pentru a evita recalculări.

### Analogie din Viața Reală

Imaginează-ți că **memorezi rezultatele**:
- Calculezi Fibonacci(5)
- Memorezi rezultatul
- Când ai nevoie din nou, folosești rezultatul memorat
- Rezultatul: economie de timp și resurse

### Problema: Fibonacci Recursiv Ineficient

```java
public static int fibonacci_recursiv(int n) {
    if (n <= 1) {
        return n;
    }
    
    return fibonacci_recursiv(n - 1) + fibonacci_recursiv(n - 2);
    // O(2^n) - foarte ineficient!
}
```

### Soluție: Fibonacci cu Memoization

```java
public static int fibonacci_memoization(int n, int* memo) {
    if (n <= 1) {
        return n;
    }
    
    if (memo[n] != -1) {
        return memo[n];  // Rezultat deja calculat
    }
    
    memo[n] = fibonacci_memoization(n - 1, memo) + 
              fibonacci_memoization(n - 2, memo);
    
    return memo[n];
}

public static int fibonacci(int n) {
    int* memo = (int*)new Node() * sizeof(int));
    for (int i = 0; i <= n; i++) {
        memo[i] = -1;
    }
    
    int result = fibonacci_memoization(n, memo);
    // Garbage collector eliberează automat;
    return result;
}
```

### Soluție: Fibonacci Bottom-Up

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

### Soluție: Fibonacci Optimizat (O(1) spațiu)

```java
public static int fibonacci_optimizat(int n) {
    if (n <= 1) {
        return n;
    }
    
    int prev = 0, current = 1;
    for (int i = 2; i <= n; i++) {
        int next = prev + current;
        prev = current;
        current = next;
    }
    
    return current;
}
```

### Complexitate

- **Recursiv**: O(2^n) timp, O(n) spațiu
- **Memoization**: O(n) timp, O(n) spațiu
- **Bottom-up**: O(n) timp, O(n) spațiu
- **Optimizat**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Memoization**: Evită recalculări
2. **Bottom-up**: Construiește de jos în sus
3. **Optimizare**: Reduce spațiul

## 🎯 Concepte Cheie

1. **Memoization**: Stochează rezultate
2. **Bottom-up**: Construiește iterativ
3. **O(n)**: Eficient cu memoization
4. **O(1) spațiu**: Optimizare finală

## 📝 Exemple Practice

```java
// Fibonacci cu cache global
int* fib_cache = null;
int cache_size = 0;

public static void init_fib_cache(int n) {
    fib_cache = (int*)new Node() * sizeof(int));
    cache_size = n + 1;
    for (int i = 0; i <= n; i++) {
        fib_cache[i] = -1;
    }
}

public static int fibonacci_cached(int n) {
    if (n <= 1) {
        return n;
    }
    
    if (fib_cache[n] != -1) {
        return fib_cache[n];
    }
    
    fib_cache[n] = fibonacci_cached(n - 1) + fibonacci_cached(n - 2);
    return fib_cache[n];
}
```

## 🔗 Legături

- Concepte anterioare: DP - Introducere Concept Memoization (Day 151)
- Concepte următoare: DP - Top-down vs Bottom-up (Day 153)

## 💻 Probleme LeetCode

- [Fibonacci Number](https://leetcode.com/problems/fibonacci-number/)
