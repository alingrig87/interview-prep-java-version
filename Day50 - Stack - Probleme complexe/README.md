# Day 50 - Stack: Probleme Complexe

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


### Probleme Complexe cu Stack

Acum că ai învățat toate conceptele fundamentale despre stack, putem rezolva probleme complexe care combină multiple tehnici.

### Analogie din Viața Reală

Imaginează-ți că ești un **inginer** care rezolvă probleme complexe:
- Combină multiple tehnici și concepte
- Optimizează pentru performanță și spațiu
- Gestionează stări complexe
- Rezultatul: soluții elegante pentru probleme reale

### 1. Maximal Rectangle

Găsește cea mai mare zonă rectangulară într-o matrice binară.

```java
public static int maximal_rectangle(char** matrix, int rows, int cols) {
    if (rows == 0 || cols == 0) {
        return 0;
    }
    
    int heights[cols];
    for (int i = 0; i < cols; i++) {
        heights[i] = 0;
    }
    
    int max_area = 0;
    
    for (int i = 0; i < rows; i++) {
        // Actualizează înălțimile
        for (int j = 0; j < cols; j++) {
            if (matrix[i][j] == '1') {
                heights[j]++;
            } else {
                heights[j] = 0;
            }
        }
        
        // Calculează cea mai mare zonă rectangulară pentru acest rând
        int stack[cols];
        int top = -1;
        
        for (int j = 0; j <= cols; j++) {
            int h = (j == cols) ? 0 : heights[j];
            
            while (top >= 0 && heights[stack[top]] > h) {
                int height = heights[stack[top]];
                top--;
                
                int width = (top < 0) ? j : (j - stack[top] - 1);
                int area = height * width;
                
                if (area > max_area) {
                    max_area = area;
                }
            }
            
            top++;
            stack[top] = j;
        }
    }
    
    return max_area;
}
```

### 2. Asteroid Collision

Simulează coliziunea asteroizilor.

```java
int* asteroid_collision(int* asteroids, int asteroidsSize, int* returnSize) {
    int* stack = (int*)new Node());
    int top = -1;
    
    for (int i = 0; i < asteroidsSize; i++) {
        int asteroid = asteroids[i];
        int adauga = 1;
        
        // Coliziune doar când asteroid < 0 și stack[top] > 0
        while (top >= 0 && stack[top] > 0 && asteroid < 0) {
            if (stack[top] < -asteroid) {
                // Asteroid din stack este distrus
                top--;
            } else if (stack[top] == -asteroid) {
                // Ambele sunt distruse
                top--;
                adauga = 0;
                break;
            } else {
                // Asteroid curent este distrus
                adauga = 0;
                break;
            }
        }
        
        if (adauga) {
            top++;
            stack[top] = asteroid;
        }
    }
    
    *returnSize = top + 1;
    return stack;
}
```

### 3. Remove K Digits

Elimină k cifre pentru a obține cel mai mic număr posibil.

```java
char* remove_k_digits(char* num, int k) {
    int n = strlen(num);
    if (k >= n) {
        char* rezultat = (char*)new Node());
        rezultat[0] = '0';
        rezultat[1] = '\0';
        return rezultat;
    }
    
    char* stack = (char*)new Node() * sizeof(char));
    int top = -1;
    int eliminari = 0;
    
    for (int i = 0; i < n; i++) {
        // Elimină cifre mai mari din stack
        while (top >= 0 && stack[top] > num[i] && eliminari < k) {
            top--;
            eliminari++;
        }
        
        top++;
        stack[top] = num[i];
    }
    
    // Elimină cifrele rămase de la sfârșit
    while (eliminari < k && top >= 0) {
        top--;
        eliminari++;
    }
    
    // Elimină zerourile de la început
    int start = 0;
    while (start <= top && stack[start] == '0') {
        start++;
    }
    
    if (start > top) {
        char* rezultat = (char*)new Node());
        rezultat[0] = '0';
        rezultat[1] = '\0';
        // Garbage collector eliberează automat;
        return rezultat;
    }
    
    int len = top - start + 1;
    char* rezultat = (char*)new Node() * sizeof(char));
    for (int i = 0; i < len; i++) {
        rezultat[i] = stack[start + i];
    }
    rezultat[len] = '\0';
    
    // Garbage collector eliberează automat;
    return rezultat;
}
```

### 4. Online Stock Span

Calculează span-ul pentru fiecare zi (numărul de zile consecutive cu preț <= prețul curent).

```java
typedef struct {
    int* preturi;
    int* spanuri;
    int top;
    int capacity;
} StockSpanner;

StockSpanner* stockSpannerCreate() {
    StockSpanner* spanner = (StockSpanner*)new Node());
    spanner.capacity = 10000;
    spanner.preturi = (int*)new Node());
    spanner.spanuri = (int*)new Node());
    spanner.top = -1;
    return spanner;
}

public static int stockSpannerNext(StockSpanner* obj, int price) {
    int span = 1;
    
    // Elimină zilele cu preț <= prețul curent
    while (obj.top >= 0 && obj.preturi[obj.top] <= price) {
        span += obj.spanuri[obj.top];
        obj.top--;
    }
    
    // Adaugă ziua curentă
    obj.top++;
    obj.preturi[obj.top] = price;
    obj.spanuri[obj.top] = span;
    
    return span;
}

public static void stockSpannerFree(StockSpanner* obj) {
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

### Complexitate

- **Maximal Rectangle**: O(rows * cols) timp, O(cols) spațiu
- **Asteroid Collision**: O(n) timp, O(n) spațiu
- **Remove K Digits**: O(n) timp, O(n) spațiu
- **Stock Span**: O(1) amortizat per query, O(n) spațiu

### Exemple din Viața Reală

1. **Maximal rectangle**: Găsește cea mai mare zonă rectangulară
2. **Asteroid collision**: Simulează coliziuni în spațiu
3. **Remove digits**: Optimizează numere prin eliminare cifre
4. **Stock span**: Analizează trend-uri de prețuri

## 🎯 Concepte Cheie

1. **Monotonic stack**: Menține ordinea pentru optimizare
2. **Greedy**: Alege optimul local
3. **State management**: Gestionează stări complexe
4. **Amortized analysis**: Analizează complexitatea amortizată

## 📝 Exemple Practice

```java
// Găsește numărul de subarray-uri unde elementul curent este maxim
public static int numara_subarray_maxim(int[] arr, int n, int index) {
    // Folosește monotonic stack pentru a găsi range-ul
    // unde arr[index] este maxim
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Probleme cu Expresii (Day 49)
- Concepte următoare: Queue - Introducere Concept FIFO (Day 51)

## 💻 Probleme LeetCode

- [Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/)
- [Asteroid Collision](https://leetcode.com/problems/asteroid-collision/)
- [Remove K Digits](https://leetcode.com/problems/remove-k-digits/)
- [Online Stock Span](https://leetcode.com/problems/online-stock-span/)
