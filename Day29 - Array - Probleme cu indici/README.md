# Day 29 - Arrays: Probleme cu Indici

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


### Probleme cu Indici

Multe probleme necesită manipularea sau utilizarea indicilor array-ului pentru a rezolva eficient probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **navigator** care folosește coordonate:
- Fiecare locație are un index (coordonată)
- Poți calcula distanțe și direcții folosind indici
- Poți găsi rute optimale folosind pozițiile
- Rezultatul: navigare eficientă prin spațiu

### 1. Next Greater Element

Găsește următorul element mai mare pentru fiecare element.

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
        stack[++top] = i;
    }
}
```

### 2. Daily Temperatures

Găsește numărul de zile până la o temperatură mai caldă.

```java
public static void daily_temperatures(int[] temperatures, int n, int[] rezultat) {
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        rezultat[i] = 0;
    }
    
    for (int i = 0; i < n; i++) {
        while (top >= 0 && temperatures[stack[top]] < temperatures[i]) {
            int index = stack[top--];
            rezultat[index] = i - index;
        }
        stack[++top] = i;
    }
}
```

### 3. Trapping Rain Water (cu indici)

Calculează apă capturată folosind indici pentru maxime.

```java
public static int trap_water_cu_indici(int[] height, int n) {
    if (n <= 2) return 0;
    
    int left_max[n];
    int right_max[n];
    
    // Calculează maximele de la stânga
    left_max[0] = height[0];
    for (int i = 1; i < n; i++) {
        left_max[i] = (height[i] > left_max[i - 1]) ? 
                      height[i] : left_max[i - 1];
    }
    
    // Calculează maximele de la dreapta
    right_max[n - 1] = height[n - 1];
    for (int i = n - 2; i >= 0; i--) {
        right_max[i] = (height[i] > right_max[i + 1]) ? 
                       height[i] : right_max[i + 1];
    }
    
    // Calculează apa capturată
    int apa_totala = 0;
    for (int i = 0; i < n; i++) {
        int min_inaltime = (left_max[i] < right_max[i]) ? 
                          left_max[i] : right_max[i];
        if (min_inaltime > height[i]) {
            apa_totala += min_inaltime - height[i];
        }
    }
    
    return apa_totala;
}
```

### 4. Find Peak Element

Găsește un element vârf (mai mare decât vecinii).

```java
public static int find_peak_element(int[] arr, int n) {
    int stanga = 0, dreapta = n - 1;
    
    while (stanga < dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        
        // Dacă elementul din dreapta este mai mare, vârful este în dreapta
        if (arr[mijloc] < arr[mijloc + 1]) {
            stanga = mijloc + 1;
        } else {
            // Altfel, vârful este în stânga sau la mijloc
            dreapta = mijloc;
        }
    }
    
    return stanga;
}
```

### 5. Search in Rotated Sorted Array

Caută un element într-un array rotat sortat.

```java
public static int search_rotated(int[] arr, int n, int target) {
    int stanga = 0, dreapta = n - 1;
    
    while (stanga <= dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        
        if (arr[mijloc] == target) {
            return mijloc;
        }
        
        // Verifică care jumătate este sortată
        if (arr[stanga] <= arr[mijloc]) {
            // Jumătatea stângă este sortată
            if (target >= arr[stanga] && target < arr[mijloc]) {
                dreapta = mijloc - 1;
            } else {
                stanga = mijloc + 1;
            }
        } else {
            // Jumătatea dreaptă este sortată
            if (target > arr[mijloc] && target <= arr[dreapta]) {
                stanga = mijloc + 1;
            } else {
                dreapta = mijloc - 1;
            }
        }
    }
    
    return -1;
}
```

### Exemple din Viața Reală

1. **Next greater**: Găsește următorul preț mai mare, următoarea ofertă mai bună
2. **Daily temperatures**: Prezice când va fi mai cald
3. **Peak element**: Găsește punctul maxim într-un grafic
4. **Search rotated**: Caută într-o listă rotată (agendă, calendar)

### Strategii cu Indici

#### Folosind Stack pentru Indici

```java
// Stack păstrează indici, nu valori
// Permite acces la ambele: valoarea și poziția
```

#### Folosind Binary Search cu Indici

```java
// Binary search pe indici pentru a găsi poziții optimale
```

#### Folosind Two Pointers cu Indici

```java
// Indici pentru a marca pozițiile în array
```

## 🎯 Concepte Cheie

1. **Stack cu indici**: Păstrează indici în loc de valori pentru flexibilitate
2. **Binary search pe indici**: Găsește poziții optimale
3. **Precomputation**: Calculează maxime/minime pentru toți indicii
4. **Index manipulation**: Folosește indici pentru optimizări

## 📝 Exemple Practice

```java
// Găsește toate perechile de indici cu sumă țintă
public static void perechi_indici_suma(int[] arr, int n, int target) {
    int[] hash = {0};  // Ajustează dimensiunea
    
    for (int i = 0; i < n; i++) {
        int diferenta = target - arr[i];
        
        if (diferenta >= 0 && hash[diferenta] > 0) {
            System.out.println("Pereche: [%d, %d]\n" + hash[diferenta] - 1, i);
        }
        
        hash[arr[i]] = i + 1;  // +1 pentru a evita 0
    }
}
```

## 🔗 Legături

- Concepte anterioare: Array - Probleme cu Frecvențe (Day 28)
- Concepte următoare: Array - Probleme Complexe Mixte (Day 30)

## 💻 Probleme LeetCode

- [Next Greater Element](https://leetcode.com/problems/next-greater-element-i/)
- [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/)
- [Find Peak Element](https://leetcode.com/problems/find-peak-element/)
