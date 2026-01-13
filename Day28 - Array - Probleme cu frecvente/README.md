# Day 28 - Arrays: Probleme cu Frecvențe

## 📚 Teorie

### Probleme cu Frecvențe

Multe probleme necesită numărarea frecvențelor elementelor dintr-un array. Hash maps sunt perfecte pentru acest tip de probleme.

### Analogie din Viața Reală

Imaginează-ți că ești un **statistician** care analizează date:
- Numări de câte ori apare fiecare valoare
- Găsești cele mai frecvente elemente
- Identifici pattern-uri în date
- Rezultatul: înțelegere profundă a distribuției datelor

### Hash Map pentru Frecvențe

```java
private static final int MAX_SIZE = 1000;

public static void calculeaza_frecvente(int[] arr, int n, int[] frecventa) {
    // Inițializează frecvențele
    for (int i = 0; i < MAX_SIZE; i++) {
        frecventa[i] = 0;
    }
    
    // Calculează frecvențele
    for (int i = 0; i < n; i++) {
        frecventa[arr[i]]++;
    }
}
```

### 1. Top K Frequent Elements

Găsește cele k elemente cele mai frecvente.

```java
typedef struct {
    int valoare;
    int frecventa;
} Element;

public static int compare_frecventa(const void* a, const void* b) {
    Element* elem_a = (Element*)a;
    Element* elem_b = (Element*)b;
    return elem_b.frecventa - elem_a.frecventa;
}

public static void top_k_frecvente(int[] arr, int n, int k, int[] rezultat) {
    int frecventa[MAX_SIZE] = {0};
    
    // Calculează frecvențele
    for (int i = 0; i < n; i++) {
        frecventa[arr[i]]++;
    }
    
    // Creează array de elemente
    Element elemente[MAX_SIZE];
    int count = 0;
    
    for (int i = 0; i < MAX_SIZE; i++) {
        if (frecventa[i] > 0) {
            elemente[count].valoare = i;
            elemente[count].frecventa = frecventa[i];
            count++;
        }
    }
    
    // Sortează după frecvență
    qsort(elemente, count, sizeof(Element), compare_frecventa);
    
    // Extrage top k
    for (int i = 0; i < k && i < count; i++) {
        rezultat[i] = elemente[i].valoare;
    }
}
```

### 2. Find All Numbers Disappeared

Găsește toate numerele care lipsesc dintr-un array cu numere de la 1 la n.

```java
public static void numere_lipsa(int[] arr, int n, int[] rezultat, int* count) {
    *count = 0;
    
    // Marchează numerele prezente folosind array-ul ca hash map
    for (int i = 0; i < n; i++) {
        int index = abs(arr[i]) - 1;
        if (arr[index] > 0) {
            arr[index] = -arr[index];
        }
    }
    
    // Găsește numerele lipsă
    for (int i = 0; i < n; i++) {
        if (arr[i] > 0) {
            rezultat[(*count)++] = i + 1;
        }
    }
    
    // Restaurează array-ul
    for (int i = 0; i < n; i++) {
        arr[i] = abs(arr[i]);
    }
}
```

### 3. Find Duplicates

Găsește toate duplicatele într-un array.

```java
public static void gaseste_duplicate(int[] arr, int n, int[] rezultat, int* count) {
    *count = 0;
    int frecventa[MAX_SIZE] = {0};
    
    // Calculează frecvențele
    for (int i = 0; i < n; i++) {
        frecventa[arr[i]]++;
    }
    
    // Găsește duplicatele
    for (int i = 0; i < MAX_SIZE; i++) {
        if (frecventa[i] > 1) {
            rezultat[(*count)++] = i;
        }
    }
}
```

### 4. Group Anagrams

Grupează cuvintele care sunt anagrame.

```java
#include <string.h>

public static int este_anagrama(char* s1, char* s2) {
    int[] frecventa = {0};
    
    int len1 = strlen(s1);
    int len2 = strlen(s2);
    
    if (len1 != len2) return 0;
    
    for (int i = 0; i < len1; i++) {
        frecventa[s1[i] - 'a']++;
        frecventa[s2[i] - 'a']--;
    }
    
    for (int i = 0; i < 26; i++) {
        if (frecventa[i] != 0) return 0;
    }
    
    return 1;
}

public static void grupeaza_anagrame(char* words[], int n, int[] grupe[100], int[] dimensiuni) {
    int grupa_curenta = 0;
    int[] folosit = {0};
    
    for (int i = 0; i < n; i++) {
        if (folosit[i]) continue;
        
        dimensiuni[grupa_curenta] = 0;
        grupe[grupa_curenta][dimensiuni[grupa_curenta]++] = i;
        folosit[i] = 1;
        
        for (int j = i + 1; j < n; j++) {
            if (!folosit[j] && este_anagrama(words[i], words[j])) {
                grupe[grupa_curenta][dimensiuni[grupa_curenta]++] = j;
                folosit[j] = 1;
            }
        }
        
        grupa_curenta++;
    }
}
```

### Exemple din Viața Reală

1. **Top K frecvente**: Cele mai populare produse, cele mai vizitate pagini
2. **Numere lipsă**: Verifică secvențe incomplete, detectează erori
3. **Duplicate**: Găsește intrări duplicate în baze de date
4. **Anagrame**: Grupează cuvinte similare, detectează pattern-uri

### Optimizări

#### Folosind Array ca Hash Map

```java
// Când numerele sunt în intervalul [1, n]
public static void frecvente_optimizat(int[] arr, int n) {
    // Folosește array-ul ca hash map
    for (int i = 0; i < n; i++) {
        int index = (arr[i] - 1) % n;
        arr[index] += n;  // Adaugă n pentru a marca
    }
    
    // Frecvența = arr[i] / n
    for (int i = 0; i < n; i++) {
        int frecventa = arr[i] / n;
        System.out.println("Element %d apare %d ori\n" + i + 1, frecventa);
    }
}
```

## 🎯 Concepte Cheie

1. **Hash map**: Perfect pentru tracking frecvențe
2. **Array ca hash**: Când numerele sunt în interval cunoscut
3. **Sortare**: Pentru top K elemente
4. **Marking**: Folosește semne negative pentru marking

## 📝 Exemple Practice

```java
// Găsește elementul cu frecvența maximă
public static int element_frecventa_maxima(int[] arr, int n) {
    int frecventa[MAX_SIZE] = {0};
    int max_frecventa = 0;
    int element_max = arr[0];
    
    for (int i = 0; i < n; i++) {
        frecventa[arr[i]]++;
        if (frecventa[arr[i]] > max_frecventa) {
            max_frecventa = frecventa[arr[i]];
            element_max = arr[i];
        }
    }
    
    return element_max;
}
```

## 🔗 Legături

- Concepte anterioare: Array - Găsire Element Majoritar (Day 27)
- Concepte următoare: Array - Probleme cu Indici (Day 29)

## 💻 Probleme LeetCode

- [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/)
- [Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)
- [Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/)
