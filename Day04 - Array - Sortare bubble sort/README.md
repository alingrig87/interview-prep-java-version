# Day 04 - Arrays: Sortare Bubble Sort

## 📚 Teorie

### Ce este Bubble Sort?

**Bubble Sort** este un algoritm simplu de sortare care funcționează prin compararea repetată a elementelor adiacente și schimbarea lor dacă sunt în ordine greșită. Algoritmul "plutește" elementele mai mari către sfârșitul array-ului, ca bule de aer în apă.

### Analogie din Viața Reală

Imaginează-ți că ai o **coadă de oameni** pe înălțime:
- Compară două persoane alăturate
- Dacă cea din stânga este mai înaltă, le schimbă locul
- Repetă procesul de la început până când nimeni nu mai trebuie schimbat
- Rezultatul: cei mai înalți ajung la sfârșit, cei mai scunzi la început

### Algoritm

```java
public static void bubble_sort(int[] arr, int n) {
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                // Schimbă elementele
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}
```

### Cum Funcționează

1. **Prima iterație**: Cel mai mare element "plutește" la sfârșit
2. **A doua iterație**: Al doilea cel mai mare element ajunge la penultima poziție
3. **Continuă**: Până când toate elementele sunt sortate

### Exemplu Pas cu Pas

```
Array inițial: [64, 34, 25, 12, 22]

Iterația 1:
[34, 64, 25, 12, 22]  // 64 > 34, schimbă
[34, 25, 64, 12, 22]  // 64 > 25, schimbă
[34, 25, 12, 64, 22]  // 64 > 12, schimbă
[34, 25, 12, 22, 64]  // 64 > 22, schimbă → 64 la sfârșit

Iterația 2:
[25, 34, 12, 22, 64]  // 34 > 25, schimbă
[25, 12, 34, 22, 64]  // 34 > 12, schimbă
[25, 12, 22, 34, 64]  // 34 > 22, schimbă → 34 la poziția corectă

...continuă până la sortare completă
```

### Complexitate

- **Timp Best Case**: O(n) - dacă array-ul este deja sortat (cu optimizare)
- **Timp Average Case**: O(n²)
- **Timp Worst Case**: O(n²) - array sortat invers
- **Spațiu**: O(1) - sortare în loc (in-place)

### Optimizare

```java
public static void bubble_sort_optimizat(int[] arr, int n) {
    for (int i = 0; i < n - 1; i++) {
        int schimbat = 0;  // Flag pentru optimizare
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                schimbat = 1;
            }
        }
        // Dacă nu s-a făcut nicio schimbare, array-ul este sortat
        if (!schimbat) break;
    }
}
```

### Exemple din Viața Reală

1. **Sortare cărți de joc**: Așezi cărțile comparând perechi adiacente
2. **Organizare rafturi**: Mută produsele mai scumpe la sfârșit
3. **Sortare note**: Aranjează elevii după note, comparând doi câte doi
4. **Organizare dosare**: Așezi dosarele alfabetic, comparând perechi

### Avantaje

- ✅ Simplu de înțeles și implementat
- ✅ Nu necesită memorie suplimentară
- ✅ Stabil (nu schimbă ordinea elementelor egale)
- ✅ Funcționează bine pentru array-uri mici

### Dezavantaje

- ❌ Foarte lent pentru array-uri mari (O(n²))
- ❌ Ineficient comparativ cu alți algoritmi
- ❌ Face multe comparații inutile

## 🎯 Concepte Cheie

1. **Comparare adiacente**: Compară elemente unul lângă altul
2. **Schimbare**: Inversează elementele dacă sunt în ordine greșită
3. **Bule**: Elementele mari "plutesc" către sfârșit
4. **Optimizare**: Oprește-te dacă nu mai sunt schimbări

## 📝 Exemple Practice

```java
// Sortare descrescătoare
public static void bubble_sort_desc(int[] arr, int n) {
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (arr[j] < arr[j + 1]) {  // Schimbă semnul
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Inserare și Ștergere (Day 03)
- Concepte următoare: Selection Sort (Day 05)

## 💻 Probleme LeetCode

- [Sort an Array](https://leetcode.com/problems/sort-an-array/)
- [Kth Largest Element](https://leetcode.com/problems/kth-largest-element-in-an-array/)
