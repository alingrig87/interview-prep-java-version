# Day 142 - Recursion: Factorial și Fibonacci

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Factorial și Fibonacci cu Recursiune

Două exemple clasice de recursiune: factorial și Fibonacci.

### Analogie din Viața Reală

**Factorial**: Imaginează-ți că **calculezi permutări**:
- n! = n * (n-1) * ... * 1
- Fiecare pas reduce problema
- Rezultatul: calcul recursiv natural

**Fibonacci**: Imaginează-ți **reproducerea iepurilor**:
- Fiecare generație depinde de cele anterioare
- F(n) = F(n-1) + F(n-2)
- Rezultatul: secvență recursivă

### Factorial Recursiv

```java
public static int factorial_recursiv(int n) {
    if (n <= 1) {  // Base case
        return 1;
    }
    
    return n * factorial_recursiv(n - 1);  // Recursive case
}
```

### Factorial Iterativ

```java
public static int factorial_iterativ(int n) {
    int result = 1;
    for (int i = 2; i <= n; i++) {
        result *= i;
    }
    return result;
}
```

### Fibonacci Recursiv (Ineficient)

```java
public static int fibonacci_recursiv(int n) {
    if (n <= 1) {  // Base case
        return n;
    }
    
    return fibonacci_recursiv(n - 1) + fibonacci_recursiv(n - 2);  // Recursive case
}
```

### Fibonacci cu Memoization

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

### Complexitate

- **Factorial recursiv**: O(n) timp, O(n) spațiu
- **Fibonacci recursiv**: O(2^n) timp, O(n) spațiu (ineficient!)
- **Fibonacci cu memoization**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Factorial**: Permutări, combinații
2. **Fibonacci**: Secvențe naturale, artă
3. **Memoization**: Optimizare importantă

## 🎯 Concepte Cheie

1. **Base case**: n <= 1
2. **Recursive case**: Reduce problema
3. **Memoization**: Evită recalculări
4. **O(n)**: Eficient cu memoization

## 📝 Exemple Practice

```java
// Fibonacci iterativ (cel mai eficient)
public static int fibonacci_iterativ(int n) {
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

## 🔗 Legături

- Concepte anterioare: Recursion - Introducere Concept (Day 141)
- Concepte următoare: Recursion - Call Stack (Day 143)

## 💻 Probleme LeetCode

- [Fibonacci Number](https://leetcode.com/problems/fibonacci-number/)
- [Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/)
