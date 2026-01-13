# Day 19 - Arrays: Sliding Window - Lungime Fixă

## 📚 Teorie

### Sliding Window cu Lungime Fixă

Când dimensiunea ferestrei este fixă (cunoscută înainte), putem optimiza algoritmul eliminând nevoia de a menține un hash map sau de a contracta fereastra.

### Analogie din Viața Reală

Imaginează-ți că ai o **fereastră de dimensiune fixă** pe un zid:
- Fereastra are exact k unități de lățime
- O muți pas cu pas de la stânga la dreapta
- La fiecare pas, vezi exact k unități
- Nu trebuie să ajustezi dimensiunea - este întotdeauna aceeași
- Rezultatul: procesare foarte eficientă și simplă

### Algoritm Standard

```java
public static int suma_maxima_fereastra_fixa(int[] arr, int n, int k) {
    // Verifică dacă k este valid
    if (k > n) return -1;
    
    // Calculează suma primei ferestre
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    int suma_maxima = suma_curenta;
    
    // Alunecă fereastra
    for (int i = k; i < n; i++) {
        // Elimină elementul care iese (la stânga)
        suma_curenta -= arr[i - k];
        // Adaugă elementul care intră (la dreapta)
        suma_curenta += arr[i];
        
        // Actualizează maximul
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
    }
    
    return suma_maxima;
}
```

### Cum Funcționează

1. **Inițializare**: Calculează suma primei ferestre de dimensiune k
2. **Alunecare**: Pentru fiecare poziție nouă:
   - Elimină elementul care iese (arr[i - k])
   - Adaugă elementul care intră (arr[i])
3. **Actualizare**: Actualizează rezultatul (maxim, minim, etc.)
4. **Eficiență**: O(1) actualizare la fiecare pas în loc de O(k)

### Exemplu Pas cu Pas

```
Array: [1, 4, 2, 10, 23, 3, 1, 0, 20]
K = 4

Fereastra 1: [1, 4, 2, 10] → suma = 17
Fereastra 2: [4, 2, 10, 23] → suma = 39 (elimină 1, adaugă 23)
Fereastra 3: [2, 10, 23, 3] → suma = 38 (elimină 4, adaugă 3)
Fereastra 4: [10, 23, 3, 1] → suma = 37 (elimină 2, adaugă 1)
Fereastra 5: [23, 3, 1, 0] → suma = 27 (elimină 10, adaugă 0)
Fereastra 6: [3, 1, 0, 20] → suma = 24 (elimină 23, adaugă 20)

Suma maximă = 39
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(1) - doar câteva variabile

### Avantaje față de Brute Force

**Brute Force**: O(n × k)
```java
// Ineficient - recalculează suma de fiecare dată
for (int i = 0; i <= n - k; i++) {
    int suma = 0;
    for (int j = i; j < i + k; j++) {
        suma += arr[j];  // Recalculare completă
    }
}
```

**Sliding Window**: O(n)
```java
// Eficient - doar actualizează diferența
suma_curenta = suma_curenta - arr[i - k] + arr[i];
```

### Exemple din Viața Reală

1. **Media mobilă**: Calculează media ultimelor k zile de temperatură
2. **Analiză trafic**: Monitorizează traficul pe ultimele 5 minute
3. **Detectare pattern**: Caută un pattern de lungime fixă într-un stream
4. **Optimizare cache**: Analizează ultimele k accesări

### Variante

#### Găsește Media Maximă

```java
float media_maxima(int[] arr, int n, int k) {
    if (k > n) return -1;
    
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    float media_maxima = (float)suma_curenta / k;
    
    for (int i = k; i < n; i++) {
        suma_curenta = suma_curenta - arr[i - k] + arr[i];
        float media_curenta = (float)suma_curenta / k;
        if (media_curenta > media_maxima) {
            media_maxima = media_curenta;
        }
    }
    
    return media_maxima;
}
```

#### Găsește Suma Minimă

```java
public static int suma_minima(int[] arr, int n, int k) {
    if (k > n) return -1;
    
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    int suma_minima = suma_curenta;
    
    for (int i = k; i < n; i++) {
        suma_curenta = suma_curenta - arr[i - k] + arr[i];
        if (suma_curenta < suma_minima) {
            suma_minima = suma_curenta;
        }
    }
    
    return suma_minima;
}
```

#### Găsește Poziția Ferestrei cu Sumă Maximă

```java
public static void fereastra_suma_maxima(int[] arr, int n, int k, int* start, int* suma_max) {
    if (k > n) {
        *start = -1;
        *suma_max = -1;
        return;
    }
    
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    *suma_max = suma_curenta;
    *start = 0;
    
    for (int i = k; i < n; i++) {
        suma_curenta = suma_curenta - arr[i - k] + arr[i];
        if (suma_curenta > *suma_max) {
            *suma_max = suma_curenta;
            *start = i - k + 1;
        }
    }
}
```

## 🎯 Concepte Cheie

1. **Dimensiune fixă**: Fereastra are întotdeauna aceeași dimensiune k
2. **Actualizare O(1)**: Doar adaugi și elimini un element
3. **Eficiență**: O(n) în loc de O(n × k)
4. **Simplitate**: Algoritm foarte simplu de implementat

## 📝 Exemple Practice

```java
// Verifică dacă există o fereastră cu sumă >= target
public static int exista_fereastra_suma(int[] arr, int n, int k, int target) {
    if (k > n) return 0;
    
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    if (suma_curenta >= target) return 1;
    
    for (int i = k; i < n; i++) {
        suma_curenta = suma_curenta - arr[i - k] + arr[i];
        if (suma_curenta >= target) return 1;
    }
    
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Sliding Window - Substring Caractere Unice (Day 18)
- Concepte următoare: Sliding Window - Probleme Complexe (Day 20)

## 💻 Probleme LeetCode

- [Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/)
- [Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/)
- [Permutation in String](https://leetcode.com/problems/permutation-in-string/)
