import java.util.ArrayList;
import java.util.Arrays;

# Day 68 - Hash Table: Grouping Problems

## 📚 Teorie

### Probleme de Grupare

Folosește hash table pentru a grupa elemente după o anumită proprietate.

### Analogie din Viața Reală

Imaginează-ți că **organizezi o bibliotecă**:
- Grupezi cărțile după autor
- Fiecare autor are propriul raft
- Toate cărțile unui autor sunt împreună
- Rezultatul: organizare logică și eficientă

### Group Anagrams

Grupează cuvinte care sunt anagrame.

```java
#include <string.h>
#include <stdlib.h>

public static int compare_char(const void* a, const void* b) {
    return *(char*)a - *(char*)b;
}

char*** groupAnagrams(char** strs, int strsSize, int* returnSize, 
                      int** returnColumnSizes) {
    // Hash map: cheie_sortata -> lista de indici
    char** keys = (char**)new Node());
    int* groups[1000];
    int[] group_sizes;
    int num_groups = 0;
    
    for (int i = 0; i < strsSize; i++) {
        // Sortează caracterele cuvântului pentru a obține cheia
        int len = strlen(strs[i]);
        char* sorted = (char*)new Node() * sizeof(char));
        strcpy(sorted, strs[i]);
        qsort(sorted, len, sizeof(char), compare_char);
        
        // Caută grupul existent
        int found = 0;
        for (int j = 0; j < num_groups; j++) {
            if (strcmp(keys[j], sorted) == 0) {
                // Adaugă la grupul existent
                groups[j] = (int*)realloc(groups[j], (group_sizes[j] + 1) * sizeof(int));
                groups[j][group_sizes[j]++] = i;
                found = 1;
                break;
            }
        }
        
        if (!found) {
            // Creează grup nou
            keys[num_groups] = sorted;
            groups[num_groups] = (int*)new Node());
            groups[num_groups][0] = i;
            group_sizes[num_groups] = 1;
            num_groups++;
        } else {
            // Garbage collector eliberează automat;
        }
    }
    
    // Construiește rezultatul
    char*** rezultat = (char***)new Node());
    *returnColumnSizes = (int*)new Node());
    *returnSize = num_groups;
    
    for (int i = 0; i < num_groups; i++) {
        rezultat[i] = (char**)new Node());
        (*returnColumnSizes)[i] = group_sizes[i];
        
        for (int j = 0; j < group_sizes[i]; j++) {
            int index = groups[i][j];
            rezultat[i][j] = (char*)new Node() + 1) * sizeof(char));
            strcpy(rezultat[i][j], strs[index]);
        }
        
        // Garbage collector eliberează automat;
        // Garbage collector eliberează automat;
    }
    
    // Garbage collector eliberează automat;
    return rezultat;
}
```

### Group by Property

Grupează elemente după o proprietate comună.

```java
typedef struct {
    int id;
    char* category;
    int value;
} Item;

public static void grupeaza_dupa_categorie(Item items[], int n) {
    // Hash map: categorie -> lista de item-uri
    char* categorii[100];
    Item* grupe[100];
    int[] dimensiuni;
    int num_categorii = 0;
    
    for (int i = 0; i < n; i++) {
        // Caută categoria existentă
        int found = 0;
        for (int j = 0; j < num_categorii; j++) {
            if (strcmp(categorii[j], items[i].category) == 0) {
                // Adaugă la grupul existent
                grupe[j] = (Item*)realloc(grupe[j], (dimensiuni[j] + 1) * sizeof(Item));
                grupe[j][dimensiuni[j]++] = items[i];
                found = 1;
                break;
            }
        }
        
        if (!found) {
            // Creează grup nou
            categorii[num_categorii] = items[i].category;
            grupe[num_categorii] = (Item*)new Node());
            grupe[num_categorii][0] = items[i];
            dimensiuni[num_categorii] = 1;
            num_categorii++;
        }
    }
    
    // Afișează grupurile
    for (int i = 0; i < num_categorii; i++) {
        System.out.println("Categoria %s:\n" + categorii[i]);
        for (int j = 0; j < dimensiuni[i]; j++) {
            System.out.println("  Item %d: %d\n" + grupe[i][j].id, grupe[i][j].value);
        }
    }
}
```

### Group by Sum

Grupează elemente care au aceeași sumă.

```java
public static void grupeaza_dupa_suma(int[] arr[2], int n) {
    int[] hash_map = {0};  // sumă -> index grup
    int[] grupe[100];
    int[] dimensiuni;
    int num_grupe = 0;
    
    for (int i = 0; i < n; i++) {
        int suma = arr[i][0] + arr[i][1];
        
        if (hash_map[suma] == 0) {
            // Grup nou
            num_grupe++;
            hash_map[suma] = num_grupe;
            dimensiuni[num_grupe - 1] = 0;
        }
        
        int grup_index = hash_map[suma] - 1;
        grupe[grup_index][dimensiuni[grup_index]++] = i;
    }
    
    // Afișează grupurile
    for (int i = 0; i < num_grupe; i++) {
        System.out.println("Grup cu suma %d:\n" + /* calculează suma */);
        for (int j = 0; j < dimensiuni[i]; j++) {
            int index = grupe[i][j];
            System.out.println("  [%d, %d]\n" + arr[index][0], arr[index][1]);
        }
    }
}
```

### Complexitate

- **Group Anagrams**: O(n * k log k) timp - unde k este lungimea medie a cuvintelor
- **Group by Property**: O(n * m) timp - unde m este numărul de grupuri
- **Spațiu**: O(n) pentru stocarea grupurilor

### Exemple din Viața Reală

1. **Group anagrams**: Organizează cuvinte similare
2. **Group by category**: Organizează produse pe categorii
3. **Group by date**: Organizează evenimente pe date
4. **Group by property**: Organizează după orice proprietate comună

## 🎯 Concepte Cheie

1. **Hash map pentru grouping**: Cheia este proprietatea de grupare
2. **Valoarea este lista**: Lista de elemente din grup
3. **O(n) parcurgere**: O singură parcurgere pentru grupare
4. **Flexibil**: Poate grupa după orice proprietate

## 📝 Exemple Practice

```java
// Grupează numere după restul la împărțirea cu k
public static void grupeaza_dupa_rest(int[] arr, int n, int k) {
    int grupe[k][100];
    int dimensiuni[k] = {0};
    
    for (int i = 0; i < n; i++) {
        int rest = arr[i] % k;
        grupe[rest][dimensiuni[rest]++] = arr[i];
    }
    
    // Afișează grupurile
    for (int i = 0; i < k; i++) {
        System.out.println("Rest %d:\n" + i);
        for (int j = 0; j < dimensiuni[i]; j++) {
            System.out.println("  %d\n" + grupe[i][j]);
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Frequency Counting (Day 67)
- Concepte următoare: Hash Table - Subarray Sum (Day 69)

## 💻 Probleme LeetCode

- [Group Anagrams](https://leetcode.com/problems/group-anagrams/)
- [Group Shifted Strings](https://leetcode.com/problems/group-shifted-strings/)
- [Group the People](https://leetcode.com/problems/group-the-people-given-the-group-size-they-belong-to/)
