# Day 146 - Recursion: Arrays Suma Căutare

## 📚 Teorie

### Recursiune pe Arrays

Folosește recursiune pentru operații pe arrays: sumă, căutare, etc.

### Analogie din Viața Reală

Imaginează-ți că **calculezi suma unei liste**:
- Adaugi primul element
- Continui cu restul listei
- Rezultatul: sumă completă recursiv

### 1. Sumă Array

```java
public static int suma_array_recursiv(int* array, int n) {
    if (n == 0) {  // Base case
        return 0;
    }
    
    return array[n - 1] + suma_array_recursiv(array, n - 1);  // Recursive case
}
```

### 2. Căutare Liniară Recursivă

```java
public static int cautare_linara_recursiv(int* array, int n, int target, int index) {
    if (index >= n) {  // Base case
        return -1;  // Nu s-a găsit
    }
    
    if (array[index] == target) {  // Base case
        return index;  // Găsit
    }
    
    return cautare_linara_recursiv(array, n, target, index + 1);  // Recursive case
}

public static int cautare_linara(int* array, int n, int target) {
    return cautare_linara_recursiv(array, n, target, 0);
}
```

### 3. Maximum în Array

```java
public static int maximum_array_recursiv(int* array, int n) {
    if (n == 1) {  // Base case
        return array[0];
    }
    
    int max_rest = maximum_array_recursiv(array, n - 1);  // Recursive case
    return (array[n - 1] > max_rest) ? array[n - 1] : max_rest;
}
```

### 4. Minimum în Array

```java
public static int minimum_array_recursiv(int* array, int n) {
    if (n == 1) {  // Base case
        return array[0];
    }
    
    int min_rest = minimum_array_recursiv(array, n - 1);  // Recursive case
    return (array[n - 1] < min_rest) ? array[n - 1] : min_rest;
}
```

### 5. Verifică Dacă Array Este Sortat

```java
public static int este_sortat_recursiv(int* array, int n) {
    if (n <= 1) {  // Base case
        return 1;  // Array gol sau cu un element este sortat
    }
    
    if (array[n - 2] > array[n - 1]) {  // Base case
        return 0;  // Nu este sortat
    }
    
    return este_sortat_recursiv(array, n - 1);  // Recursive case
}
```

### 6. Reverse Array

```java
public static void reverse_array_recursiv(int* array, int left, int right) {
    if (left >= right) {  // Base case
        return;
    }
    
    // Schimbă elementele
    int temp = array[left];
    array[left] = array[right];
    array[right] = temp;
    
    reverse_array_recursiv(array, left + 1, right - 1);  // Recursive case
}

public static void reverse_array(int* array, int n) {
    reverse_array_recursiv(array, 0, n - 1);
}
```

### Complexitate

- **Sumă**: O(n)
- **Căutare**: O(n)
- **Maximum/Minimum**: O(n)
- **Verificare sortat**: O(n)
- **Reverse**: O(n)

### Exemple din Viața Reală

1. **Sumă**: Calculează suma elementelor
2. **Căutare**: Găsește elemente
3. **Maximum/Minimum**: Găsește extreme
4. **Reverse**: Inversează array-ul

## 🎯 Concepte Cheie

1. **Base case**: Array gol sau un element
2. **Recursive case**: Procesează restul
3. **O(n)**: Eficient
4. **Divide and conquer**: Natural pentru arrays

## 📝 Exemple Practice

```java
// Numără aparițiile unui element
public static int numara_aparitii_recursiv(int* array, int n, int target) {
    if (n == 0) {  // Base case
        return 0;
    }
    
    int count = (array[n - 1] == target) ? 1 : 0;
    return count + numara_aparitii_recursiv(array, n - 1, target);  // Recursive case
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Probleme Simple (Day 145)
- Concepte următoare: Recursion - Strings Palindrom Reverse (Day 147)

## 💻 Probleme LeetCode

- [Array Recursion Problems](https://leetcode.com/tag/recursion/)
