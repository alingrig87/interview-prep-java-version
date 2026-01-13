# Day 57 - Queue: Sliding Window cu Queue

## 📚 Teorie

### Sliding Window cu Queue

Folosește queue pentru a implementa eficient sliding window, menținând elementele în ordine.

### Analogie din Viața Reală

Imaginează-ți o **fereastră care se mișcă** pe un zid:
- Fereastra are o dimensiune fixă
- Se mișcă pas cu pas
- Queue-ul ține elementele din fereastră
- Rezultatul: procesare eficientă a tuturor secțiunilor

### Sliding Window Maximum

Găsește maximul pentru fiecare fereastră de dimensiune k.

```java
public static void sliding_window_maximum_queue(int[] arr, int n, int k, int[] rezultat) {
    // Folosește deque pentru a menține elementele în ordine descrescătoare
    int deque[n];
    int front = 0, back = -1;
    
    // Procesează primele k elemente
    for (int i = 0; i < k; i++) {
        // Elimină elementele mai mici decât arr[i]
        while (back >= front && arr[deque[back]] <= arr[i]) {
            back--;
        }
        back++;
        deque[back] = i;
    }
    
    rezultat[0] = arr[deque[front]];
    
    // Procesează restul elementelor
    for (int i = k; i < n; i++) {
        // Elimină elementele care ies din fereastră
        while (back >= front && deque[front] <= i - k) {
            front++;
        }
        
        // Elimină elementele mai mici
        while (back >= front && arr[deque[back]] <= arr[i]) {
            back--;
        }
        
        back++;
        deque[back] = i;
        
        rezultat[i - k + 1] = arr[deque[front]];
    }
}
```

### Sliding Window Minimum

Găsește minimul pentru fiecare fereastră de dimensiune k.

```java
public static void sliding_window_minimum_queue(int[] arr, int n, int k, int[] rezultat) {
    int deque[n];
    int front = 0, back = -1;
    
    for (int i = 0; i < k; i++) {
        // Elimină elementele mai MARI decât arr[i]
        while (back >= front && arr[deque[back]] >= arr[i]) {
            back--;
        }
        back++;
        deque[back] = i;
    }
    
    rezultat[0] = arr[deque[front]];
    
    for (int i = k; i < n; i++) {
        while (back >= front && deque[front] <= i - k) {
            front++;
        }
        
        while (back >= front && arr[deque[back]] >= arr[i]) {
            back--;
        }
        
        back++;
        deque[back] = i;
        
        rezultat[i - k + 1] = arr[deque[front]];
    }
}
```

### Sliding Window Average

Calculează media pentru fiecare fereastră de dimensiune k.

```java
public static void sliding_window_average(int[] arr, int n, int k, float rezultat[]) {
    int queue[n];
    int front = 0, rear = -1;
    int suma = 0;
    
    // Procesează primele k elemente
    for (int i = 0; i < k; i++) {
        rear++;
        queue[rear] = arr[i];
        suma += arr[i];
    }
    
    rezultat[0] = (float)suma / k;
    
    // Procesează restul
    for (int i = k; i < n; i++) {
        // Elimină elementul care iese
        suma -= queue[front];
        front++;
        
        // Adaugă elementul care intră
        rear++;
        queue[rear] = arr[i];
        suma += arr[i];
        
        rezultat[i - k + 1] = (float)suma / k;
    }
}
```

### Sliding Window cu Condiție

Găsește fereastra de dimensiune k care respectă o condiție.

```java
public static int gaseste_fereastra_conditie(int[] arr, int n, int k, int target) {
    int queue[n];
    int front = 0, rear = -1;
    int suma = 0;
    
    for (int i = 0; i < k; i++) {
        rear++;
        queue[rear] = arr[i];
        suma += arr[i];
    }
    
    if (suma >= target) {
        return 0;  // Prima fereastră respectă condiția
    }
    
    for (int i = k; i < n; i++) {
        suma -= queue[front];
        front++;
        
        rear++;
        queue[rear] = arr[i];
        suma += arr[i];
        
        if (suma >= target) {
            return i - k + 1;
        }
    }
    
    return -1;  // Nu s-a găsit
}
```

### Complexitate

- **Sliding Window Maximum/Minimum**: O(n) timp, O(k) spațiu
- **Sliding Window Average**: O(n) timp, O(k) spațiu
- **Deque optimizat**: O(n) timp, O(k) spațiu

### Exemple din Viața Reală

1. **Stock prices**: Analizează prețurile pe ultimele k zile
2. **Temperature**: Monitorizează temperatura pe ultimele k ore
3. **Network traffic**: Analizează traficul pe ultimele k minute
4. **Performance metrics**: Evaluează performanța pe ultimele k evenimente

### Avantaje

- ✅ Eficient O(n) pentru sliding window
- ✅ Deque menține ordinea optimă
- ✅ Flexibil pentru diverse condiții
- ✅ Optim pentru stream-uri de date

## 🎯 Concepte Cheie

1. **Deque pentru optimizare**: Menține elementele în ordine
2. **Eliminare elemente vechi**: Păstrează doar elementele relevante
3. **O(n) timp**: Fiecare element procesat o singură dată
4. **Sliding window**: Fereastră care se mișcă eficient

## 📝 Exemple Practice

```java
// Găsește toate ferestrele cu sumă țintă
public static void toate_ferestrele_suma(int[] arr, int n, int k, int target, 
                           int[] rezultat[2], int* count) {
    int queue[n];
    int front = 0, rear = -1;
    int suma = 0;
    *count = 0;
    
    for (int i = 0; i < k; i++) {
        rear++;
        queue[rear] = arr[i];
        suma += arr[i];
    }
    
    if (suma == target) {
        rezultat[*count][0] = 0;
        rezultat[*count][1] = k - 1;
        (*count)++;
    }
    
    for (int i = k; i < n; i++) {
        suma -= queue[front];
        front++;
        
        rear++;
        queue[rear] = arr[i];
        suma += arr[i];
        
        if (suma == target) {
            rezultat[*count][0] = i - k + 1;
            rezultat[*count][1] = i;
            (*count)++;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Queue - BFS Level Order Traversal (Day 56)
- Concepte următoare: Queue - Probleme cu BFS (Day 58)

## 💻 Probleme LeetCode

- [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
- [Sliding Window Median](https://leetcode.com/problems/sliding-window-median/)
- [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/)
