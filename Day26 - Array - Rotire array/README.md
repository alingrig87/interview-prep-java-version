# Day 26 - Arrays: Rotire Array

## 📚 Teorie

### Problema Rotire Array

Rotește un array la stânga sau la dreapta cu k poziții, eficient și în loc (in-place).

### Analogie din Viața Reală

Imaginează-ți că ai o **roată de la mașină**:
- Poți roti roata în orice direcție
- După o rotație completă, revii la poziția inițială
- Rotațiile parțiale schimbă poziția elementelor
- Rezultatul: reorganizare circulară a elementelor

### Rotire la Dreapta

```java
public static void reverse(int[] arr, int stanga, int dreapta) {
    while (stanga < dreapta) {
        int temp = arr[stanga];
        arr[stanga] = arr[dreapta];
        arr[dreapta] = temp;
        stanga++;
        dreapta--;
    }
}

public static void rotate_dreapta(int[] arr, int n, int k) {
    k = k % n;  // Normalizează k (k poate fi > n)
    if (k == 0) return;  // Nu e nevoie de rotație
    
    // Metoda 1: Reversal Algorithm
    // Inversează întregul array
    reverse(arr, 0, n - 1);
    
    // Inversează primele k elemente
    reverse(arr, 0, k - 1);
    
    // Inversează restul elementelor
    reverse(arr, k, n - 1);
}
```

### Rotire la Stânga

```java
public static void rotate_stanga(int[] arr, int n, int k) {
    k = k % n;
    if (k == 0) return;
    
    // Inversează primele k elemente
    reverse(arr, 0, k - 1);
    
    // Inversează restul elementelor
    reverse(arr, k, n - 1);
    
    // Inversează întregul array
    reverse(arr, 0, n - 1);
}
```

### Cum Funcționează Reversal Algorithm

```
Array: [1, 2, 3, 4, 5, 6, 7]
K = 3 (rotație la dreapta)

Pas 1: Inversează tot array-ul
[7, 6, 5, 4, 3, 2, 1]

Pas 2: Inversează primele k elemente
[5, 6, 7, 4, 3, 2, 1]

Pas 3: Inversează restul elementelor
[5, 6, 7, 1, 2, 3, 4] ✅
```

### Complexitate

- **Timp**: O(n) - trei inversări, fiecare O(n)
- **Spațiu**: O(1) - doar variabile temporare

### Metode Alternative

#### Metoda 2: Folosind Array Auxiliar

```java
public static void rotate_dreapta_auxiliar(int[] arr, int n, int k) {
    k = k % n;
    if (k == 0) return;
    
    int temp[k];
    
    // Salvează ultimele k elemente
    for (int i = 0; i < k; i++) {
        temp[i] = arr[n - k + i];
    }
    
    // Mută elementele la dreapta
    for (int i = n - 1; i >= k; i--) {
        arr[i] = arr[i - k];
    }
    
    // Restaurează primele k elemente
    for (int i = 0; i < k; i++) {
        arr[i] = temp[i];
    }
}
```

**Complexitate**: O(n) timp, O(k) spațiu

#### Metoda 3: Cyclic Replacement

```java
public static void rotate_dreapta_cyclic(int[] arr, int n, int k) {
    k = k % n;
    if (k == 0) return;
    
    int count = 0;
    for (int start = 0; count < n; start++) {
        int current = start;
        int prev = arr[start];
        
        do {
            int next = (current + k) % n;
            int temp = arr[next];
            arr[next] = prev;
            prev = temp;
            current = next;
            count++;
        } while (start != current);
    }
}
```

**Complexitate**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Rotație buffer**: Rotește un buffer circular pentru procesare
2. **Shift program**: Schimbă programul cu k zile
3. **Rotație playlist**: Rotește melodiile într-o playlist
4. **Circular queue**: Implementează o coadă circulară

### Variante

#### Rotire Bidirecțională

```java
public static void rotate_bidirectional(int[] arr, int n, int k) {
    if (k > 0) {
        rotate_dreapta(arr, n, k);
    } else {
        rotate_stanga(arr, n, -k);
    }
}
```

#### Rotire Multiple Array-uri

```java
public static void rotate_multiple(int[] arr, int n, int[] k, int m) {
    for (int i = 0; i < m; i++) {
        rotate_dreapta(arr, n, k[i]);
    }
}
```

## 🎯 Concepte Cheie

1. **Normalizare k**: k % n pentru a evita rotații inutile
2. **Reversal algorithm**: Eficient și în loc (O(1) spațiu)
3. **Cyclic replacement**: Alternativă eficientă
4. **In-place**: Modifică array-ul original fără memorie suplimentară mare

## 📝 Exemple Practice

```java
// Verifică dacă un array poate fi rotit pentru a deveni alt array
public static int poate_fi_rotat(int[] arr1, int n1, int[] arr2, int n2) {
    if (n1 != n2) return 0;
    
    // Găsește poziția primului element din arr1 în arr2
    int start = -1;
    for (int i = 0; i < n2; i++) {
        if (arr2[i] == arr1[0]) {
            start = i;
            break;
        }
    }
    
    if (start == -1) return 0;
    
    // Verifică dacă elementele se potrivesc
    for (int i = 0; i < n1; i++) {
        if (arr1[i] != arr2[(start + i) % n2]) {
            return 0;
        }
    }
    
    return 1;
}
```

## 🔗 Legături

- Concepte anterioare: Array - Probleme Mixte (Day 25)
- Concepte următoare: Array - Găsire Element Majoritar (Day 27)

## 💻 Probleme LeetCode

- [Rotate Array](https://leetcode.com/problems/rotate-array/)
- [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/)
- [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
