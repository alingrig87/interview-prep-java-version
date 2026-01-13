# Day 46 - Stack: Next Greater Element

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


### Problema Next Greater Element

Pentru fiecare element dintr-un array, găsește următorul element mai mare (next greater element). Dacă nu există, returnează -1.

### Analogie din Viața Reală

Imaginează-ți că ești pe un **deal și vrei să vezi următorul deal mai înalt**:
- Te uiți la dealurile din față
- Primul deal mai înalt este "next greater"
- Dacă nu există un deal mai înalt, nu vezi nimic (-1)
- Rezultatul: o hartă cu următoarele vârfuri mai înalte

### Algoritm cu Stack

```java
public static void next_greater_element(int[] arr, int n, int[] rezultat) {
    int stack[n];
    int top = -1;
    
    // Inițializează rezultatul cu -1
    for (int i = 0; i < n; i++) {
        rezultat[i] = -1;
    }
    
    // Parcurge array-ul
    for (int i = 0; i < n; i++) {
        // Elimină elementele din stack care sunt mai mici decât arr[i]
        while (top >= 0 && arr[stack[top]] < arr[i]) {
            rezultat[stack[top]] = arr[i];
            top--;
        }
        
        // Adaugă indexul curent în stack
        top++;
        stack[top] = i;
    }
}
```

### Cum Funcționează

```
Array: [4, 5, 2, 25]

i=0: arr[0]=4 → stack: [0]
i=1: arr[1]=5 > arr[0]=4 → rezultat[0]=5, stack: [1]
i=2: arr[2]=2 < arr[1]=5 → stack: [1, 2]
i=3: arr[3]=25 > arr[2]=2 → rezultat[2]=25
     arr[3]=25 > arr[1]=5 → rezultat[1]=25, stack: [3]

Rezultat: [5, 25, 25, -1]
```

### Complexitate

- **Timp**: O(n) - fiecare element este adăugat și eliminat o singură dată
- **Spațiu**: O(n) - stack și rezultat

### Exemple din Viața Reală

1. **Analiză prețuri**: Găsește următorul preț mai mare
2. **Analiză temperaturi**: Găsește următoarea temperatură mai caldă
3. **Analiză performanță**: Găsește următoarea performanță mai bună
4. **Trading**: Găsește următorul preț mai mare pentru vânzare

### Variante

#### Next Greater Element Circular

```java
public static void next_greater_circular(int[] arr, int n, int[] rezultat) {
    int stack[2 * n];
    int top = -1;
    
    // Duplică array-ul pentru circularitate
    for (int i = 0; i < n; i++) {
        rezultat[i] = -1;
    }
    
    // Parcurge de două ori (pentru circularitate)
    for (int i = 0; i < 2 * n; i++) {
        int index = i % n;
        
        while (top >= 0 && arr[stack[top]] < arr[index]) {
            if (stack[top] < n) {  // Doar pentru prima iterație
                rezultat[stack[top]] = arr[index];
            }
            top--;
        }
        
        top++;
        stack[top] = index;
    }
}
```

#### Next Smaller Element

```java
public static void next_smaller_element(int[] arr, int n, int[] rezultat) {
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        rezultat[i] = -1;
    }
    
    for (int i = 0; i < n; i++) {
        // Elimină elementele mai MARI decât arr[i]
        while (top >= 0 && arr[stack[top]] > arr[i]) {
            rezultat[stack[top]] = arr[i];
            top--;
        }
        
        top++;
        stack[top] = i;
    }
}
```

#### Previous Greater Element

```java
public static void previous_greater_element(int[] arr, int n, int[] rezultat) {
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        rezultat[i] = -1;
    }
    
    // Parcurge de la sfârșit la început
    for (int i = n - 1; i >= 0; i--) {
        while (top >= 0 && arr[stack[top]] < arr[i]) {
            rezultat[stack[top]] = arr[i];
            top--;
        }
        
        top++;
        stack[top] = i;
    }
}
```

## 🎯 Concepte Cheie

1. **Monotonic stack**: Stack care menține elementele în ordine
2. **Descendent**: Stack descendent pentru next greater
3. **Ascendent**: Stack ascendent pentru next smaller
4. **O(n) timp**: Fiecare element procesat o singură dată

## 📝 Exemple Practice

```java
// Găsește distanța până la next greater element
public static void distanta_la_next_greater(int[] arr, int n, int[] rezultat) {
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        rezultat[i] = -1;
    }
    
    for (int i = 0; i < n; i++) {
        while (top >= 0 && arr[stack[top]] < arr[i]) {
            rezultat[stack[top]] = i - stack[top];  // Distanța
            top--;
        }
        
        top++;
        stack[top] = i;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Evaluare Expresii (Day 45)
- Concepte următoare: Stack - Monotonic Stack (Day 47)

## 💻 Probleme LeetCode

- [Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/)
- [Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/)
- [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/)
