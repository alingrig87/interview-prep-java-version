# Day 184 - Backtracking: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Backtracking

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Expression Add Operators

Adaugă operatori (+, -, *) pentru a obține o valoare țintă.

```java
public static void add_operators_helper(char* num, int target, int index, long current_val,
                         long prev_val, char* expression, int expr_len,
                         char** result, int* result_count) {
    if (index == strlen(num)) {
        if (current_val == target) {
            expression[expr_len] = '\0';
            result[*result_count] = (char*)new Node() * sizeof(char));
            strcpy(result[*result_count], expression);
            (*result_count)++;
        }
        return;
    }
    
    long val = 0;
    for (int i = index; i < strlen(num); i++) {
        if (i > index && num[index] == '0') {
            break;  // Nu permite numere care încep cu 0
        }
        
        val = val * 10 + (num[i] - '0');
        
        if (index == 0) {
            // Primul număr
            int len = i - index + 1;
            strncpy(expression + expr_len, num + index, len);
            add_operators_helper(num, target, i + 1, val, val,
                                expression, expr_len + len,
                                result, result_count);
        } else {
            // Adaugă '+'
            expression[expr_len] = '+';
            strncpy(expression + expr_len + 1, num + index, i - index + 1);
            add_operators_helper(num, target, i + 1, current_val + val, val,
                                expression, expr_len + 1 + (i - index + 1),
                                result, result_count);
            
            // Adaugă '-'
            expression[expr_len] = '-';
            add_operators_helper(num, target, i + 1, current_val - val, -val,
                                expression, expr_len + 1 + (i - index + 1),
                                result, result_count);
            
            // Adaugă '*'
            expression[expr_len] = '*';
            long new_val = current_val - prev_val + prev_val * val;
            add_operators_helper(num, target, i + 1, new_val, prev_val * val,
                                expression, expr_len + 1 + (i - index + 1),
                                result, result_count);
        }
    }
}

char** add_operators(char* num, int target, int* returnSize) {
    char** result = (char**)new Node());
    char* expression = (char*)new Node()) * sizeof(char));
    int result_count = 0;
    
    add_operators_helper(num, target, 0, 0, 0,
                        expression, 0, result, &result_count);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Remove Invalid Parentheses

Elimină numărul minim de paranteze pentru a face expresia validă.

```java
public static void remove_invalid_parentheses_helper(char* s, int index, int left_remove,
                                      int right_remove, int left_count,
                                      int right_count, char* current, int depth,
                                      char** result, int* result_count) {
    if (index == strlen(s)) {
        if (left_remove == 0 && right_remove == 0) {
            current[depth] = '\0';
            result[*result_count] = (char*)new Node() * sizeof(char));
            strcpy(result[*result_count], current);
            (*result_count)++;
        }
        return;
    }
    
    char c = s[index];
    
    // Skip caracterul curent
    if ((c == '(' && left_remove > 0) || (c == ')' && right_remove > 0)) {
        remove_invalid_parentheses_helper(s, index + 1,
                                         left_remove - (c == '(' ? 1 : 0),
                                         right_remove - (c == ')' ? 1 : 0),
                                         left_count, right_count,
                                         current, depth,
                                         result, result_count);
    }
    
    // Include caracterul curent
    current[depth] = c;
    
    if (c != '(' && c != ')') {
        remove_invalid_parentheses_helper(s, index + 1, left_remove, right_remove,
                                         left_count, right_count,
                                         current, depth + 1,
                                         result, result_count);
    } else if (c == '(') {
        remove_invalid_parentheses_helper(s, index + 1, left_remove, right_remove,
                                         left_count + 1, right_count,
                                         current, depth + 1,
                                         result, result_count);
    } else if (right_count < left_count) {
        remove_invalid_parentheses_helper(s, index + 1, left_remove, right_remove,
                                         left_count, right_count + 1,
                                         current, depth + 1,
                                         result, result_count);
    }
}

char** remove_invalid_parentheses(char* s, int* returnSize) {
    int left_remove = 0, right_remove = 0;
    
    // Calculează numărul de paranteze de eliminat
    for (int i = 0; s[i] != '\0'; i++) {
        if (s[i] == '(') {
            left_remove++;
        } else if (s[i] == ')') {
            if (left_remove > 0) {
                left_remove--;
            } else {
                right_remove++;
            }
        }
    }
    
    char** result = (char**)new Node());
    char* current = (char*)new Node() + 1) * sizeof(char));
    int result_count = 0;
    
    remove_invalid_parentheses_helper(s, 0, left_remove, right_remove,
                                    0, 0, current, 0,
                                    result, &result_count);
    
    *returnSize = result_count;
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Add Operators**: O(4^n) worst case
- **Remove Invalid Parentheses**: O(2^n) worst case

### Exemple din Viața Reală

1. **Add operators**: Generare expresii
2. **Remove parentheses**: Curățare expresii
3. **Expression evaluation**: Evaluare expresii

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Optimizare**: Găsește soluții eficiente
3. **Cazuri speciale**: Gestionează edge cases
4. **Exponential**: Poate fi costisitor

## 📝 Exemple Practice

```java
// Word Break II (găsește toate modurile de a sparge string-ul)
public static void word_break_ii_helper(char* s, char** wordDict, int wordDictSize,
                         int index, char* current, int depth,
                         char** result, int* result_count) {
    if (index == strlen(s)) {
        current[depth - 1] = '\0';  // Elimină ultimul spațiu
        result[*result_count] = (char*)new Node() * sizeof(char));
        strcpy(result[*result_count], current);
        (*result_count)++;
        return;
    }
    
    for (int i = 0; i < wordDictSize; i++) {
        int word_len = strlen(wordDict[i]);
        if (index + word_len <= strlen(s) &&
            strncmp(s + index, wordDict[i], word_len) == 0) {
            
            strncpy(current + depth, wordDict[i], word_len);
            current[depth + word_len] = ' ';
            
            word_break_ii_helper(s, wordDict, wordDictSize,
                                index + word_len,
                                current, depth + word_len + 1,
                                result, result_count);
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Backtracking - Constraint Satisfaction (Day 183)
- Concepte următoare: Recapitulare Backtracking (Day 185)

## 💻 Probleme LeetCode

- [Expression Add Operators](https://leetcode.com/problems/expression-add-operators/)
- [Remove Invalid Parentheses](https://leetcode.com/problems/remove-invalid-parentheses/)
