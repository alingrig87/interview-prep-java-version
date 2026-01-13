# Day 48 - Stack: Probleme cu Paranteze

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


### Probleme Avansate cu Paranteze

Rezolvă probleme complexe care implică paranteze folosind stack.

### Analogie din Viața Reală

Imaginează-ți că **construiești o structură cu blocuri**:
- Fiecare bloc trebuie să fie bine echilibrat
- Poți adăuga sau elimina blocuri
- Trebuie să găsești cea mai lungă structură validă
- Rezultatul: structuri bine formate și echilibrate

### 1. Longest Valid Parentheses

Găsește lungimea celui mai lung substring de paranteze valide.

```java
public static int longest_valid_parentheses(char* s) {
    int n = strlen(s);
    int stack[n + 1];
    int top = -1;
    
    // Push -1 pentru a marca începutul
    top++;
    stack[top] = -1;
    
    int max_len = 0;
    
    for (int i = 0; i < n; i++) {
        if (s[i] == '(') {
            top++;
            stack[top] = i;
        } else {
            top--;
            
            if (top < 0) {
                // Nu mai avem '(' de potrivit
                top++;
                stack[top] = i;  // Nou început
            } else {
                // Calculează lungimea
                int len = i - stack[top];
                if (len > max_len) {
                    max_len = len;
                }
            }
        }
    }
    
    return max_len;
}
```

### 2. Minimum Remove to Make Valid Parentheses

Elimină numărul minim de paranteze pentru a face string-ul valid.

```java
char* min_remove_to_make_valid(char* s) {
    int n = strlen(s);
    int stack[n];
    int top = -1;
    int remove[n];
    int remove_count = 0;
    
    // Marchează parantezele de eliminat
    for (int i = 0; i < n; i++) {
        remove[i] = 0;
        
        if (s[i] == '(') {
            top++;
            stack[top] = i;
        } else if (s[i] == ')') {
            if (top >= 0) {
                top--;
            } else {
                // ')' fără '(' corespunzător
                remove[i] = 1;
                remove_count++;
            }
        }
    }
    
    // Elimină '(' rămase
    while (top >= 0) {
        remove[stack[top]] = 1;
        remove_count++;
        top--;
    }
    
    // Construiește string-ul rezultat
    char* rezultat = (char*)new Node() * sizeof(char));
    int j = 0;
    
    for (int i = 0; i < n; i++) {
        if (!remove[i]) {
            rezultat[j++] = s[i];
        }
    }
    
    rezultat[j] = '\0';
    return rezultat;
}
```

### 3. Generate Parentheses

Generează toate combinațiile valide de n perechi de paranteze.

```java
public static void generate_recursiv(char* current, int open, int close, int n, 
                       char** rezultat, int* count) {
    // Caz de bază: am folosit toate parantezele
    if (open == n && close == n) {
        rezultat[*count] = (char*)new Node() * sizeof(char));
        strcpy(rezultat[*count], current);
        (*count)++;
        return;
    }
    
    int len = open + close;
    
    // Adaugă '(' dacă mai avem
    if (open < n) {
        current[len] = '(';
        current[len + 1] = '\0';
        generate_recursiv(current, open + 1, close, n, rezultat, count);
    }
    
    // Adaugă ')' dacă este valid (mai multe '(' decât ')')
    if (close < open) {
        current[len] = ')';
        current[len + 1] = '\0';
        generate_recursiv(current, open, close + 1, n, rezultat, count);
    }
}

char** generate_parenthesis(int n, int* returnSize) {
    int max_size = 1;
    for (int i = 1; i <= n; i++) {
        max_size = max_size * (n + i) / i;
    }
    
    char** rezultat = (char**)new Node());
    char* current = (char*)new Node() * sizeof(char));
    *returnSize = 0;
    
    generate_recursiv(current, 0, 0, n, rezultat, returnSize);
    
    // Garbage collector eliberează automat;
    return rezultat;
}
```

### 4. Score of Parentheses

Calculează scorul unei expresii de paranteze valide.

```java
public static int score_of_parentheses(char* s) {
    int n = strlen(s);
    int stack[n];
    int top = -1;
    
    top++;
    stack[top] = 0;  // Scorul curent
    
    for (int i = 0; i < n; i++) {
        if (s[i] == '(') {
            top++;
            stack[top] = 0;  // Nou nivel
        } else {
            int val = stack[top];
            top--;
            
            if (val == 0) {
                // () = 1
                stack[top] += 1;
            } else {
                // (A) = 2 * A
                stack[top] += 2 * val;
            }
        }
    }
    
    return stack[0];
}
```

### Complexitate

- **Longest Valid**: O(n) timp, O(n) spațiu
- **Minimum Remove**: O(n) timp, O(n) spațiu
- **Generate**: O(4^n/√n) timp, O(4^n/√n) spațiu
- **Score**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Longest valid**: Găsește cea mai lungă secțiune validă de cod
2. **Minimum remove**: Corectează erori de sintaxă minim
3. **Generate**: Generează toate expresiile valide
4. **Score**: Evaluează expresii de paranteze

## 🎯 Concepte Cheie

1. **Stack pentru tracking**: Ține evidența parantezelor deschise
2. **Index tracking**: Folosește indici pentru calcularea lungimilor
3. **Backtracking**: Pentru generarea tuturor combinațiilor
4. **Scor recursiv**: Calculează scorul recursiv

## 📝 Exemple Practice

```java
// Verifică dacă poate deveni valid cu maximum k ștergeri
public static int poate_fi_valid_cu_k_stergeri(char* s, int k) {
    int n = strlen(s);
    int stack[n];
    int top = -1;
    int stergeri = 0;
    
    for (int i = 0; i < n; i++) {
        if (s[i] == '(') {
            top++;
            stack[top] = i;
        } else if (s[i] == ')') {
            if (top >= 0) {
                top--;
            } else {
                stergeri++;
                if (stergeri > k) {
                    return 0;
                }
            }
        }
    }
    
    // Elimină '(' rămase
    stergeri += (top + 1);
    
    return stergeri <= k;
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Monotonic Stack (Day 47)
- Concepte următoare: Stack - Probleme cu Expresii (Day 49)

## 💻 Probleme LeetCode

- [Longest Valid Parentheses](https://leetcode.com/problems/longest-valid-parentheses/)
- [Minimum Remove to Make Valid Parentheses](https://leetcode.com/problems/minimum-remove-to-make-valid-parentheses/)
- [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/)
