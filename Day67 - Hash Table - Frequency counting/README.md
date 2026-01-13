# Day 67 - Hash Table: Frequency Counting

## 📚 Teorie

### Numărarea Frecvențelor

Folosește hash table pentru a număra de câte ori apare fiecare element.

### Analogie din Viața Reală

Imaginează-ți că **numări voturile într-o alegere**:
- Fiecare candidat primește voturi
- Ții evidența câte voturi are fiecare candidat
- La sfârșit, vezi care candidat are cele mai multe voturi
- Rezultatul: statistici clare despre distribuție

### Numărare Frecvențe Simple

```java
public static void numara_frecvente(int[] arr, int n, int[] frecventa) {
    // Presupunem că valorile sunt în intervalul [0, MAX]
    for (int i = 0; i < n; i++) {
        frecventa[arr[i]]++;
    }
}
```

### Numărare Frecvențe cu Hash Map

```java
public static void numara_frecvente_hash(int[] arr, int n) {
    int[] hash_map = {0};  // Ajustează pentru range
    
    for (int i = 0; i < n; i++) {
        hash_map[arr[i]]++;
    }
    
    // Afișează frecvențele
    for (int i = 0; i < 10000; i++) {
        if (hash_map[i] > 0) {
            System.out.println("Element %d apare %d ori\n" + i, hash_map[i]);
        }
    }
}
```

### Găsire Element cu Frecvență Maximă

```java
public static int element_frecventa_maxima(int[] arr, int n) {
    int[] hash_map = {0};
    int max_frecventa = 0;
    int element_max = arr[0];
    
    for (int i = 0; i < n; i++) {
        hash_map[arr[i]]++;
        
        if (hash_map[arr[i]] > max_frecventa) {
            max_frecventa = hash_map[arr[i]];
            element_max = arr[i];
        }
    }
    
    return element_max;
}
```

### Găsire Elemente cu Frecvență >= K

```java
public static void elemente_frecventa_k(int[] arr, int n, int k, int[] rezultat, int* count) {
    int[] hash_map = {0};
    *count = 0;
    
    // Numără frecvențele
    for (int i = 0; i < n; i++) {
        hash_map[arr[i]]++;
    }
    
    // Găsește elementele cu frecvență >= k
    for (int i = 0; i < 10000; i++) {
        if (hash_map[i] >= k) {
            rezultat[(*count)++] = i;
        }
    }
}
```

### Găsire Elemente Unice

```java
public static void elemente_unice(int[] arr, int n, int[] rezultat, int* count) {
    int[] hash_map = {0};
    *count = 0;
    
    // Numără frecvențele
    for (int i = 0; i < n; i++) {
        hash_map[arr[i]]++;
    }
    
    // Găsește elementele unice (frecvență = 1)
    for (int i = 0; i < 10000; i++) {
        if (hash_map[i] == 1) {
            rezultat[(*count)++] = i;
        }
    }
}
```

### Găsire Duplicate

```java
public static void gaseste_duplicate(int[] arr, int n, int[] rezultat, int* count) {
    int[] hash_map = {0};
    int[] seen = {0};
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        hash_map[arr[i]]++;
        
        // Adaugă la rezultat doar prima dată când apare duplicatul
        if (hash_map[arr[i]] > 1 && !seen[arr[i]]) {
            rezultat[(*count)++] = arr[i];
            seen[arr[i]] = 1;
        }
    }
}
```

### Complexitate

- **Numărare**: O(n) timp, O(k) spațiu - unde k este numărul de valori distincte
- **Căutare**: O(k) timp pentru a găsi elementele

### Exemple din Viața Reală

1. **Numărare voturi**: Numără voturile pentru fiecare candidat
2. **Analiză text**: Numără aparițiile cuvintelor
3. **Analiză trafic**: Numără accesările pe pagină
4. **Detectare duplicate**: Găsește elemente duplicate

### Aplicații

#### Word Frequency Counter

```java
public static void numara_cuvinte(char* text) {
    // Tokenizează textul
    // Numără frecvența fiecărui cuvânt
    // Folosește hash map pentru cuvinte
}
```

#### Character Frequency

```java
public static void numara_caractere(char* s) {
    int[] frecventa = {0};  // ASCII
    
    for (int i = 0; s[i] != '\0'; i++) {
        frecventa[(int)s[i]]++;
    }
    
    // Afișează frecvențele
    for (int i = 0; i < 256; i++) {
        if (frecventa[i] > 0) {
            printf("'%c' apare %d ori\n", (char)i, frecventa[i]);
        }
    }
}
```

## 🎯 Concepte Cheie

1. **Hash map pentru counting**: Perfect pentru numărare
2. **O(n) timp**: O singură parcurgere
3. **O(k) spațiu**: Unde k este numărul de valori distincte
4. **Eficient**: Mult mai rapid decât sortare + numărare

## 📝 Exemple Practice

```java
// Verifică dacă toate elementele au aceeași frecvență
public static int toate_aceeasi_frecventa(int[] arr, int n) {
    int[] hash_map = {0};
    int frecventa_comuna = -1;
    
    // Numără frecvențele
    for (int i = 0; i < n; i++) {
        hash_map[arr[i]]++;
    }
    
    // Verifică dacă toate frecvențele sunt egale
    for (int i = 0; i < 10000; i++) {
        if (hash_map[i] > 0) {
            if (frecventa_comuna == -1) {
                frecventa_comuna = hash_map[i];
            } else if (hash_map[i] != frecventa_comuna) {
                return 0;  // Frecvențe diferite
            }
        }
    }
    
    return 1;  // Toate au aceeași frecvență
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Two Sum (Day 66)
- Concepte următoare: Hash Table - Grouping Problems (Day 68)

## 💻 Probleme LeetCode

- [Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/)
- [Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)
- [First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/)
