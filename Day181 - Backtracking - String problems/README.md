# Day 181 - Backtracking: String Problems

## 📚 Teorie

### Probleme cu Strings folosind Backtracking

Rezolvă probleme cu strings folosind backtracking.

### Analogie din Viața Reală

Imaginează-ți că **generezi string-uri**:
- Ai constrângeri pe string-uri
- Vrei toate combinațiile valide
- Rezultatul: toate string-urile valide

### 1. Generate Parentheses

Generează toate combinațiile valide de paranteze.

```java
public static void generate_parentheses_helper(int n, int open, int close,
                                 char* current, int depth,
                                 char** result, int* result_count) {
    if (depth == 2 * n) {
        current[depth] = '\0';
        result[*result_count] = (char*)new Node() * sizeof(char));
        strcpy(result[*result_count], current);
        (*result_count)++;
        return;
    }
    
    if (open < n) {
        current[depth] = '(';  // Choose
        generate_parentheses_helper(n, open + 1, close, current, depth + 1,
                                   result, result_count);  // Explore
    }
    
    if (close < open) {
        current[depth] = ')';  // Choose
        generate_parentheses_helper(n, open, close + 1, current, depth + 1,
                                  result, result_count);  // Explore
    }
}

char** generate_parenthesis(int n, int* returnSize) {
    int total = 1;
    for (int i = 0; i < n; i++) {
        total = total * (2 * n - i) / (i + 1);
    }
    total /= (n + 1);  // Catalan number
    
    char** result = (char**)new Node());
    char* current = (char*)new Node() * sizeof(char));
    int result_count = 0;
    
    generate_parentheses_helper(n, 0, 0, current, 0, result, &result_count);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Letter Combinations of a Phone Number

Generează toate combinațiile de litere pentru un număr de telefon.

```java
public static void letter_combinations_helper(char* digits, int len, int index,
                               char* current, int depth,
                               char** result, int* result_count,
                               char** mapping) {
    if (depth == len) {
        current[depth] = '\0';
        result[*result_count] = (char*)new Node() * sizeof(char));
        strcpy(result[*result_count], current);
        (*result_count)++;
        return;
    }
    
    int digit = digits[index] - '0';
    char* letters = mapping[digit];
    int letters_len = strlen(letters);
    
    for (int i = 0; i < letters_len; i++) {
        current[depth] = letters[i];  // Choose
        
        letter_combinations_helper(digits, len, index + 1, current, depth + 1,
                                  result, result_count, mapping);  // Explore
    }
}

char** letter_combinations(char* digits, int* returnSize) {
    char* mapping[10] = {
        "", "", "abc", "def", "ghi", "jkl",
        "mno", "pqrs", "tuv", "wxyz"
    };
    
    int len = strlen(digits);
    if (len == 0) {
        *returnSize = 0;
        return null;
    }
    
    int total = 1;
    for (int i = 0; i < len; i++) {
        int digit = digits[i] - '0';
        total *= strlen(mapping[digit]);
    }
    
    char** result = (char**)new Node());
    char* current = (char*)new Node() * sizeof(char));
    int result_count = 0;
    
    letter_combinations_helper(digits, len, 0, current, 0,
                              result, &result_count, mapping);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### 3. Restore IP Addresses

Restaurează adrese IP valide dintr-un string.

```java
public static int is_valid_ip_segment(char* s, int start, int end) {
    if (start > end || end - start > 2) {
        return 0;
    }
    
    if (s[start] == '0' && start != end) {
        return 0;  // Nu poate începe cu 0 (decât dacă este "0")
    }
    
    int num = 0;
    for (int i = start; i <= end; i++) {
        num = num * 10 + (s[i] - '0');
    }
    
    return num >= 0 && num <= 255;
}

public static void restore_ip_helper(char* s, int len, int start, int segment,
                      char* current, int depth,
                      char** result, int* result_count) {
    if (segment == 4 && start == len) {
        current[depth - 1] = '\0';  // Elimină ultimul '.'
        result[*result_count] = (char*)new Node() * sizeof(char));
        strcpy(result[*result_count], current);
        (*result_count)++;
        return;
    }
    
    if (segment == 4 || start >= len) {
        return;
    }
    
    for (int i = start; i < len && i < start + 3; i++) {
        if (is_valid_ip_segment(s, start, i)) {
            int old_depth = depth;
            for (int j = start; j <= i; j++) {
                current[depth++] = s[j];
            }
            current[depth++] = '.';
            
            restore_ip_helper(s, len, i + 1, segment + 1,
                            current, depth, result, result_count);
            
            depth = old_depth;  // Backtrack
        }
    }
}

char** restore_ip_addresses(char* s, int* returnSize) {
    int len = strlen(s);
    if (len < 4 || len > 12) {
        *returnSize = 0;
        return null;
    }
    
    char** result = (char**)new Node());
    char* current = (char*)new Node() * sizeof(char));
    int result_count = 0;
    
    restore_ip_helper(s, len, 0, 0, current, 0, result, &result_count);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Generate Parentheses**: O(4^n / √n) - Catalan numbers
- **Letter Combinations**: O(4^n) worst case
- **Restore IP**: O(1) - maxim 27 combinații

### Exemple din Viața Reală

1. **Generate parentheses**: Generare expresii
2. **Letter combinations**: Combinări telefon
3. **Restore IP**: Validare adrese IP

## 🎯 Concepte Cheie

1. **Backtracking**: Choose-Explore-Unchoose
2. **String manipulation**: Manipulare string-uri
3. **Constraint checking**: Verifică constrângeri
4. **Complete**: Găsește toate soluțiile

## 📝 Exemple Practice

```java
// Word Pattern II
public static int word_pattern_match_helper(char* pattern, int pattern_index,
                             char* str, int str_index,
                             char** pattern_map, char** str_map) {
    if (pattern_index == strlen(pattern) && str_index == strlen(str)) {
        return 1;
    }
    
    if (pattern_index >= strlen(pattern) || str_index >= strlen(str)) {
        return 0;
    }
    
    char p = pattern[pattern_index];
    
    if (pattern_map[p - 'a'] != null) {
        char* mapped = pattern_map[p - 'a'];
        int len = strlen(mapped);
        
        if (strncmp(str + str_index, mapped, len) != 0) {
            return 0;
        }
        
        return word_pattern_match_helper(pattern, pattern_index + 1,
                                        str, str_index + len,
                                        pattern_map, str_map);
    }
    
    // Încearcă toate posibilitățile
    for (int i = str_index; i < strlen(str); i++) {
        int len = i - str_index + 1;
        char* substr = (char*)new Node() * sizeof(char));
        strncpy(substr, str + str_index, len);
        substr[len] = '\0';
        
        if (str_map[substr[0] - 'a'] != null && 
            strcmp(str_map[substr[0] - 'a'], &p) != 0) {
            // Garbage collector eliberează automat;
            continue;
        }
        
        pattern_map[p - 'a'] = substr;
        str_map[substr[0] - 'a'] = (char*)new Node());
        str_map[substr[0] - 'a'][0] = p;
        str_map[substr[0] - 'a'][1] = '\0';
        
        if (word_pattern_match_helper(pattern, pattern_index + 1,
                                     str, i + 1, pattern_map, str_map)) {
            return 1;
        }
        
        // Backtrack
        // Garbage collector eliberează automat;
        pattern_map[p - 'a'] = null;
        // Garbage collector eliberează automat;
        str_map[substr[0] - 'a'] = null;
        // Garbage collector eliberează automat;
    }
    
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - N-Queens (Day 180)
- Concepte următoare: Backtracking - Path Problems (Day 182)

## 💻 Probleme LeetCode

- [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/)
- [Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/)
