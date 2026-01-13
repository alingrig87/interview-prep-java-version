# Day 174 - Greedy: Greedy pe Strings

## 📚 Teorie

### Algoritmi Greedy pe Strings

Aplică algoritmi greedy pe strings pentru diverse probleme.

### Analogie din Viața Reală

Imaginează-ți că **optimizezi string-uri**:
- La fiecare pas, faci cea mai bună alegere
- Continuă până rezolvi problema
- Rezultatul: soluție optimă

### 1. Remove Duplicate Letters

Elimină litere duplicate păstrând ordinea lexicografică minimă.

```java
char* remove_duplicate_letters(char* s) {
    int[] count = {0};
    int[] used = {0};
    int len = strlen(s);
    
    // Numără aparițiile
    for (int i = 0; i < len; i++) {
        count[s[i] - 'a']++;
    }
    
    char* result = (char*)new Node() * sizeof(char));
    int result_index = 0;
    
    for (int i = 0; i < len; i++) {
        count[s[i] - 'a']--;
        
        if (used[s[i] - 'a']) {
            continue;
        }
        
        // Elimină caractere mai mari care apar mai târziu
        while (result_index > 0 && 
               result[result_index - 1] > s[i] &&
               count[result[result_index - 1] - 'a'] > 0) {
            used[result[result_index - 1] - 'a'] = 0;
            result_index--;
        }
        
        result[result_index++] = s[i];
        used[s[i] - 'a'] = 1;
    }
    
    result[result_index] = '\0';
    return result;
}
```

### 2. Reorganize String

Reorganizează string-ul astfel încât două caractere identice să nu fie adiacente.

```java
char* reorganize_string(char* s) {
    int len = strlen(s);
    int[] count = {0};
    
    // Numără aparițiile
    for (int i = 0; i < len; i++) {
        count[s[i] - 'a']++;
    }
    
    // Găsește caracterul cel mai frecvent
    int max_count = 0, max_char = 0;
    for (int i = 0; i < 26; i++) {
        if (count[i] > max_count) {
            max_count = count[i];
            max_char = i;
        }
    }
    
    // Verifică dacă este posibil
    if (max_count > (len + 1) / 2) {
        return "";
    }
    
    char* result = (char*)new Node() * sizeof(char));
    int index = 0;
    
    // Plasează cel mai frecvent caracter pe poziții pare
    while (count[max_char] > 0) {
        result[index] = 'a' + max_char;
        index += 2;
        count[max_char]--;
    }
    
    // Plasează restul
    for (int i = 0; i < 26; i++) {
        while (count[i] > 0) {
            if (index >= len) {
                index = 1;
            }
            result[index] = 'a' + i;
            index += 2;
            count[i]--;
        }
    }
    
    result[len] = '\0';
    return result;
}
```

### 3. Minimum Deletions to Make Character Frequencies Unique

Găsește numărul minim de ștergeri.

```java
public static int min_deletions(char* s) {
    int[] count = {0};
    int len = strlen(s);
    
    for (int i = 0; i < len; i++) {
        count[s[i] - 'a']++;
    }
    
    // Sortează frecvențele
    qsort(count, 26, sizeof(int), compare_int_desc);
    
    int deletions = 0;
    for (int i = 1; i < 26; i++) {
        if (count[i] > 0 && count[i] >= count[i - 1]) {
            int target = count[i - 1] - 1;
            if (target < 0) target = 0;
            deletions += count[i] - target;
            count[i] = target;
        }
    }
    
    return deletions;
}
```

### Complexitate

- **Remove Duplicate Letters**: O(n) timp, O(1) spațiu
- **Reorganize String**: O(n) timp, O(n) spațiu
- **Min Deletions**: O(26 log 26) = O(1) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Remove duplicates**: Curățare string-uri
2. **Reorganize**: Reorganizare optimă
3. **Min deletions**: Optimizare string-uri

## 🎯 Concepte Cheie

1. **Greedy choice**: Alege optimul local
2. **O(n)**: Eficient
3. **String manipulation**: Manipulare string-uri
4. **Optimal**: Funcționează pentru aceste probleme

## 📝 Exemple Practice

```java
// Minimum Add to Make Parentheses Valid
public static int min_add_to_make_valid(char* s) {
    int open = 0, close = 0;
    
    for (int i = 0; s[i] != '\0'; i++) {
        if (s[i] == '(') {
            open++;
        } else {
            if (open > 0) {
                open--;
            } else {
                close++;
            }
        }
    }
    
    return open + close;
}
```

## 🔗 Legături

- Concepte anterioare: Greedy - Greedy pe Arrays (Day 173)
- Concepte următoare: Greedy - Probleme Complexe (Day 175)

## 💻 Probleme LeetCode

- [Remove Duplicate Letters](https://leetcode.com/problems/remove-duplicate-letters/)
- [Reorganize String](https://leetcode.com/problems/reorganize-string/)
