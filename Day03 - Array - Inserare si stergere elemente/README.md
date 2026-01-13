# Day 03 - Arrays: Inserare și Ștergere Elemente

## 📚 Teorie

### Inserare în Array

**Inserarea** unui element în array înseamnă adăugarea unui element nou la o poziție specificată, mutând elementele existente pentru a face loc.

### Analogie din Viața Reală

Imaginează-ți că ai o **coadă la magazin**:
- **Inserare**: Un nou client se bagă în față - toți ceilalți trebuie să facă un pas înapoi
- **Ștergere**: Un client părăsește coada - toți cei din spate fac un pas înainte

### Inserare la Poziție Specificată

```java
public static void insereaza(int[] arr, int *n, int pozitie, int valoare) {
    // Mută toate elementele de la pozitie la sfârșit cu o poziție la dreapta
    for (int i = *n; i > pozitie; i--) {
        arr[i] = arr[i - 1];
    }
    arr[pozitie] = valoare;
    (*n)++;  // Crește dimensiunea
}
```

### Ștergere din Array

**Ștergerea** unui element înseamnă eliminarea lui și mutarea tuturor elementelor de după el cu o poziție la stânga.

### Ștergere la Poziție Specificată

```java
public static void sterge(int[] arr, int *n, int pozitie) {
    // Mută toate elementele de la pozitie+1 la sfârșit cu o poziție la stânga
    for (int i = pozitie; i < *n - 1; i++) {
        arr[i] = arr[i + 1];
    }
    (*n)--;  // Scade dimensiunea
}
```

### Complexitate

- **Inserare**: O(n) - trebuie să muți toate elementele de după poziție
- **Ștergere**: O(n) - trebuie să muți toate elementele de după poziție

### Exemple din Viața Reală

1. **Inserare**:
   - Adăugare persoană în mijlocul unei cozi
   - Inserare pagină nouă într-un caiet
   - Adăugare melodie în mijlocul unei playlist-uri

2. **Ștergere**:
   - Eliminare persoană dintr-o coadă
   - Ștergere pagină dintr-un caiet
   - Eliminare melodie dintr-o playlist

### Cazuri Speciale

```java
// Inserare la început (poziția 0)
insereaza(arr, &n, 0, valoare);

// Inserare la sfârșit (poziția n)
insereaza(arr, &n, n, valoare);

// Ștergere de la început
sterge(arr, &n, 0);

// Ștergere de la sfârșit
sterge(arr, &n, n - 1);
```

### Verificări Importante

```java
// Verifică dacă poziția este validă înainte de inserare
if (pozitie < 0 || pozitie > *n) {
    System.out.println("Poziție invalidă!\n");
    return;
}

// Verifică dacă array-ul nu este plin
if (*n >= CAPACITATE_MAXIMA) {
    System.out.println("Array plin!\n");
    return;
}
```

## 🎯 Concepte Cheie

1. **Inserare**: Adăugare element cu mutare a elementelor existente
2. **Ștergere**: Eliminare element cu mutare a elementelor rămase
3. **Complexitate O(n)**: Ambele operații necesită mutarea elementelor
4. **Dimensiune dinamică**: Folosește pointer pentru a actualiza dimensiunea

## 📝 Exemple Practice

```java
// Inserare element la început
public static void insereaza_la_inceput(int[] arr, int *n, int valoare) {
    for (int i = *n; i > 0; i--) {
        arr[i] = arr[i - 1];
    }
    arr[0] = valoare;
    (*n)++;
}

// Ștergere toate aparițiile unei valori
public static void sterge_toate(int[] arr, int *n, int valoare) {
    int i = 0;
    while (i < *n) {
        if (arr[i] == valoare) {
            sterge(arr, n, i);
        } else {
            i++;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Parcurgere și Căutare (Day 02)
- Concepte următoare: Sortare Bubble Sort (Day 04)

## 💻 Probleme LeetCode

- [Remove Element](https://leetcode.com/problems/remove-element/)
- [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/)
