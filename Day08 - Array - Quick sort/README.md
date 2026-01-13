# Day 08 - Arrays: Sortare Quick Sort

## 📚 Teorie

### Ce este Quick Sort?

**Quick Sort** este un algoritm de sortare foarte eficient care folosește tehnica **Divide and Conquer**. Algoritmul alege un element "pivot", împarte array-ul în două părți (elemente mai mici și mai mari decât pivot), apoi sortează recursiv fiecare parte.

### Analogie din Viața Reală

Imaginează-ți că organizezi **cărți pe un raft**:
- Alege o carte de referință (pivot) - de exemplu, o carte cu titlul care începe cu "M"
- Mută toate cărțile cu titluri înainte de "M" la stânga
- Mută toate cărțile cu titluri după "M" la dreapta
- Repetă procesul pentru fiecare parte
- Rezultatul: cărțile sunt sortate alfabetic

### Algoritm

```java
public static void quick_sort(int[] arr, int stanga, int dreapta) {
    if (stanga < dreapta) {
        // Partitionează array-ul și obține poziția pivotului
        int pivot_index = partition(arr, stanga, dreapta);
        
        // Sortează recursiv elementele înainte și după partitionare
        quick_sort(arr, stanga, pivot_index - 1);
        quick_sort(arr, pivot_index + 1, dreapta);
    }
}
```

### Funcția Partition

```java
public static int partition(int[] arr, int stanga, int dreapta) {
    int pivot = arr[dreapta];  // Alege ultimul element ca pivot
    int i = stanga - 1;  // Index al elementului mai mic
    
    for (int j = stanga; j < dreapta; j++) {
        // Dacă elementul curent este mai mic sau egal cu pivotul
        if (arr[j] <= pivot) {
            i++;
            // Schimbă arr[i] cu arr[j]
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    
    // Schimbă pivotul cu elementul de la i+1
    int temp = arr[i + 1];
    arr[i + 1] = arr[dreapta];
    arr[dreapta] = temp;
    
    return i + 1;
}
```

### Cum Funcționează

1. **Alege pivot**: Selectează un element ca pivot (de obicei ultimul)
2. **Partitionare**: Rearanjează array-ul astfel încât:
   - Elementele < pivot sunt la stânga
   - Pivotul este la poziția corectă
   - Elementele > pivot sunt la dreapta
3. **Recursivitate**: Sortează recursiv cele două părți

### Exemplu Pas cu Pas

```
Array inițial: [10, 80, 30, 90, 40, 50, 70]
Pivot: 70 (ultimul element)

Partitionare:
[10, 30, 40, 50, 70, 90, 80]
         ↑
      Pivot la poziția corectă

Sortează stânga: [10, 30, 40, 50]
Sortează dreapta: [90, 80]

Rezultat final: [10, 30, 40, 50, 70, 80, 90]
```

### Complexitate

- **Timp Best Case**: O(n log n) - pivotul împarte perfect array-ul
- **Timp Average Case**: O(n log n)
- **Timp Worst Case**: O(n²) - pivotul este întotdeauna cel mai mic/mare element
- **Spațiu**: O(log n) - memorie pentru stiva de recursivitate

### Alegerea Pivotului

```java
// Pivot aleator (reduce riscul de worst case)
public static int partition_random(int[] arr, int stanga, int dreapta) {
    // Alege un index aleator între stanga și dreapta
    int random = stanga + rand() % (dreapta - stanga + 1);
    
    // Schimbă elementul aleator cu ultimul
    int temp = arr[random];
    arr[random] = arr[dreapta];
    arr[dreapta] = temp;
    
    return partition(arr, stanga, dreapta);
}
```

### Exemple din Viața Reală

1. **Sortare studenți**: Alege un student de referință, grupează pe note mai mici/mari
2. **Organizare dosare**: Alege un dosar pivot, aranjează restul în jurul lui
3. **Sortare produse**: Alege un preț pivot, grupează produsele mai ieftine/scumpe
4. **Aranjare cărți**: Alege o carte pivot, aranjează restul alfabetic

### Avantaje

- ✅ Foarte rapid în practică (de obicei mai rapid decât Merge Sort)
- ✅ Sortare în loc (nu necesită memorie suplimentară mare)
- ✅ Cache-friendly (accesează elemente apropiate în memorie)
- ✅ Eficient pentru array-uri mari

### Dezavantaje

- ❌ Worst case O(n²) dacă pivotul este ales prost
- ❌ Nu este stabil (poate schimba ordinea elementelor egale)
- ❌ Performanța depinde de alegerea pivotului
- ❌ Recursivitatea poate cauza stack overflow pentru array-uri foarte mari

### Când să Folosești Quick Sort

✅ **Folosește când**:
- Vrei performanță bună în medie
- Memoria este limitată
- Nu ai nevoie de sortare stabilă
- Array-urile sunt mari

❌ **Evită când**:
- Ai nevoie de sortare stabilă
- Worst case O(n²) este inacceptabil
- Datele sunt deja sortate sau aproape sortate

## 🎯 Concepte Cheie

1. **Pivot**: Elementul de referință pentru partitionare
2. **Partitionare**: Împărțirea array-ului în două părți
3. **Divide and Conquer**: Sortează recursiv fiecare parte
4. **In-place**: Sortează în loc, fără memorie suplimentară mare

## 📝 Exemple Practice

```java
// Wrapper function
public static void quick_sort_wrapper(int[] arr, int n) {
    quick_sort(arr, 0, n - 1);
}

// Quick Sort cu pivot median (mai robust)
public static int median_of_three(int[] arr, int stanga, int dreapta) {
    int mijloc = stanga + (dreapta - stanga) / 2;
    
    if (arr[stanga] > arr[mijloc]) {
        // swap
    }
    if (arr[mijloc] > arr[dreapta]) {
        // swap
    }
    if (arr[stanga] > arr[mijloc]) {
        // swap
    }
    
    return mijloc;
}
```

## 🔗 Legături

- Concepte anterioare: Merge Sort (Day 07)
- Concepte următoare: Comparație Algoritmi Sortare (Day 09)

## 💻 Probleme LeetCode

- [Sort an Array](https://leetcode.com/problems/sort-an-array/)
- [Kth Largest Element](https://leetcode.com/problems/kth-largest-element-in-an-array/)
- [Wiggle Sort](https://leetcode.com/problems/wiggle-sort/)
