# Day 27 - Arrays: Găsire Element Majoritar

## 📚 Teorie

### Problema Element Majoritar

Găsește elementul care apare de mai mult de n/2 ori într-un array (Boyer-Moore Majority Vote Algorithm).

### Analogie din Viața Reală

Imaginează-ți o **alegere cu voturi**:
- Fiecare persoană votează pentru un candidat
- Candidatul majoritar are peste 50% din voturi
- Poți găsi candidatul majoritar numărând voturile
- Rezultatul: identificare rapidă a câștigătorului

### Algoritm Boyer-Moore

```java
public static int element_majoritar(int[] arr, int n) {
    // Faza 1: Găsește candidatul
    int candidat = arr[0];
    int count = 1;
    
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
    
    // Faza 2: Verifică dacă candidatul este majoritar
    count = 0;
    for (int i = 0; i < n; i++) {
        if (arr[i] == candidat) {
            count++;
        }
    }
    
    return (count > n / 2) ? candidat : -1;
}
```

### Cum Funcționează

1. **Faza 1 - Găsire candidat**: 
   - Parcurge array-ul menținând un candidat și un contor
   - Când vezi candidatul, incrementează contorul
   - Când vezi alt element, decrementează contorul
   - Când contorul ajunge la 0, schimbă candidatul

2. **Faza 2 - Verificare**:
   - Numără aparițiile candidatului
   - Dacă apare > n/2 ori, este majoritar

### Exemplu Pas cu Pas

```
Array: [3, 3, 4, 2, 4, 4, 2, 4, 4]

Faza 1 - Găsire candidat:
i=0: candidat=3, count=1
i=1: candidat=3, count=2
i=2: candidat=3, count=1 (4 != 3)
i=3: candidat=3, count=0 (2 != 3) → candidat=2, count=1
i=4: candidat=2, count=0 (4 != 2) → candidat=4, count=1
i=5: candidat=4, count=2
i=6: candidat=4, count=1 (2 != 4)
i=7: candidat=4, count=2
i=8: candidat=4, count=3

Candidat = 4

Faza 2 - Verificare:
Numără aparițiile lui 4: 5 apariții
5 > 9/2 = 4.5 ✅ → 4 este majoritar
```

### Complexitate

- **Timp**: O(n) - două parcurgeri
- **Spațiu**: O(1) - doar câteva variabile

### De Ce Funcționează?

**Intuiție**: Dacă un element apare de mai mult de n/2 ori, atunci chiar dacă "anulezi" fiecare apariție cu un element diferit, va rămâne cel puțin o apariție.

### Exemple din Viața Reală

1. **Alegere**: Găsește candidatul cu peste 50% din voturi
2. **Detectare fraudă**: Identifică tranzacții suspecte care apar prea des
3. **Analiză date**: Găsește valoarea care domină într-un set de date
4. **Sistem de vot**: Identifică opțiunea majoritară

### Variante

#### Element Majoritar II (apare > n/3 ori)

```java
public static void elemente_majoritare_2(int[] arr, int n, int[] rezultat, int* count) {
    int candidat1 = -1, candidat2 = -1;
    int count1 = 0, count2 = 0;
    
    // Faza 1: Găsește doi candidați
    for (int i = 0; i < n; i++) {
        if (arr[i] == candidat1) {
            count1++;
        } else if (arr[i] == candidat2) {
            count2++;
        } else if (count1 == 0) {
            candidat1 = arr[i];
            count1 = 1;
        } else if (count2 == 0) {
            candidat2 = arr[i];
            count2 = 1;
        } else {
            count1--;
            count2--;
        }
    }
    
    // Faza 2: Verifică candidații
    count1 = 0;
    count2 = 0;
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        if (arr[i] == candidat1) count1++;
        else if (arr[i] == candidat2) count2++;
    }
    
    if (count1 > n / 3) {
        rezultat[(*count)++] = candidat1;
    }
    if (count2 > n / 3) {
        rezultat[(*count)++] = candidat2;
    }
}
```

#### Element Majoritar General (apare > n/k ori)

```java
public static void elemente_majoritare_k(int[] arr, int n, int k, int[] rezultat, int* count) {
    // Poate exista maximum k-1 elemente majoritare
    int candidați[k - 1];
    int contoare[k - 1];
    
    // Inițializează
    for (int i = 0; i < k - 1; i++) {
        candidați[i] = -1;
        contoare[i] = 0;
    }
    
    // Faza 1: Găsește candidații
    for (int i = 0; i < n; i++) {
        int j;
        for (j = 0; j < k - 1; j++) {
            if (arr[i] == candidați[j]) {
                contoare[j]++;
                break;
            }
        }
        
        if (j == k - 1) {
            // Caută un slot liber
            for (j = 0; j < k - 1; j++) {
                if (contoare[j] == 0) {
                    candidați[j] = arr[i];
                    contoare[j] = 1;
                    break;
                }
            }
            
            // Dacă nu există slot liber, decrementează toate
            if (j == k - 1) {
                for (j = 0; j < k - 1; j++) {
                    contoare[j]--;
                }
            }
        }
    }
    
    // Faza 2: Verifică candidații
    *count = 0;
    for (int i = 0; i < k - 1; i++) {
        if (candidați[i] != -1) {
            int count_actual = 0;
            for (int j = 0; j < n; j++) {
                if (arr[j] == candidați[i]) {
                    count_actual++;
                }
            }
            if (count_actual > n / k) {
                rezultat[(*count)++] = candidați[i];
            }
        }
    }
}
```

## 🎯 Concepte Cheie

1. **Boyer-Moore**: Algoritm elegant pentru element majoritar
2. **Două faze**: Găsire candidat + verificare
3. **O(n) timp**: Eficient pentru array-uri mari
4. **O(1) spațiu**: Nu necesită memorie suplimentară

## 📝 Exemple Practice

```java
// Verifică dacă un element este majoritar
public static int este_majoritar(int[] arr, int n, int element) {
    int count = 0;
    for (int i = 0; i < n; i++) {
        if (arr[i] == element) {
            count++;
        }
    }
    return count > n / 2;
}
```

## 🔗 Legături

- Concepte anterioare: Array - Rotire Array (Day 26)
- Concepte următoare: Array - Probleme cu Frecvențe (Day 28)

## 💻 Probleme LeetCode

- [Majority Element](https://leetcode.com/problems/majority-element/)
- [Majority Element II](https://leetcode.com/problems/majority-element-ii/)
- [Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/)
