# Day 05 - Arrays: Sortare Selection Sort

## 📚 Teorie

### Ce este Selection Sort?

**Selection Sort** este un algoritm de sortare care funcționează prin găsirea repetată a elementului minim (sau maxim) din partea nesortată a array-ului și plasarea lui la începutul părții sortate.

### Analogie din Viața Reală

Imaginează-ți că ai o **colecție de monede** pe masă:
- Caută cea mai mică monedă din toate
- O pui la început
- Repetă procesul pentru monedele rămase
- Rezultatul: monedele sunt aranjate de la cea mai mică la cea mai mare

### Algoritm

```java
public static void selection_sort(int[] arr, int n) {
    for (int i = 0; i < n - 1; i++) {
        int min_index = i;  // Presupunem că primul element este minimul
        
        // Găsește elementul minim din partea nesortată
        for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[min_index]) {
                min_index = j;
            }
        }
        
        // Schimbă elementul minim cu primul element din partea nesortată
        if (min_index != i) {
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }
}
```

### Cum Funcționează

1. **Găsește minimul**: Caută cel mai mic element din array
2. **Plasează la început**: Schimbă-l cu primul element
3. **Repetă**: Continuă pentru restul array-ului
4. **Rezultat**: Array sortat

### Exemplu Pas cu Pas

```
Array inițial: [64, 25, 12, 22, 11]

Iterația 1: Găsește minimul (11) și schimbă cu primul (64)
[11, 25, 12, 22, 64]  // 11 la poziția corectă

Iterația 2: Găsește minimul din rest (12) și schimbă cu al doilea (25)
[11, 12, 25, 22, 64]  // 12 la poziția corectă

Iterația 3: Găsește minimul din rest (22) și schimbă cu al treilea (25)
[11, 12, 22, 25, 64]  // 22 la poziția corectă

Iterația 4: Ultimele două sunt deja în ordine
[11, 12, 22, 25, 64]  // Sortat!
```

### Complexitate

- **Timp Best Case**: O(n²) - tot trebuie să verifici toate elementele
- **Timp Average Case**: O(n²)
- **Timp Worst Case**: O(n²)
- **Spațiu**: O(1) - sortare în loc (in-place)

### Comparație cu Bubble Sort

| Caracteristică | Selection Sort | Bubble Sort |
|---------------|---------------|-------------|
| Comparații | O(n²) | O(n²) |
| Schimbări | O(n) - mai puține | O(n²) - mai multe |
| Performanță | Mai bun pentru array-uri mari | Mai bun pentru array-uri mici |

### Exemple din Viața Reală

1. **Sortare cărți**: Alege cea mai mică carte și o pui la început
2. **Organizare rafturi**: Alege produsul cel mai ieftin și îl pui primul
3. **Selectare studenți**: Alege studentul cu cea mai bună notă
4. **Aranjare dosare**: Alege dosarul cu cel mai mic număr și îl pui primul

### Avantaje

- ✅ Simplu de înțeles și implementat
- ✅ Face mai puține schimbări decât Bubble Sort
- ✅ Nu necesită memorie suplimentară
- ✅ Performanță predictibilă (întotdeauna O(n²))

### Dezavantaje

- ❌ Întotdeauna O(n²), chiar și pentru array-uri aproape sortate
- ❌ Nu este adaptiv (nu se adaptează la datele deja sortate)
- ❌ Ineficient pentru array-uri mari

## 🎯 Concepte Cheie

1. **Găsire minim**: Caută cel mai mic element din partea nesortată
2. **Schimbare**: Plasează minimul la începutul părții sortate
3. **Divizare**: Array-ul se împarte în parte sortată și nesortată
4. **Stabil/Instabil**: Depinde de implementare (de obicei instabil)

## 📝 Exemple Practice

```java
// Selection Sort descrescător (găsește maximul)
public static void selection_sort_desc(int[] arr, int n) {
    for (int i = 0; i < n - 1; i++) {
        int max_index = i;
        for (int j = i + 1; j < n; j++) {
            if (arr[j] > arr[max_index]) {
                max_index = j;
            }
        }
        if (max_index != i) {
            int temp = arr[i];
            arr[i] = arr[max_index];
            arr[max_index] = temp;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Bubble Sort (Day 04)
- Concepte următoare: Insertion Sort (Day 06)

## 💻 Probleme LeetCode

- [Sort an Array](https://leetcode.com/problems/sort-an-array/)
- [Kth Largest Element](https://leetcode.com/problems/kth-largest-element-in-an-array/)
