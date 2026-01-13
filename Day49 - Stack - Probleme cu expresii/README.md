# Day 49 - Stack: Probleme cu Expresii

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Probleme Avansate cu Expresii

Rezolvă probleme complexe de evaluare și transformare de expresii folosind stack.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi ecuații matematice complexe**:
- Ai expresii cu multiple operatori și paranteze
- Trebuie să respecti ordinea operațiilor
- Trebuie să simplifici și să optimizezi
- Rezultatul: expresii evaluate corect și eficient

### 1. Basic Calculator (cu +, -, paranteze)

```java
public static int calculate_basic(char* s) {
    int n = strlen(s);
    int stack[n];
    int top = -1;
    int rezultat = 0;
    int semn = 1;  // 1 pentru +, -1 pentru -
    int numar = 0;
    
    for (int i = 0; i < n; i++) {
        char c = s[i];
        
        if (c >= '0' && c <= '9') {
            // Construiește numărul
            numar = numar * 10 + (c - '0');
        } else if (c == '+' || c == '-') {
            // Adaugă numărul anterior la rezultat
            rezultat += semn * numar;
            numar = 0;
            semn = (c == '+') ? 1 : -1;
        } else if (c == '(') {
            // Salvează rezultatul și semnul în stack
            top++;
            stack[top] = rezultat;
            top++;
            stack[top] = semn;
            rezultat = 0;
            semn = 1;
        } else if (c == ')') {
            // Finalizează numărul curent
            rezultat += semn * numar;
            numar = 0;
            
            // Restaurează rezultatul și semnul
            int vechi_semn = stack[top];
            top--;
            int vechi_rezultat = stack[top];
            top--;
            
            rezultat = vechi_rezultat + vechi_semn * rezultat;
        }
    }
    
    // Adaugă ultimul număr
    rezultat += semn * numar;
    
    return rezultat;
}
```

### 2. Basic Calculator II (cu +, -, *, /)

```java
public static int calculate_ii(char* s) {
    int n = strlen(s);
    int stack[n];
    int top = -1;
    int numar = 0;
    char operator = '+';
    
    for (int i = 0; i < n; i++) {
        char c = s[i];
        
        if (c >= '0' && c <= '9') {
            numar = numar * 10 + (c - '0');
        }
        
        if ((c < '0' && c != ' ') || i == n - 1) {
            if (operator == '+') {
                top++;
                stack[top] = numar;
            } else if (operator == '-') {
                top++;
                stack[top] = -numar;
            } else if (operator == '*') {
                stack[top] = stack[top] * numar;
            } else if (operator == '/') {
                stack[top] = stack[top] / numar;
            }
            
            operator = c;
            numar = 0;
        }
    }
    
    // Adună toate elementele din stack
    int rezultat = 0;
    while (top >= 0) {
        rezultat += stack[top];
        top--;
    }
    
    return rezultat;
}
```

### 3. Decode String

Decodifică un string codat: `k[encoded_string]`.

```java
char* decode_string(char* s) {
    int n = strlen(s);
    char* stack_numere = (char*)new Node());
    char* stack_string = (char*)new Node());
    int top_numere = -1;
    int top_string = -1;
    
    int numar = 0;
    char* current_string = (char*)new Node() * sizeof(char));
    int current_len = 0;
    
    for (int i = 0; i < n; i++) {
        char c = s[i];
        
        if (c >= '0' && c <= '9') {
            numar = numar * 10 + (c - '0');
        } else if (c == '[') {
            // Salvează numărul și string-ul curent
            top_numere++;
            stack_numere[top_numere] = numar;
            numar = 0;
            
            // Salvează string-ul curent
            for (int j = 0; j < current_len; j++) {
                top_string++;
                stack_string[top_string] = current_string[j];
            }
            current_len = 0;
        } else if (c == ']') {
            // Extrage numărul și string-ul anterior
            int k = stack_numere[top_numere];
            top_numere--;
            
            // Construiește string-ul repetat
            char* temp = (char*)new Node() * sizeof(char));
            int temp_len = 0;
            
            for (int j = 0; j < k; j++) {
                for (int l = 0; l < current_len; l++) {
                    temp[temp_len++] = current_string[l];
                }
            }
            temp[temp_len] = '\0';
            
            // Restaurează string-ul anterior
            current_len = 0;
            while (top_string >= 0 && stack_string[top_string] != '\0') {
                current_string[current_len++] = stack_string[top_string];
                top_string--;
            }
            
            // Adaugă string-ul repetat
            for (int j = temp_len - 1; j >= 0; j--) {
                current_string[current_len++] = temp[j];
            }
            
            // Garbage collector eliberează automat;
        } else {
            // Caracter normal
            current_string[current_len++] = c;
        }
    }
    
    current_string[current_len] = '\0';
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    
    return current_string;
}
```

### 4. Remove Invalid Parentheses

Elimină numărul minim de paranteze pentru a face expresia validă (toate combinațiile).

```java
public static void remove_invalid_recursiv(char* s, int index, int left_remove, 
                             int right_remove, int left_count, 
                             int right_count, char* current, 
                             int current_len, char** rezultat, int* count) {
    if (index == strlen(s)) {
        if (left_remove == 0 && right_remove == 0 && left_count == right_count) {
            current[current_len] = '\0';
            rezultat[*count] = (char*)new Node() * sizeof(char));
            strcpy(rezultat[*count], current);
            (*count)++;
        }
        return;
    }
    
    char c = s[index];
    
    // Caz 1: Elimină caracterul curent
    if ((c == '(' && left_remove > 0) || (c == ')' && right_remove > 0)) {
        remove_invalid_recursiv(s, index + 1, 
                               left_remove - (c == '(' ? 1 : 0),
                               right_remove - (c == ')' ? 1 : 0),
                               left_count, right_count,
                               current, current_len, rezultat, count);
    }
    
    // Caz 2: Păstrează caracterul
    current[current_len] = c;
    
    if (c != '(' && c != ')') {
        remove_invalid_recursiv(s, index + 1, left_remove, right_remove,
                               left_count, right_count,
                               current, current_len + 1, rezultat, count);
    } else if (c == '(') {
        remove_invalid_recursiv(s, index + 1, left_remove, right_remove,
                               left_count + 1, right_count,
                               current, current_len + 1, rezultat, count);
    } else if (right_count < left_count) {
        remove_invalid_recursiv(s, index + 1, left_remove, right_remove,
                               left_count, right_count + 1,
                               current, current_len + 1, rezultat, count);
    }
}
```

### Complexitate

- **Basic Calculator**: O(n) timp, O(n) spațiu
- **Basic Calculator II**: O(n) timp, O(n) spațiu
- **Decode String**: O(n) timp, O(n) spațiu
- **Remove Invalid**: O(2^n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Basic calculator**: Evaluează expresii simple
2. **Calculator II**: Evaluează expresii cu toate operațiile
3. **Decode string**: Decodifică string-uri comprimate
4. **Remove invalid**: Corectează expresii cu erori

## 🎯 Concepte Cheie

1. **Stack pentru paranteze**: Gestionează nivelurile de paranteze
2. **Stack pentru operatori**: Gestionează precedența
3. **Backtracking**: Pentru toate combinațiile
4. **Parsing**: Analizează expresia caracter cu caracter

## 📝 Exemple Practice

```java
// Simplifică o expresie (elimină paranteze inutile)
char* simplifica_expresie(char* s) {
    // Elimină parantezele care nu schimbă rezultatul
    // Ex: (a+b) -> a+b, dar (a*b)+c -> a*b+c
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Probleme cu Paranteze (Day 48)
- Concepte următoare: Stack - Probleme Complexe (Day 50)

## 💻 Probleme LeetCode

- [Basic Calculator](https://leetcode.com/problems/basic-calculator/)
- [Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/)
- [Decode String](https://leetcode.com/problems/decode-string/)
