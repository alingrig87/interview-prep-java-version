import java.util.ArrayList;
import java.util.Arrays;

# Day 07 - Arrays: Sortare Merge Sort

## 📚 Teorie

### Ce este Merge Sort?

**Merge Sort** este un algoritm de sortare eficient care folosește tehnica **Divide and Conquer** (Împarte și Cuceră). Algoritmul împarte array-ul în jumătăți, le sortează recursiv, apoi le combină (merge) înapoi într-un array sortat.

### Analogie din Viața Reală

Imaginează-ți că ai **două pachete de cărți de joc sortate**:
- Ai două pachete, fiecare cu cărți sortate
- Compară prima carte din fiecare pachet
- Ia cartea mai mică și o pui într-un pachet nou
- Repetă până când ai combinat ambele pachete
- Rezultatul: un pachet sortat mai mare

### Algoritm - Divide and Conquer

```java
public static void merge_sort(int[] arr, int stanga, int dreapta) {
    if (stanga < dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        
        // Sortează prima jumătate
        merge_sort(arr, stanga, mijloc);
        
        // Sortează a doua jumătate
        merge_sort(arr, mijloc + 1, dreapta);
        
        // Combină jumătățile sortate
        merge(arr, stanga, mijloc, dreapta);
    }
}
```

### Funcția Merge

```java
public static void merge(int[] arr, int stanga, int mijloc, int dreapta) {
    int n1 = mijloc - stanga + 1;
    int n2 = dreapta - mijloc;
    
    // Creează array-uri temporare
    int L[n1], R[n2];
    
    // Copiază datele în array-uri temporare
    for (int i = 0; i < n1; i++)
        L[i] = arr[stanga + i];
    for (int j = 0; j < n2; j++)
        R[j] = arr[mijloc + 1 + j];
    
    // Combină array-urile temporare înapoi în arr[]
    int i = 0, j = 0, k = stanga;
    while (i < n1 && j < n2) {
        if (L[i] <= R[j]) {
            arr[k] = L[i];
            i++;
        } else {
            arr[k] = R[j];
            j++;
        }
        k++;
    }
    
    // Copiază elementele rămase
    while (i < n1) {
        arr[k] = L[i];
        i++;
        k++;
    }
    while (j < n2) {
        arr[k] = R[j];
        j++;
        k++;
    }
}
```

### Cum Funcționează

1. **Divide**: Împarte array-ul în două jumătăți
2. **Conquer**: Sortează recursiv fiecare jumătate
3. **Combine**: Combină jumătățile sortate într-un array sortat

### Exemplu Pas cu Pas

```
Array inițial: [38, 27, 43, 3, 9, 82, 10]

Divide:
[38, 27, 43, 3]  |  [9, 82, 10]

Divide din nou:
[38, 27]  |  [43, 3]  |  [9, 82]  |  [10]

Divide până la elemente individuale:
[38]  [27]  [43]  [3]  [9]  [82]  [10]

Merge (combină):
[27, 38]  [3, 43]  [9, 82]  [10]

Merge din nou:
[3, 27, 38, 43]  [9, 10, 82]

Merge final:
[3, 9, 10, 27, 38, 43, 82]
```

### Complexitate

- **Timp Best Case**: O(n log n)
- **Timp Average Case**: O(n log n)
- **Timp Worst Case**: O(n log n) - întotdeauna aceeași performanță
- **Spațiu**: O(n) - necesită memorie suplimentară pentru array-uri temporare

### Exemple din Viața Reală

1. **Sortare dosare**: Împarte dosarele în două, sortează fiecare grupă, apoi le combină
2. **Organizare cărți**: Împarte biblioteca în secțiuni, sortează fiecare, apoi le unifici
3. **Sortare studenți**: Împarte lista în două, sortează fiecare grupă, apoi le combini
4. **Merge două liste sortate**: Combină două liste de cumpărături sortate alfabetic

### Avantaje

- ✅ Performanță garantată O(n log n) în toate cazurile
- ✅ Stabil (păstrează ordinea elementelor egale)
- ✅ Predictibil (nu depinde de datele de intrare)
- ✅ Excelent pentru array-uri mari
- ✅ Paralelizabil (poate fi împărțit pe mai multe procesoare)

### Dezavantaje

- ❌ Necesită memorie suplimentară O(n)
- ❌ Nu este sortare în loc (nu poate sorta în memorie limitată)
- ❌ Overhead de recursivitate
- ❌ Mai lent decât algoritmi O(n) pentru array-uri mici

### Când să Folosești Merge Sort

✅ **Folosește când**:
- Ai nevoie de performanță garantată O(n log n)
- Memoria nu este o problemă
- Vrei un algoritm stabil
- Ai array-uri mari

❌ **Evită când**:
- Memoria este limitată
- Array-urile sunt foarte mici
- Ai nevoie de sortare în loc

## 🎯 Concepte Cheie

1. **Divide and Conquer**: Împarte problema în subprobleme mai mici
2. **Recursivitate**: Sortează recursiv fiecare jumătate
3. **Merge**: Combină două array-uri sortate într-unul singur
4. **Stabil**: Păstrează ordinea elementelor egale

## 📝 Exemple Practice

```java
// Wrapper function pentru ușurință
public static void merge_sort_wrapper(int[] arr, int n) {
    merge_sort(arr, 0, n - 1);
}
```

## 🔗 Legături

- Concepte anterioare: Insertion Sort (Day 06)
- Concepte următoare: Quick Sort (Day 08)

## 💻 Probleme LeetCode

- [Sort an Array](https://leetcode.com/problems/sort-an-array/)
- [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)
- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)
