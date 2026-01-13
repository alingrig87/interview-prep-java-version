import java.util.ArrayList;
import java.util.Arrays;

# Day 44 - Stack: Validare Paranteze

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


### Problema Validare Paranteze

Verifică dacă un string de paranteze este valid (bine formatat) - fiecare paranteză deschisă are o paranteză închisă corespunzătoare în ordinea corectă.

### Analogie din Viața Reală

Imaginează-ți că verifici dacă **parantezele dintr-o expresie matematică sunt corecte**:
- Fiecare paranteză deschisă "(" trebuie să aibă o paranteză închisă ")"
- Parantezele trebuie să fie în ordinea corectă
- Nu poți închide o paranteză înainte de a deschide una
- Rezultatul: expresie matematică validă sau nu

### Algoritm cu Stack

```java
public static int validare_paranteze(char* s) {
    int n = strlen(s);
    char stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        char c = s[i];
        
        // Dacă este paranteză deschisă, o adaugă în stack
        if (c == '(' || c == '[' || c == '{') {
            top++;
            stack[top] = c;
        }
        // Dacă este paranteză închisă
        else if (c == ')' || c == ']' || c == '}') {
            // Verifică dacă stack-ul este goală
            if (top < 0) {
                return 0;  // Paranteză închisă fără deschisă
            }
            
            // Verifică dacă se potrivește
            char deschisa = stack[top];
            top--;
            
            if ((c == ')' && deschisa != '(') ||
                (c == ']' && deschisa != '[') ||
                (c == '}' && deschisa != '{')) {
                return 0;  // Nu se potrivește
            }
        }
    }
    
    // Stack-ul trebuie să fie goală la sfârșit
    return (top == -1);
}
```

### Cum Funcționează

```
String: "([{}])"

i=0: '(' → push în stack: ['(']
i=1: '[' → push în stack: ['(', '[']
i=2: '{' → push în stack: ['(', '[', '{']
i=3: '}' → pop '{' → stack: ['(', '['] ✅ se potrivește
i=4: ']' → pop '[' → stack: ['('] ✅ se potrivește
i=5: ')' → pop '(' → stack: [] ✅ se potrivește
Stack goală → VALID ✅
```

### Exemple

```
"()" → VALID ✅
"()[]{}" → VALID ✅
"([{}])" → VALID ✅
"(]" → INVALID ❌ (nu se potrivește)
"([)]" → INVALID ❌ (ordine greșită)
"(((" → INVALID ❌ (prea multe deschise)
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(n) - stack poate conține toate parantezele deschise

### Exemple din Viața Reală

1. **Validare cod**: Verifică dacă parantezele în cod sunt corecte
2. **Expresii matematice**: Validează expresii matematice
3. **JSON/XML**: Verifică structura documentelor
4. **Editor de text**: Detectează erori de sintaxă

### Variante

#### Validare cu Caractere Ignorate

```java
public static int validare_paranteze_ignorare(char* s) {
    int n = strlen(s);
    char stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        char c = s[i];
        
        // Ignoră caracterele care nu sunt paranteze
        if (c != '(' && c != ')' && c != '[' && c != ']' && 
            c != '{' && c != '}') {
            continue;
        }
        
        if (c == '(' || c == '[' || c == '{') {
            top++;
            stack[top] = c;
        } else {
            if (top < 0) {
                return 0;
            }
            
            char deschisa = stack[top];
            top--;
            
            if ((c == ')' && deschisa != '(') ||
                (c == ']' && deschisa != '[') ||
                (c == '}' && deschisa != '{')) {
                return 0;
            }
        }
    }
    
    return (top == -1);
}
```

#### Găsirea Poziției Primei Paranteze Nevalide

```java
public static int prima_paranteza_nevalida(char* s) {
    int n = strlen(s);
    char stack[n];
    int top = -1;
    int pozitii[n];
    
    for (int i = 0; i < n; i++) {
        char c = s[i];
        
        if (c == '(' || c == '[' || c == '{') {
            top++;
            stack[top] = c;
            pozitii[top] = i;
        } else if (c == ')' || c == ']' || c == '}') {
            if (top < 0) {
                return i;  // Paranteză închisă fără deschisă
            }
            
            char deschisa = stack[top];
            top--;
            
            if ((c == ')' && deschisa != '(') ||
                (c == ']' && deschisa != '[') ||
                (c == '}' && deschisa != '{')) {
                return i;  // Nu se potrivește
            }
        }
    }
    
    if (top >= 0) {
        return pozitii[0];  // Paranteză deschisă fără închisă
    }
    
    return -1;  // Valid
}
```

## 🎯 Concepte Cheie

1. **Stack pentru matching**: Folosește stack pentru a potrivi parantezele
2. **LIFO perfect**: Ultima deschisă este prima închisă
3. **Verificare finală**: Stack-ul trebuie să fie goală
4. **O(n) timp**: O singură parcurgere eficientă

## 📝 Exemple Practice

```java
// Numără numărul minim de paranteze de adăugat pentru validare
public static int paranteze_minime_de_adaugat(char* s) {
    int n = strlen(s);
    int deschise = 0;  // Numără parantezele deschise netratate
    int adaugate = 0;  // Numără parantezele de adăugat
    
    for (int i = 0; i < n; i++) {
        if (s[i] == '(') {
            deschise++;
        } else if (s[i] == ')') {
            if (deschise > 0) {
                deschise--;
            } else {
                adaugate++;  // Trebuie să adaugi o paranteză deschisă
            }
        }
    }
    
    // Adaugă paranteze închise pentru cele deschise rămase
    return adaugate + deschise;
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Implementare cu Linked List (Day 43)
- Concepte următoare: Stack - Evaluare Expresii (Day 45)

## 💻 Probleme LeetCode

- [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)
- [Minimum Remove to Make Valid Parentheses](https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/)
- [Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/)
