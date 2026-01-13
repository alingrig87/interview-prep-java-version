# Day 45 - Stack: Evaluare Expresii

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


### Evaluare Expresii cu Stack

Evaluează expresii matematice folosind stack pentru a gestiona operatorii și operanzii.

### Analogie din Viața Reală

Imaginează-ți că **calculezi o expresie matematică**:
- Ai numere și operatori (+, -, *, /)
- Trebuie să respecti ordinea operațiilor (PEMDAS)
- Folosești stive pentru a ține minte numerele și operatorii
- Rezultatul: valoarea finală a expresiei

### Notații

1. **Infix**: `3 + 4 * 2` (forma obișnuită)
2. **Postfix (RPN)**: `3 4 2 * +` (Reverse Polish Notation)
3. **Prefix (Polish)**: `+ 3 * 4 2` (Polish Notation)

### Evaluare Postfix (Cel Mai Simplu)

```java
public static int evaluare_postfix(char* expresie) {
    int n = strlen(expresie);
    int stack[n];
    int top = -1;
    
    for (int i = 0; i < n; i++) {
        char c = expresie[i];
        
        // Ignoră spații
        if (c == ' ') {
            continue;
        }
        
        // Dacă este cifră, o adaugă în stack
        if (c >= '0' && c <= '9') {
            int numar = 0;
            while (i < n && expresie[i] >= '0' && expresie[i] <= '9') {
                numar = numar * 10 + (expresie[i] - '0');
                i++;
            }
            i--;  // Compensează incrementul din for
            top++;
            stack[top] = numar;
        }
        // Dacă este operator
        else if (c == '+' || c == '-' || c == '*' || c == '/') {
            // Extrage doi operanzi
            if (top < 1) {
                System.out.println("Expresie invalidă!\n");
                return -1;
            }
            
            int operand2 = stack[top];
            top--;
            int operand1 = stack[top];
            top--;
            
            // Efectuează operația
            int rezultat;
            switch (c) {
                case '+':
                    rezultat = operand1 + operand2;
                    break;
                case '-':
                    rezultat = operand1 - operand2;
                    break;
                case '*':
                    rezultat = operand1 * operand2;
                    break;
                case '/':
                    if (operand2 == 0) {
                        System.out.println("Împărțire la zero!\n");
                        return -1;
                    }
                    rezultat = operand1 / operand2;
                    break;
            }
            
            // Pune rezultatul înapoi în stack
            top++;
            stack[top] = rezultat;
        }
    }
    
    // Rezultatul final este în stack
    if (top != 0) {
        System.out.println("Expresie invalidă!\n");
        return -1;
    }
    
    return stack[0];
}
```

### Conversie Infix la Postfix

```java
public static int precedenta(char op) {
    if (op == '+' || op == '-') {
        return 1;
    } else if (op == '*' || op == '/') {
        return 2;
    }
    return 0;
}

public static void infix_la_postfix(char* infix, char* postfix) {
    int n = strlen(infix);
    char stack[n];
    int top = -1;
    int j = 0;  // Index pentru postfix
    
    for (int i = 0; i < n; i++) {
        char c = infix[i];
        
        if (c == ' ') {
            continue;
        }
        
        // Dacă este operand, îl adaugă direct
        if ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'z')) {
            postfix[j++] = c;
        }
        // Dacă este paranteză deschisă
        else if (c == '(') {
            top++;
            stack[top] = c;
        }
        // Dacă este paranteză închisă
        else if (c == ')') {
            while (top >= 0 && stack[top] != '(') {
                postfix[j++] = stack[top];
                top--;
            }
            if (top >= 0) {
                top--;  // Elimină '('
            }
        }
        // Dacă este operator
        else {
            while (top >= 0 && stack[top] != '(' && 
                   precedenta(stack[top]) >= precedenta(c)) {
                postfix[j++] = stack[top];
                top--;
            }
            top++;
            stack[top] = c;
        }
    }
    
    // Adaugă operatorii rămași
    while (top >= 0) {
        postfix[j++] = stack[top];
        top--;
    }
    
    postfix[j] = '\0';
}
```

### Evaluare Infix (Cu Paranteze)

```java
public static int evaluare_infix(char* expresie) {
    // Convertește la postfix
    char postfix[1000];
    infix_la_postfix(expresie, postfix);
    
    // Evaluează postfix
    return evaluare_postfix(postfix);
}
```

### Complexitate

- **Evaluare Postfix**: O(n) timp, O(n) spațiu
- **Conversie Infix→Postfix**: O(n) timp, O(n) spațiu
- **Evaluare Infix**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Calculator**: Evaluează expresii matematice
2. **Compilator**: Evaluează expresii în cod
3. **Spreadsheet**: Calculează formule
4. **Evaluare condiții**: Evaluează condiții logice

### Variante

#### Evaluare cu Numere Negative

```java
public static int evaluare_postfix_negativ(char* expresie) {
    // Similar, dar gestionează semnul minus unar
    // "-" la început sau după operator = negare
    // "-" între operanzi = scădere
}
```

#### Evaluare cu Funcții (sin, cos, etc.)

```java
public static int evaluare_cu_functii(char* expresie) {
    // Adaugă suport pentru funcții matematice
    // sin, cos, log, sqrt, etc.
}
```

## 🎯 Concepte Cheie

1. **Stack pentru operanzi**: Ține numerele
2. **Stack pentru operatori**: Ține operatorii cu precedență
3. **Postfix simplu**: Evaluează de la stânga la dreapta
4. **Precedență**: * și / au precedență peste + și -

## 📝 Exemple Practice

```java
// Verifică dacă o expresie este validă (fără a o evalua)
public static int expresie_valida(char* expresie) {
    int n = strlen(expresie);
    int paranteze = 0;
    int operanzi = 0;
    int operatori = 0;
    
    for (int i = 0; i < n; i++) {
        char c = expresie[i];
        
        if (c == ' ') {
            continue;
        }
        
        if (c == '(') {
            paranteze++;
        } else if (c == ')') {
            paranteze--;
            if (paranteze < 0) {
                return 0;  // Prea multe închise
            }
        } else if (c >= '0' && c <= '9') {
            operanzi++;
        } else if (c == '+' || c == '-' || c == '*' || c == '/') {
            operatori++;
        }
    }
    
    // Verifică: paranteze echilibrate și operanzi = operatori + 1
    return (paranteze == 0 && operanzi == operatori + 1);
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Validare Paranteze (Day 44)
- Concepte următoare: Stack - Next Greater Element (Day 46)

## 💻 Probleme LeetCode

- [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/)
- [Basic Calculator](https://leetcode.com/problems/basic-calculator/)
- [Basic Calculator II](https://leetcode.com/problems/basic-calculator-ii/)
