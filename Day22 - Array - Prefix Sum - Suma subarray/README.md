# Day 22 - Arrays: Prefix Sum - Sumă Subarray

## 📚 Teorie

### Problema Sumă Subarray cu Prefix Sum

Folosind prefix sum, putem calcula rapid suma oricărui subarray și rezolva probleme complexe eficient.

### Analogie din Viața Reală

Imaginează-ți că ai un **extras de cont bancar** cu solduri cumulate:
- Fiecare linie arată soldul cumulat până la acea dată
- Pentru a ști cât ai cheltuit între două date, scazi soldul de la prima dată din soldul de la a doua dată
- Nu trebuie să aduni toate tranzacțiile - doar faci o scădere
- Rezultatul: calcul instant al cheltuielilor pentru orice perioadă

### Algoritm Complet

```java
public static int suma_subarray_optimizat(int[] arr, int n, int stanga, int dreapta) {
    // Construiește prefix sum
    int prefix[n];
    prefix[0] = arr[0];
    
    for (int i = 1; i < n; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
    }
    
    // Calculează suma subarray [stanga..dreapta]
    if (stanga == 0) {
        return prefix[dreapta];
    }
    return prefix[dreapta] - prefix[stanga - 1];
}
```

### Exemplu Pas cu Pas

```
Array: [2, 8, 3, 9, 6, 5, 4]

Prefix Sum: [2, 10, 13, 22, 28, 33, 37]

Suma subarray [1..4] (elementele 8, 3, 9, 6):
= prefix[4] - prefix[0]
= 28 - 2
= 26 ✅

Verificare: 8 + 3 + 9 + 6 = 26 ✅
```

### Complexitate

- **Preprocesare**: O(n) - o singură dată
- **Query**: O(1) - pentru fiecare query
- **Total pentru m query-uri**: O(n + m) în loc de O(n × m)

### Exemple din Viața Reală

1. **Analiză vânzări**: Calculează vânzările pentru orice perioadă
2. **Statistici trafic**: Analizează traficul pentru orice interval de timp
3. **Calcul profit**: Calculează profitul pentru orice perioadă
4. **Analiză performanță**: Evaluează performanța pentru orice interval

### Variante

#### Găsește Subarray cu Sumă Țintă

```java
public static int gaseste_subarray_suma(int[] arr, int n, int target) {
    int prefix[n];
    prefix[0] = arr[0];
    
    for (int i = 1; i < n; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
    }
    
    // Folosește hash map pentru O(n) soluție
    int[] hash = {0};  // Ajustează dimensiunea
    
    for (int i = 0; i < n; i++) {
        int suma_curenta = prefix[i];
        
        // Dacă suma curentă este ținta
        if (suma_curenta == target) {
            return 1;  // Subarray [0..i]
        }
        
        // Dacă (suma_curenta - target) există în hash
        int diferenta = suma_curenta - target;
        if (diferenta >= 0 && hash[diferenta] > 0) {
            return 1;  // Subarray găsit
        }
        
        hash[suma_curenta]++;
    }
    
    return 0;  // Nu s-a găsit
}
```

#### Găsește Numărul de Subarray-uri cu Sumă Țintă

```java
public static int numara_subarray_suma(int[] arr, int n, int target) {
    int prefix[n];
    prefix[0] = arr[0];
    
    for (int i = 1; i < n; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
    }
    
    int count = 0;
    int[] hash = {0};
    hash[0] = 1;  // Suma 0 apare o dată (subarray gol)
    
    for (int i = 0; i < n; i++) {
        int diferenta = prefix[i] - target;
        
        if (diferenta >= 0) {
            count += hash[diferenta];
        }
        
        hash[prefix[i]]++;
    }
    
    return count;
}
```

#### Găsește Subarray-ul cu Sumă Maximă

```java
public static int suma_maxima_subarray(int[] arr, int n) {
    int prefix[n];
    prefix[0] = arr[0];
    
    int min_prefix = 0;  // Minimum prefix sum până acum
    int suma_maxima = arr[0];
    
    for (int i = 1; i < n; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
        
        // Suma maximă = prefix[i] - min_prefix
        int suma_curenta = prefix[i] - min_prefix;
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
        
        // Actualizează min_prefix
        if (prefix[i] < min_prefix) {
            min_prefix = prefix[i];
        }
    }
    
    return suma_maxima;
}
```

## 🎯 Concepte Cheie

1. **Preprocesare O(n)**: Construiește prefix sum o singură dată
2. **Query O(1)**: Calculează suma rapid folosind scădere
3. **Hash map**: Combină cu hash map pentru probleme complexe
4. **Optimizare**: De la O(n²) la O(n) pentru multe query-uri

## 📝 Exemple Practice

```java
// Găsește toate subarray-urile cu sumă țintă
public static void toate_subarray_suma(int[] arr, int n, int target) {
    int prefix[n];
    prefix[0] = arr[0];
    
    for (int i = 1; i < n; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
    }
    
    for (int i = 0; i < n; i++) {
        for (int j = i; j < n; j++) {
            int suma = (i == 0) ? prefix[j] : prefix[j] - prefix[i - 1];
            if (suma == target) {
                System.out.println("Subarray [%d..%d]\n" + i, j);
            }
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Prefix Sum - Concept și Aplicații (Day 21)
- Concepte următoare: Kadane Algorithm - Sumă Maximă (Day 23)

## 💻 Probleme LeetCode

- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/)
- [Maximum Size Subarray Sum Equals k](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/)
- [Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/)
