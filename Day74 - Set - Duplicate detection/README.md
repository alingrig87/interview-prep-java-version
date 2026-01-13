# Day 74 - Set: Duplicate Detection

## 📚 Teorie

### Detectare Duplicate cu Set

Folosește set pentru a detecta și elimina duplicatele eficient.

### Analogie din Viața Reală

Imaginează-ți că **curăți o listă de contacte**:
- Verifici fiecare nume
- Dacă l-ai văzut deja, îl elimini
- Păstrezi doar contactele unice
- Rezultatul: listă curățată fără duplicate

### Detectare Duplicate Simple

```java
public static int are_duplicate(int[] arr, int n) {
    HashSet* set = hash_set_create();
    
    for (int i = 0; i < n; i++) {
        if (hash_set_contains(set, arr[i])) {
            return 1;  // Are duplicate
        }
        hash_set_add(set, arr[i]);
    }
    
    return 0;  // Nu are duplicate
}
```

### Găsire Toate Duplicatele

```java
public static void gaseste_toate_duplicatele(int[] arr, int n, int[] rezultat, int* count) {
    HashSet* vazute = hash_set_create();
    HashSet* duplicate = hash_set_create();
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        if (hash_set_contains(vazute, arr[i])) {
            // Este duplicat
            if (!hash_set_contains(duplicate, arr[i])) {
                hash_set_add(duplicate, arr[i]);
                rezultat[(*count)++] = arr[i];
            }
        } else {
            hash_set_add(vazute, arr[i]);
        }
    }
}
```

### Eliminare Duplicate

```java
public static void elimina_duplicate(int[] arr, int n, int[] rezultat, int* count) {
    HashSet* set = hash_set_create();
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        if (!hash_set_contains(set, arr[i])) {
            hash_set_add(set, arr[i]);
            rezultat[(*count)++] = arr[i];
        }
    }
}
```

### Găsire Primul Duplicat

```java
public static int primul_duplicat(int[] arr, int n) {
    HashSet* set = hash_set_create();
    
    for (int i = 0; i < n; i++) {
        if (hash_set_contains(set, arr[i])) {
            return arr[i];  // Primul duplicat
        }
        hash_set_add(set, arr[i]);
    }
    
    return -1;  // Nu există duplicate
}
```

### Găsire Duplicate în Range

```java
public static void duplicate_in_range(int[] arr, int n, int stanga, int dreapta, 
                        int[] rezultat, int* count) {
    HashSet* set = hash_set_create();
    *count = 0;
    
    for (int i = stanga; i <= dreapta; i++) {
        if (hash_set_contains(set, arr[i])) {
            rezultat[(*count)++] = arr[i];
        } else {
            hash_set_add(set, arr[i]);
        }
    }
}
```

### Complexitate

- **Detectare**: O(n) timp, O(n) spațiu
- **Eliminare**: O(n) timp, O(n) spațiu
- **Găsire duplicate**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Curățare date**: Elimină duplicatele dintr-o bază de date
2. **Validare**: Verifică dacă există duplicate
3. **Analiză**: Găsește pattern-uri de duplicare
4. **Optimizare**: Elimină date redundante

### Aplicații

#### Validare Email-uri Unice

```java
public static int emailuri_unice(char* emails[], int n) {
    HashSet* set = hash_set_create();
    
    for (int i = 0; i < n; i++) {
        // Normalizează email (lowercase, elimina . și +)
        char* email_normalizat = normalizare_email(emails[i]);
        
        if (hash_set_contains_string(set, email_normalizat)) {
            return 0;  // Duplicat găsit
        }
        hash_set_add_string(set, email_normalizat);
    }
    
    return 1;  // Toate unice
}
```

#### Detectare Cicluri în Array

```java
public static int are_ciclu_duplicate(int[] arr, int n) {
    HashSet* set = hash_set_create();
    
    for (int i = 0; i < n; i++) {
        if (hash_set_contains(set, arr[i])) {
            return 1;  // Ciclu detectat
        }
        hash_set_add(set, arr[i]);
    }
    
    return 0;  // Nu are ciclu
}
```

## 🎯 Concepte Cheie

1. **Set pentru tracking**: Ține evidența elementelor văzute
2. **O(1) contains**: Verificare rapidă
3. **O(n) timp**: O singură parcurgere
4. **Eficient**: Mult mai rapid decât sortare

## 📝 Exemple Practice

```java
// Numără duplicatele
public static int numara_duplicate(int[] arr, int n) {
    HashSet* vazute = hash_set_create();
    HashSet* duplicate = hash_set_create();
    
    for (int i = 0; i < n; i++) {
        if (hash_set_contains(vazute, arr[i])) {
            hash_set_add(duplicate, arr[i]);
        } else {
            hash_set_add(vazute, arr[i]);
        }
    }
    
    return hash_set_size(duplicate);
}
```

## 🔗 Legături

- Concepte anterioare: Set - Operații Union Intersection (Day 73)
- Concepte următoare: Set - Probleme Practice (Day 75)

## 💻 Probleme LeetCode

- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)
- [Find All Duplicates in an Array](https://leetcode.com/problems/find-all-duplicates-in-an-array/)
- [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
