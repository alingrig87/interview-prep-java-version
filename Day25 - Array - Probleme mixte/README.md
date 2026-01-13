# Day 25 - Arrays: Probleme Mixte

## 📚 Teorie

### Probleme Mixte cu Arrays

Acum că ai învățat multiple tehnici (two pointers, sliding window, prefix sum, Kadane), putem aplica aceste concepte la probleme complexe care combină multiple tehnici.

### Analogie din Viața Reală

Imaginează-ți că ești un **consultant** care rezolvă probleme complexe:
- Uneori trebuie să folosești mai multe unelte simultan
- Combină tehnici diferite pentru soluții optimale
- Adaptează abordarea în funcție de problemă
- Rezultatul: soluții eficiente pentru probleme reale

### 1. Container With Most Water

Găsește două linii care formează containerul cu cea mai mare cantitate de apă.

```java
public static int max_water(int[] height, int n) {
    int stanga = 0, dreapta = n - 1;
    int max_volum = 0;
    
    while (stanga < dreapta) {
        int latime = dreapta - stanga;
        int inaltime = (height[stanga] < height[dreapta]) ? 
                       height[stanga] : height[dreapta];
        int volum = latime * inaltime;
        
        if (volum > max_volum) {
            max_volum = volum;
        }
        
        // Mută pointerul cu înălțimea mai mică
        if (height[stanga] < height[dreapta]) {
            stanga++;
        } else {
            dreapta--;
        }
    }
    
    return max_volum;
}
```

**Tehnică**: Two Pointers

### 2. Trapping Rain Water

Calculează câtă apă poate fi capturată între ziduri.

```java
public static int trap_water(int[] height, int n) {
    if (n <= 2) return 0;
    
    int stanga = 0, dreapta = n - 1;
    int max_stanga = 0, max_dreapta = 0;
    int apa_totala = 0;
    
    while (stanga < dreapta) {
        if (height[stanga] < height[dreapta]) {
            if (height[stanga] >= max_stanga) {
                max_stanga = height[stanga];
            } else {
                apa_totala += max_stanga - height[stanga];
            }
            stanga++;
        } else {
            if (height[dreapta] >= max_dreapta) {
                max_dreapta = height[dreapta];
            } else {
                apa_totala += max_dreapta - height[dreapta];
            }
            dreapta--;
        }
    }
    
    return apa_totala;
}
```

**Tehnică**: Two Pointers cu tracking de maxime

### 3. Product of Array Except Self

Găsește produsul tuturor elementelor exceptând elementul curent.

```java
public static void product_except_self(int[] arr, int n, int[] rezultat) {
    // Calculează produsul de la stânga
    rezultat[0] = 1;
    for (int i = 1; i < n; i++) {
        rezultat[i] = rezultat[i - 1] * arr[i - 1];
    }
    
    // Calculează produsul de la dreapta și înmulțește
    int produs_dreapta = 1;
    for (int i = n - 1; i >= 0; i--) {
        rezultat[i] *= produs_dreapta;
        produs_dreapta *= arr[i];
    }
}
```

**Tehnică**: Prefix/Postfix Product

### 4. Rotate Array

Rotește array-ul la dreapta cu k poziții.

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

public static void rotate_array(int[] arr, int n, int k) {
    k = k % n;  // Normalizează k
    if (k == 0) return;
    
    // Inversează întregul array
    reverse(arr, 0, n - 1);
    
    // Inversează primele k elemente
    reverse(arr, 0, k - 1);
    
    // Inversează restul elementelor
    reverse(arr, k, n - 1);
}
```

**Tehnică**: Reversal Algorithm

### 5. Find All Duplicates in Array

Găsește toate duplicatele într-un array (fără memorie suplimentară).

```java
public static void gaseste_duplicate(int[] arr, int n, int[] rezultat, int* count) {
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        int index = abs(arr[i]) - 1;
        
        if (arr[index] < 0) {
            // Am văzut deja acest număr
            rezultat[(*count)++] = abs(arr[i]);
        } else {
            // Marchează ca văzut
            arr[index] = -arr[index];
        }
    }
    
    // Restaurează array-ul original
    for (int i = 0; i < n; i++) {
        arr[i] = abs(arr[i]);
    }
}
```

**Tehnică**: Folosește array-ul ca hash map (numerele sunt în intervalul [1, n])

### Exemple din Viața Reală

1. **Container cu apă**: Optimizează stocarea apei între ziduri
2. **Traping rain**: Calculează acumularea apei de ploaie
3. **Produs fără element**: Calculează statistici fără un element
4. **Rotație**: Reorganizează datele circular
5. **Detectare duplicate**: Găsește intrări duplicate în baze de date

## 🎯 Concepte Cheie

1. **Combinare tehnici**: Folosește multiple abordări pentru o problemă
2. **Optimizare spațiu**: Folosește array-ul original ca structură auxiliară
3. **Pattern recognition**: Identifică ce tehnică se potrivește
4. **Adaptare**: Modifică algoritmii pentru probleme similare

## 📝 Exemple Practice

```java
// Găsește elementul majoritar (apare > n/2 ori)
public static int element_majoritar(int[] arr, int n) {
    int candidat = arr[0];
    int count = 1;
    
    // Faza 1: Găsește candidatul
    for (int i = 1; i < n; i++) {
        if (arr[i] == candidat) {
            count++;
        } else {
            count--;
            if (count == 0) {
                candidat = arr[i];
                count = 1;
            }
        }
    }
    
    // Faza 2: Verifică dacă este majoritar
    count = 0;
    for (int i = 0; i < n; i++) {
        if (arr[i] == candidat) {
            count++;
        }
    }
    
    return (count > n / 2) ? candidat : -1;
}
```

## 🔗 Legături

- Concepte anterioare: Kadane Algorithm - Variante (Day 24)
- Concepte următoare: Array - Rotire Array (Day 26)

## 💻 Probleme LeetCode

- [Container With Most Water](https://leetcode.com/problems/container-with-most-water/)
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)
