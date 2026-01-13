# Day 144 - Recursion: Base Case și Recursive Case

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


### Base Case și Recursive Case

Două componente esențiale ale recursiunii: base case (cazul de bază) și recursive case (cazul recursiv).

### Analogie din Viața Reală

Imaginează-ți că **urci scări**:
- **Base case**: Ajungi la ultima treaptă (oprești)
- **Recursive case**: Urci o treaptă și continui
- Rezultatul: urcare completă

### Base Case

**Base case** este condiția care oprește recursiunea. Fără base case, recursiunea continuă la infinit.

```java
public static int factorial(int n) {
    if (n <= 1) {  // Base case
        return 1;
    }
    // ...
}
```

### Recursive Case

**Recursive case** este partea care apelează funcția recursiv cu o problemă mai mică.

```java
public static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    
    return n * factorial(n - 1);  // Recursive case - reduce problema
}
```

### Exemple

#### 1. Sumă Array

```java
public static int suma_array(int* array, int n) {
    if (n == 0) {  // Base case
        return 0;
    }
    
    return array[n - 1] + suma_array(array, n - 1);  // Recursive case
}
```

#### 2. Putere

```java
public static int putere(int base, int exponent) {
    if (exponent == 0) {  // Base case
        return 1;
    }
    
    return base * putere(base, exponent - 1);  // Recursive case
}
```

#### 3. Căutare Binară Recursivă

```java
public static int binary_search_recursiv(int* array, int left, int right, int target) {
    if (left > right) {  // Base case
        return -1;  // Nu s-a găsit
    }
    
    int mid = (left + right) / 2;
    
    if (array[mid] == target) {  // Base case
        return mid;
    }
    
    if (array[mid] > target) {
        return binary_search_recursiv(array, left, mid - 1, target);  // Recursive case
    } else {
        return binary_search_recursiv(array, mid + 1, right, target);  // Recursive case
    }
}
```

### Reguli

1. **Întotdeauna ai nevoie de base case**
2. **Recursive case trebuie să reducă problema**
3. **Base case trebuie să fie accesibil**

### Exemple din Viața Reală

1. **Base case**: Condiție de oprire
2. **Recursive case**: Continuă procesul
3. **Ambele**: Necesare pentru recursiune corectă

## 🎯 Concepte Cheie

1. **Base case**: Oprește recursiunea
2. **Recursive case**: Continuă recursiunea
3. **Reduce problema**: Fiecare apel reduce problema
4. **Accesibil**: Base case trebuie să fie accesibil

## 📝 Exemple Practice

```java
// Verifică dacă un string este palindrom recursiv
public static int este_palindrom_recursiv(char* str, int left, int right) {
    if (left >= right) {  // Base case
        return 1;
    }
    
    if (str[left] != str[right]) {  // Base case
        return 0;
    }
    
    return este_palindrom_recursiv(str, left + 1, right - 1);  // Recursive case
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Call Stack (Day 143)
- Concepte următoare: Recursion - Probleme Simple (Day 145)

## 💻 Probleme LeetCode

- [Base Case and Recursive Case](https://leetcode.com/tag/recursion/)
