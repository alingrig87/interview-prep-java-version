# Day 149 - Recursion: Backtracking Intro

## 📚 Teorie

### Introducere Backtracking

**Backtracking** este o tehnică de explorare care încearcă toate posibilitățile și revine (backtrack) când o soluție nu funcționează.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi un labirint**:
- Mergi într-o direcție
- Dacă ajungi la fundătura, revii înapoi
- Încearcă altă direcție
- Rezultatul: găsirea căii corecte

### Cum Funcționează

1. **Choose**: Alege o opțiune
2. **Explore**: Explorează recursiv
3. **Unchoose**: Revine (backtrack) dacă nu funcționează

### Exemplu: Permutări

```java
public static void permutari_helper(int* array, int n, int* current, int index, int* used) {
    if (index == n) {  // Base case
        // Afișează permutarea
        for (int i = 0; i < n; i++) {
            System.out.println("%d " + current[i]);
        }
        System.out.println("\n");
        return;
    }
    
    for (int i = 0; i < n; i++) {
        if (!used[i]) {  // Choose
            used[i] = 1;
            current[index] = array[i];
            
            permutari_helper(array, n, current, index + 1, used);  // Explore
            
            used[i] = 0;  // Unchoose (backtrack)
        }
    }
}

public static void permutari(int* array, int n) {
    int* current = (int*)new Node());
    int* used = (int*)calloc(n, sizeof(int));
    
    permutari_helper(array, n, current, 0, used);
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

### Exemplu: Subsets

```java
public static void subsets_helper(int* array, int n, int* current, int index, int current_size) {
    // Afișează subset-ul curent
    System.out.println("{ ");
    for (int i = 0; i < current_size; i++) {
        System.out.println("%d " + current[i]);
    }
    System.out.println("}\n");
    
    // Continuă cu restul elementelor
    for (int i = index; i < n; i++) {
        current[current_size] = array[i];  // Choose
        subsets_helper(array, n, current, i + 1, current_size + 1);  // Explore
        // Unchoose (nu e necesar pentru subsets)
    }
}

public static void subsets(int* array, int n) {
    int* current = (int*)new Node());
    subsets_helper(array, n, current, 0, 0);
    // Garbage collector eliberează automat;
}
```

### Complexitate

- **Permutări**: O(n!)
- **Subsets**: O(2^n)
- **Spațiu**: O(n) pentru call stack

### Exemple din Viața Reală

1. **Permutări**: Toate aranjamentele posibile
2. **Subsets**: Toate submulțimile
3. **N-Queens**: Problema reginelor
4. **Sudoku**: Rezolvarea Sudoku

## 🎯 Concepte Cheie

1. **Choose**: Alege o opțiune
2. **Explore**: Explorează recursiv
3. **Unchoose**: Revine (backtrack)
4. **O(n!) sau O(2^n)**: Poate fi costisitor

## 📝 Exemple Practice

```java
// Combinations
public static void combinations_helper(int* array, int n, int k, int* current,
                        int index, int current_size) {
    if (current_size == k) {  // Base case
        for (int i = 0; i < k; i++) {
            System.out.println("%d " + current[i]);
        }
        System.out.println("\n");
        return;
    }
    
    for (int i = index; i < n; i++) {
        current[current_size] = array[i];  // Choose
        combinations_helper(array, n, k, current, i + 1, current_size + 1);  // Explore
        // Unchoose (nu e necesar)
    }
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Divide and Conquer (Day 148)
- Concepte următoare: Recursion - Probleme Complexe (Day 150)

## 💻 Probleme LeetCode

- [Permutations](https://leetcode.com/problems/permutations/)
- [Subsets](https://leetcode.com/problems/subsets/)
