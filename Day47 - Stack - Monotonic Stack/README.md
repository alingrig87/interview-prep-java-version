# Day 47 - Stack: Monotonic Stack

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


### Ce este un Monotonic Stack?

Un **Monotonic Stack** este un stack care menține elementele în ordine monotonă (crescătoare sau descrescătoare). Este folosit pentru a rezolva eficient probleme de tip "next/previous greater/smaller element".

### Analogie din Viața Reală

Imaginează-ți o **stivă de cutii pe înălțime**:
- Cutii aranjate de la cea mai mică la cea mai mare (sau invers)
- Când adaugi o cutie nouă, elimini toate cutiile care încalcă ordinea
- Rezultatul: o stivă întotdeauna sortată

### Tipuri de Monotonic Stack

#### 1. Monotonic Descrescător (pentru Next Greater)

```java
public static void monotonic_descrescator(int[] arr, int n) {
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        // Elimină elementele mai mici decât arr[i]
        while (top >= 0 && arr[stack[top]] < arr[i]) {
            // Procesează elementul eliminat
            int index = stack[top];
            top--;
            // arr[i] este next greater pentru arr[index]
        }
        
        // Adaugă elementul curent
        top++;
        stack[top] = i;
    }
}
```

#### 2. Monotonic Crescător (pentru Next Smaller)

```java
public static void monotonic_crescator(int[] arr, int n) {
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        // Elimină elementele mai mari decât arr[i]
        while (top >= 0 && arr[stack[top]] > arr[i]) {
            // Procesează elementul eliminat
            int index = stack[top];
            top--;
            // arr[i] este next smaller pentru arr[index]
        }
        
        // Adaugă elementul curent
        top++;
        stack[top] = i;
    }
}
```

### Aplicații

#### 1. Largest Rectangle in Histogram

```java
public static int largest_rectangle(int[] heights, int n) {
    int stack[n];
    int top = -1;
    int max_area = 0;
    
    for (int i = 0; i <= n; i++) {
        int h = (i == n) ? 0 : heights[i];
        
        // Elimină elementele mai mari
        while (top >= 0 && heights[stack[top]] > h) {
            int height = heights[stack[top]];
            top--;
            
            int width = (top < 0) ? i : (i - stack[top] - 1);
            int area = height * width;
            
            if (area > max_area) {
                max_area = area;
            }
        }
        
        top++;
        stack[top] = i;
    }
    
    return max_area;
}
```

#### 2. Trapping Rain Water (cu Monotonic Stack)

```java
public static int trap_rain_water_stack(int[] height, int n) {
    int stack[n];
    int top = -1;
    int water = 0;
    
    for (int i = 0; i < n; i++) {
        while (top >= 0 && height[stack[top]] < height[i]) {
            int bottom = stack[top];
            top--;
            
            if (top < 0) {
                break;
            }
            
            int left = stack[top];
            int right = i;
            int h = (height[left] < height[right]) ? 
                   height[left] : height[right];
            int w = right - left - 1;
            
            water += (h - height[bottom]) * w;
        }
        
        top++;
        stack[top] = i;
    }
    
    return water;
}
```

#### 3. Sum of Subarray Minimums

```java
public static int sum_subarray_minimums(int[] arr, int n) {
    int left[n];   // Distanța la stânga până la next smaller
    int right[n];  // Distanța la dreapta până la next smaller
    int stack[n];
    int top = -1;
    
    // Calculează left
    for (int i = 0; i < n; i++) {
        while (top >= 0 && arr[stack[top]] >= arr[i]) {
            top--;
        }
        left[i] = (top < 0) ? i + 1 : i - stack[top];
        top++;
        stack[top] = i;
    }
    
    // Calculează right
    top = -1;
    for (int i = n - 1; i >= 0; i--) {
        while (top >= 0 && arr[stack[top]] > arr[i]) {
            top--;
        }
        right[i] = (top < 0) ? n - i : stack[top] - i;
        top++;
        stack[top] = i;
    }
    
    // Calculează suma
    long long suma = 0;
    for (int i = 0; i < n; i++) {
        suma = (suma + (long long)arr[i] * left[i] * right[i]) % 1000000007;
    }
    
    return (int)suma;
}
```

### Complexitate

- **Timp**: O(n) - fiecare element este adăugat și eliminat o singură dată
- **Spațiu**: O(n) - stack

### Exemple din Viața Reală

1. **Largest rectangle**: Găsește cea mai mare zonă rectangulară
2. **Trapping rain**: Calculează apă capturată
3. **Subarray minimums**: Analizează minimele subarray-urilor
4. **Stock span**: Analizează span-ul prețurilor

## 🎯 Concepte Cheie

1. **Monotonic**: Menține ordinea strictă
2. **Eliminare**: Elimină elemente care încalcă ordinea
3. **Procesare**: Procesează elementele eliminate
4. **O(n) timp**: Eficient pentru multe probleme

## 📝 Exemple Practice

```java
// Găsește numărul de subarray-uri unde elementul curent este minim
public static int numara_subarray_minim(int[] arr, int n, int index) {
    int stack[n];
    int top = -1;
    int left = 0, right = n - 1;
    
    // Găsește left (prima poziție unde arr[index] este minim)
    for (int i = 0; i <= index; i++) {
        while (top >= 0 && arr[stack[top]] >= arr[i]) {
            top--;
        }
        if (i == index) {
            left = (top < 0) ? 0 : stack[top] + 1;
        }
        top++;
        stack[top] = i;
    }
    
    // Găsește right (ultima poziție unde arr[index] este minim)
    top = -1;
    for (int i = n - 1; i >= index; i--) {
        while (top >= 0 && arr[stack[top]] > arr[i]) {
            top--;
        }
        if (i == index) {
            right = (top < 0) ? n - 1 : stack[top] - 1;
        }
        top++;
        stack[top] = i;
    }
    
    return (index - left + 1) * (right - index + 1);
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Next Greater Element (Day 46)
- Concepte următoare: Stack - Probleme cu Paranteze (Day 48)

## 💻 Probleme LeetCode

- [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/)
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- [Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/)
