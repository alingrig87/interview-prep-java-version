# Day 09 - Arrays: Comparație Algoritmi Sortare

## 📚 Teorie

### De Ce Să Comparăm Algoritmii de Sortare?

Înțelegerea diferențelor dintre algoritmii de sortare te ajută să alegi algoritmul potrivit pentru fiecare situație. Fiecare algoritm are avantaje și dezavantaje specifice.

### Tabel Comparativ Complet

| Algoritm | Best Case | Average Case | Worst Case | Spațiu | Stabil | Când să Folosești |
|----------|-----------|-------------|------------|--------|--------|-------------------|
| **Bubble Sort** | O(n) | O(n²) | O(n²) | O(1) | ✅ | Array-uri foarte mici, educație |
| **Selection Sort** | O(n²) | O(n²) | O(n²) | O(1) | ❌ | Array-uri mici, minimizare schimbări |
| **Insertion Sort** | O(n) | O(n²) | O(n²) | O(1) | ✅ | Array-uri mici, date aproape sortate |
| **Merge Sort** | O(n log n) | O(n log n) | O(n log n) | O(n) | ✅ | Array-uri mari, sortare stabilă necesară |
| **Quick Sort** | O(n log n) | O(n log n) | O(n²) | O(log n) | ❌ | Array-uri mari, performanță medie bună |

### Complexitate Timp - Comparație Vizuală

```
n = 10:     Bubble/Selection/Insertion: ~100 operații
            Merge/Quick: ~33 operații

n = 100:    Bubble/Selection/Insertion: ~10,000 operații
            Merge/Quick: ~664 operații

n = 1000:   Bubble/Selection/Insertion: ~1,000,000 operații
            Merge/Quick: ~9,966 operații
```

### Complexitate Spațiu

- **O(1) - In-place**: Bubble, Selection, Insertion, Quick (average)
- **O(n) - Memorie suplimentară**: Merge Sort
- **O(log n) - Stivă recursivă**: Quick Sort (worst case)

### Stabilitate

**Algoritm stabil** = păstrează ordinea relativă a elementelor egale

```
Input: [3a, 2, 3b, 1, 3c]

Stabil (Merge, Insertion, Bubble):
Output: [1, 2, 3a, 3b, 3c]  ✅ Ordinea 3a, 3b, 3c păstrată

Instabil (Quick, Selection):
Output: [1, 2, 3b, 3a, 3c]  ❌ Ordinea 3a, 3b, 3c schimbată
```

### Alegerea Algoritmului Potrivit

#### 1. Array-uri Mici (< 50 elemente)

**Recomandare: Insertion Sort**
- Simplu și rapid pentru array-uri mici
- Eficient pentru date aproape sortate
- Overhead-ul algoritmilor O(n log n) este prea mare

**Exemplu**: Sortare note pentru o clasă mică

#### 2. Array-uri Mari (> 1000 elemente)

**Recomandare: Quick Sort sau Merge Sort**
- Quick Sort: mai rapid în practică, sortare în loc
- Merge Sort: performanță garantată, stabil

**Exemplu**: Sortare baze de date mari

#### 3. Date Aproape Sortate

**Recomandare: Insertion Sort**
- O(n) pentru date deja sortate
- Foarte rapid pentru date aproape sortate

**Exemplu**: Actualizare unei liste sortate cu câteva elemente noi

#### 4. Memorie Limitată

**Recomandare: Quick Sort sau Insertion Sort**
- Quick Sort: O(log n) memorie suplimentară
- Insertion Sort: O(1) memorie suplimentară

**Exemplu**: Sisteme embedded, dispozitive cu memorie limitată

#### 5. Sortare Stabilă Necesară

**Recomandare: Merge Sort sau Insertion Sort**
- Merge Sort: O(n log n) garantat, stabil
- Insertion Sort: O(n²) dar stabil și simplu

**Exemplu**: Sortare după mai multe criterii (nume, apoi prenume)

### Benchmark Practic

```
Array de 10,000 elemente aleatoare:

Bubble Sort:     ~2.5 secunde
Selection Sort: ~1.8 secunde
Insertion Sort: ~1.2 secunde
Merge Sort:     ~0.015 secunde
Quick Sort:     ~0.010 secunde
```

### Exemple din Viața Reală

1. **Bubble Sort**: Sortare manuală a cărților de joc (educațional)
2. **Selection Sort**: Alege cel mai bun candidat dintr-o listă mică
3. **Insertion Sort**: Adăugare cărți noi într-un pachet sortat
4. **Merge Sort**: Combinare două liste sortate (agende telefonice)
5. **Quick Sort**: Sortare rapidă a unor date mari (baze de date)

### Hibride și Optimizări

#### Timsort (folosit în Python)
- Combină Merge Sort și Insertion Sort
- Optimizat pentru date reale (aproape sortate, duplicate)
- O(n log n) worst case, O(n) best case

#### Introsort (folosit în Java++)
- Combină Quick Sort, Heap Sort și Insertion Sort
- Evită worst case O(n²) al Quick Sort
- O(n log n) garantat

## 🎯 Concepte Cheie

1. **Trade-offs**: Fiecare algoritm are compromisuri între timp, spațiu și complexitate
2. **Context**: Alegerea depinde de dimensiunea datelor și cerințele aplicației
3. **Stabilitate**: Important când ordinea elementelor egale contează
4. **Adaptivitate**: Unii algoritmi se adaptează la date aproape sortate

## 📝 Exemple Practice

```java
// Funcție care alege algoritmul optim
public static void sortare_optimizata(int[] arr, int n) {
    if (n < 50) {
        insertion_sort(arr, n);  // Mic, folosește Insertion
    } else if (n < 1000) {
        quick_sort(arr, 0, n - 1);  // Mediu, folosește Quick
    } else {
        merge_sort(arr, 0, n - 1);  // Mare, folosește Merge (garantat)
    }
}
```

## 🔗 Legături

- Concepte anterioare: Quick Sort (Day 08)
- Concepte următoare: Căutare Binară (Day 10)

## 💻 Probleme LeetCode

- [Sort an Array](https://leetcode.com/problems/sort-an-array/)
- [Kth Largest Element](https://leetcode.com/problems/kth-largest-element-in-an-array/)
- [Wiggle Sort II](https://leetcode.com/problems/wiggle-sort-ii/)
