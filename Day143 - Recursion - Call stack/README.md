# Day 143 - Recursion: Call Stack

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


### Call Stack în Recursiune

**Call Stack** este o structură de date care ține evidența apelurilor de funcții, inclusiv apelurile recursive.

### Analogie din Viața Reală

Imaginează-ți o **stivă de farfurii**:
- Când adaugi o farfurie, o pui deasupra
- Când elimini, o iei de deasupra
- Rezultatul: LIFO (Last In First Out)

### Cum Funcționează

1. **Push**: Când o funcție este apelată, este adăugată pe stack
2. **Pop**: Când funcția se termină, este eliminată din stack
3. **Top**: Funcția curentă este mereu pe top

### Exemplu: Factorial

```java
public static int factorial(int n) {
    System.out.println("Calling factorial(%d)\n" + n);
    
    if (n <= 1) {
        System.out.println("Returning 1 from factorial(%d)\n" + n);
        return 1;
    }
    
    int result = n * factorial(n - 1);
    System.out.println("Returning %d from factorial(%d)\n" + result, n);
    return result;
}

// Apel: factorial(3)
// Stack evolution:
// factorial(3) -> factorial(2) -> factorial(1)
// factorial(1) returns 1
// factorial(2) returns 2 * 1 = 2
// factorial(3) returns 3 * 2 = 6
```

### Visualizare Call Stack

```
factorial(3)
  └─ factorial(2)
      └─ factorial(1)
          └─ return 1
      └─ return 2
  └─ return 6
```

### Stack Overflow

```java
public static void infinite_recursion(int n) {
    System.out.println("%d\n" + n);
    infinite_recursion(n + 1);  // Fără base case!
    // Va cauza stack overflow
}
```

### Complexitate

- **Spațiu**: O(n) pentru call stack
- **Timp**: Depinde de problema
- **Stack overflow**: Când stack-ul devine prea mare

### Exemple din Viața Reală

1. **Call stack**: Evidența apelurilor
2. **Stack overflow**: Eroare când stack-ul e prea mare
3. **Debugging**: Ușor de urmărit cu call stack

## 🎯 Concepte Cheie

1. **LIFO**: Last In First Out
2. **Push/Pop**: Adaugă/elimină apeluri
3. **O(n) spațiu**: Pentru recursiune liniară
4. **Stack overflow**: Eroare comună

## 📝 Exemple Practice

```java
// Afișează call stack depth
public static void afiseaza_depth(int depth) {
    for (int i = 0; i < depth; i++) {
        System.out.println("  ");
    }
    System.out.println("Depth: %d\n" + depth);
}

public static void recursive_with_depth(int n, int depth) {
    afiseaza_depth(depth);
    
    if (n <= 0) {
        return;
    }
    
    recursive_with_depth(n - 1, depth + 1);
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Factorial și Fibonacci (Day 142)
- Concepte următoare: Recursion - Base Case și Recursive Case (Day 144)

## 💻 Probleme LeetCode

- [Understanding Call Stack](https://leetcode.com/tag/recursion/)
