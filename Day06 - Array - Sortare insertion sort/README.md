import java.util.ArrayList;
import java.util.Arrays;

# Day 06 - Arrays: Sortare Insertion Sort

## 📚 Teorie

### Ce este Insertion Sort?

**Insertion Sort** este un algoritm de sortare care funcționează similar cu modul în care aranjezi cărțile de joc în mână: iei fiecare carte și o inserezi în poziția corectă printre cărțile deja sortate.

### Analogie din Viața Reală

Imaginează-ți că ai **cărți de joc în mână**:
- Ai deja câteva cărți sortate în mână
- Iei o carte nouă
- O muți până găsești locul corect printre cărțile sortate
- Repetă pentru fiecare carte rămasă

### Algoritm

```java
public static void insertion_sort(int[] arr, int n) {
    for (int i = 1; i < n; i++) {
        int cheie = arr[i];  // Elementul de inserat
        int j = i - 1;
        
        // Mută elementele mai mari decât cheia cu o poziție la dreapta
        while (j >= 0 && arr[j] > cheie) {
            arr[j + 1] = arr[j];
            j--;
        }
        
        // Inserează cheia în poziția corectă
        arr[j + 1] = cheie;
    }
}
```

### Cum Funcționează

1. **Parte sortată**: Primele i elemente sunt deja sortate
2. **Element curent**: Ia următorul element (arr[i])
3. **Inserare**: Găsește poziția corectă în partea sortată
4. **Mutare**: Mută elementele mai mari pentru a face loc
5. **Repetă**: Continuă pentru următorul element

### Exemplu Pas cu Pas

```
Array inițial: [12, 11, 13, 5, 6]

Iterația 1: i=1, cheie=11
[11, 12, 13, 5, 6]  // 11 inserat înaintea lui 12

Iterația 2: i=2, cheie=13
[11, 12, 13, 5, 6]  // 13 deja la poziția corectă

Iterația 3: i=3, cheie=5
[5, 11, 12, 13, 6]  // 5 inserat la început

Iterația 4: i=4, cheie=6
[5, 6, 11, 12, 13]  // 6 inserat între 5 și 11
```

### Complexitate

- **Timp Best Case**: O(n) - array deja sortat
- **Timp Average Case**: O(n²)
- **Timp Worst Case**: O(n²) - array sortat invers
- **Spațiu**: O(1) - sortare în loc (in-place)

### Când este Eficient?

Insertion Sort este excelent pentru:
- ✅ Array-uri mici (sub 50 elemente)
- ✅ Array-uri aproape sortate
- ✅ Date care vin în flux (online sorting)
- ✅ Când vrei un algoritm stabil și simplu

### Exemple din Viața Reală

1. **Sortare cărți**: Așezi cărțile în mână una câte una
2. **Organizare dosare**: Inserezi fiecare dosar nou în locul corect
3. **Sortare note**: Adaugi o notă nouă în lista sortată
4. **Aranjare rafturi**: Pui un produs nou în poziția corectă pe raft

### Avantaje

- ✅ Simplu de implementat
- ✅ Eficient pentru array-uri mici
- ✅ Adaptiv (foarte rapid pentru date aproape sortate)
- ✅ Stabil (păstrează ordinea elementelor egale)
- ✅ Sortare în loc (nu necesită memorie suplimentară)
- ✅ Online (poate sorta date care vin în flux)

### Dezavantaje

- ❌ O(n²) pentru array-uri mari nesortate
- ❌ Ineficient comparativ cu algoritmi mai avansați
- ❌ Face multe mutări pentru elemente mici la sfârșit

### Comparație cu Alți Algoritmi

| Algoritm | Best Case | Average | Worst Case | Stabil |
|---------|-----------|---------|------------|--------|
| Insertion Sort | O(n) | O(n²) | O(n²) | ✅ |
| Bubble Sort | O(n) | O(n²) | O(n²) | ✅ |
| Selection Sort | O(n²) | O(n²) | O(n²) | ❌ |

## 🎯 Concepte Cheie

1. **Inserare**: Plasează fiecare element în poziția corectă
2. **Parte sortată**: Menține o parte sortată care crește
3. **Mutare**: Mută elementele mai mari pentru a face loc
4. **Adaptiv**: Performanță excelentă pentru date aproape sortate

## 📝 Exemple Practice

```java
// Insertion Sort descrescător
public static void insertion_sort_desc(int[] arr, int n) {
    for (int i = 1; i < n; i++) {
        int cheie = arr[i];
        int j = i - 1;
        while (j >= 0 && arr[j] < cheie) {  // Schimbă semnul
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = cheie;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Selection Sort (Day 05)
- Concepte următoare: Merge Sort (Day 07)

## 💻 Probleme LeetCode

- [Sort an Array](https://leetcode.com/problems/sort-an-array/)
- [Insert into a Sorted Circular Linked List](https://leetcode.com/problems/insert-into-a-sorted-circular-linked-list/)
