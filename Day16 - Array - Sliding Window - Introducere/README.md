# Day 16 - Arrays: Sliding Window - Introducere

## 📚 Teorie

### Ce este Sliding Window?

**Sliding Window** (Fereastră Glisantă) este o tehnică de algoritm care menține o "fereastră" (subarray) de dimensiune fixă sau variabilă care "alunecă" prin array pentru a rezolva probleme eficient, adesea reducând complexitatea de la O(n²) sau O(n³) la O(n).

### Analogie din Viața Reală

Imaginează-ți că ai o **fereastră care se mișcă** pe un zid:
- Fereastra are o anumită lățime
- O muți de la stânga la dreapta
- La fiecare poziție, vezi ce este în fereastră
- Nu trebuie să recalculezi totul - doar actualizezi ce intră și ce iese
- Rezultatul: procesare eficientă a tuturor secțiunilor

### Tipuri de Sliding Window

#### 1. Fixed Size Window (Fereastră de Dimensiune Fixă)

```java
public static int suma_maxima_fereastra_fixa(int[] arr, int n, int k) {
    // Calculează suma primei ferestre
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    int suma_maxima = suma_curenta;
    
    // Alunecă fereastra
    for (int i = k; i < n; i++) {
        // Elimină elementul care iese
        suma_curenta -= arr[i - k];
        // Adaugă elementul care intră
        suma_curenta += arr[i];
        
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
    }
    
    return suma_maxima;
}
```

#### 2. Variable Size Window (Fereastră de Dimensiune Variabilă)

```java
public static int lungime_minima_subarray(int[] arr, int n, int target) {
    int stanga = 0;
    int suma = 0;
    int lungime_minima = n + 1;
    
    for (int dreapta = 0; dreapta < n; dreapta++) {
        suma += arr[dreapta];
        
        // Contractează fereastra din stânga
        while (suma >= target) {
            int lungime_curenta = dreapta - stanga + 1;
            if (lungime_curenta < lungime_minima) {
                lungime_minima = lungime_curenta;
            }
            suma -= arr[stanga];
            stanga++;
        }
    }
    
    return (lungime_minima > n) ? 0 : lungime_minima;
}
```

### Cum Funcționează

1. **Inițializare**: Creează fereastra inițială
2. **Procesare**: Procesează elementele din fereastră
3. **Alunecare**: Mută fereastra (elimină un element, adaugă altul)
4. **Actualizare**: Actualizează rezultatul fără recalculare completă

### Exemplu Pas cu Pas - Fixed Window

```
Array: [1, 4, 2, 10, 23, 3, 1, 0, 20]
K = 4 (dimensiunea ferestrei)

Fereastra 1: [1, 4, 2, 10] → suma = 17
Fereastra 2: [4, 2, 10, 23] → suma = 39 (elimină 1, adaugă 23)
Fereastra 3: [2, 10, 23, 3] → suma = 38 (elimină 4, adaugă 3)
Fereastra 4: [10, 23, 3, 1] → suma = 37 (elimină 2, adaugă 1)
...
```

### Complexitate

- **Timp**: O(n) - fiecare element este vizitat de maximum 2 ori
- **Spațiu**: O(1) - doar câteva variabile

### Exemple din Viața Reală

1. **Media mobilă**: Calculează media ultimelor k zile de temperatură
2. **Monitorizare trafic**: Analizează traficul pe ultimele 5 minute
3. **Detectare pattern**: Caută un pattern într-un stream de date
4. **Optimizare rețea**: Găsește cea mai bună secțiune dintr-un stream

### Avantaje

- ✅ Reduce complexitatea de la O(n²) la O(n)
- ✅ Eficient în spațiu (O(1) memorie suplimentară)
- ✅ Simplu de implementat
- ✅ Optim pentru stream-uri de date

### Când să Folosești Sliding Window

✅ **Folosește când**:
- Cauți subarray-uri sau substring-uri
- Problema implică "consecutive" sau "contiguous"
- Vrei să optimizezi de la O(n²) la O(n)
- Ai nevoie de sume, medii sau alte statistici pe subarray-uri

## 🎯 Concepte Cheie

1. **Fereastră**: O secțiune continuă a array-ului
2. **Alunecare**: Mutarea ferestrei prin array
3. **Actualizare eficientă**: Nu recalculezi totul, doar actualizezi diferența
4. **Fixed vs Variable**: Dimensiune fixă sau variabilă în funcție de problemă

## 📝 Exemple Practice

```java
// Găsește media maximă pentru o fereastră de dimensiune k
float media_maxima(int[] arr, int n, int k) {
    int suma_maxima = 0;
    int suma_curenta = 0;
    
    // Prima fereastră
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    suma_maxima = suma_curenta;
    
    // Alunecă fereastra
    for (int i = k; i < n; i++) {
        suma_curenta = suma_curenta - arr[i - k] + arr[i];
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
    }
    
    return (float)suma_maxima / k;
}
```

## 🔗 Legături

- Concepte anterioare: Two Pointers - Probleme Complexe (Day 15)
- Concepte următoare: Sliding Window - Sumă Maximă Subarray (Day 17)

## 💻 Probleme LeetCode

- [Maximum Average Subarray](https://leetcode.com/problems/maximum-average-subarray-i/)
- [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)
- [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
