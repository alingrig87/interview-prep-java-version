import java.util.ArrayList;
import java.util.Arrays;

# Day 34 - Linked List: Parcurgere și Afișare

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


### Parcurgere și Afișare Linked List

Învață cum să parcurgi și să afișezi elementele unei linked list.

### Analogie din Viața Reală

Imaginează-ți că **citești o carte**:
- Începi de la prima pagină
- Citești pagina cu pagina în ordine
- Poți citi înainte sau înapoi (dacă e dublă)
- Rezultatul: acces la toate informațiile

### Parcurgere Simplă

```java
public static void afisare_lista(Node head) {
    Node current = head;
    
    while (current != null) {
        System.out.println("%d -> " + current.data);
        current = current.next;
    }
    System.out.println("null\n");
}
```

### Parcurgere Recursivă

```java
public static void afisare_lista_recursiv(Node head) {
    if (head == null) {
        System.out.println("null\n");
        return;
    }
    
    System.out.println("%d -> " + head.data);
    afisare_lista_recursiv(head.next);
}
```

### Numărare Elemente

```java
public static int numar_elemente(Node head) {
    int count = 0;
    Node current = head;
    
    while (current != null) {
        count++;
        current = current.next;
    }
    
    return count;
}
```

### Găsire Ultimul Nod

```java
Node gaseste_ultimul(Node head) {
    if (head == null) {
        return null;
    }
    
    Node current = head;
    while (current.next != null) {
        current = current.next;
    }
    
    return current;
}
```

### Găsire Al N-lea Nod

```java
Node gaseste_al_n_lea(Node head, int n) {
    if (head == null || n < 0) {
        return null;
    }
    
    Node current = head;
    for (int i = 0; i < n && current != null; i++) {
        current = current.next;
    }
    
    return current;
}
```

### Parcurgere cu Index

```java
public static void afisare_cu_index(Node head) {
    int index = 0;
    Node current = head;
    
    while (current != null) {
        System.out.println("Index %d: %d\n" + index, current.data);
        current = current.next;
        index++;
    }
}
```

### Parcurgere Inversă (Recursiv)

```java
public static void afisare_inversa_recursiv(Node head) {
    if (head == null) {
        return;
    }
    
    // Parcurge mai întâi restul listei
    afisare_inversa_recursiv(head.next);
    
    // Apoi afișează elementul curent
    System.out.println("%d -> " + head.data);
}
```

### Parcurgere Inversă (Iterativ cu Stack)

```java
public static void afisare_inversa_iterativ(Node head) {
    // Creează un stack
    int[] stack;
    int top = -1;
    
    // Pune toate elementele în stack
    Node current = head;
    while (current != null) {
        stack[++top] = current.data;
        current = current.next;
    }
    
    // Scoate și afișează din stack
    while (top >= 0) {
        System.out.println("%d -> " + stack[top--]);
    }
    System.out.println("null\n");
}
```

### Complexitate

- **Parcurgere simplă**: O(n) timp, O(1) spațiu
- **Parcurgere recursivă**: O(n) timp, O(n) spațiu (stivă)
- **Numărare**: O(n) timp, O(1) spațiu
- **Găsire al n-lea**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Parcurgere simplă**: Citești o listă de task-uri
2. **Parcurgere inversă**: Vezi istoricul în ordine inversă
3. **Numărare**: Numări câte elemente ai
4. **Găsire specifică**: Găsești elementul de la o poziție

### Variante

#### Parcurgere cu Condiție

```java
public static void afisare_conditie(Node head, int valoare_minima) {
    Node current = head;
    
    while (current != null) {
        if (current.data >= valoare_minima) {
            System.out.println("%d -> " + current.data);
        }
        current = current.next;
    }
    System.out.println("null\n");
}
```

#### Parcurgere cu Callback

```java
typedef void (*Callback)(int data);

public static void parcurgere_cu_callback(Node head, Callback func) {
    Node current = head;
    
    while (current != null) {
        func(current.data);
        current = current.next;
    }
}

// Exemplu de utilizare
public static void print_data(int data) {
    System.out.println("%d " + data);
}

public static void square_data(int data) {
    System.out.println("%d " + data * data);
}
```

## 🎯 Concepte Cheie

1. **Parcurgere secvențială**: Acces doar secvențial, nu direct
2. **Verificare null**: Verifică întotdeauna pentru sfârșitul listei
3. **Recursivitate**: Alternativă elegantă pentru parcurgere
4. **Stack pentru invers**: Folosește stack pentru parcurgere inversă

## 📝 Exemple Practice

```java
// Verifică dacă lista este goală
public static int lista_goala(Node head) {
    return head == null;
}

// Găsește suma tuturor elementelor
public static int suma_elemente(Node head) {
    int suma = 0;
    Node current = head;
    
    while (current != null) {
        suma += current.data;
        current = current.next;
    }
    
    return suma;
}

// Găsește elementul maxim
public static int element_maxim(Node head) {
    if (head == null) {
        return INT_MIN;
    }
    
    int max = head.data;
    Node current = head.next;
    
    while (current != null) {
        if (current.data > max) {
            max = current.data;
        }
        current = current.next;
    }
    
    return max;
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Ștergere și Căutare (Day 33)
- Concepte următoare: Linked List - Inversare Listă Simplă (Day 35)

## 💻 Probleme LeetCode

- [Print Linked List](https://leetcode.com/problems/design-linked-list/)
- [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)
