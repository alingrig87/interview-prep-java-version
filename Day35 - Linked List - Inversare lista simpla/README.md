import java.util.ArrayList;
import java.util.Arrays;

# Day 35 - Linked List: Inversare Listă Simplă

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


### Inversare Linked List

Inversează ordinea nodurilor într-o linked list simplă.

### Analogie din Viața Reală

Imaginează-ți că **inversezi ordinea cărților** pe un raft:
- Prima carte devine ultima
- Ultima carte devine prima
- Toate cărțile își schimbă poziția
- Rezultatul: o nouă ordine inversă

### Metoda 1: Iterativă (Three Pointers)

```java
Node inversare_iterativa(Node head) {
    Node prev = null;
    Node current = head;
    Node next = null;
    
    while (current != null) {
        // Salvează următorul nod
        next = current.next;
        
        // Inversează pointerul
        current.next = prev;
        
        // Mută pointerii un pas înainte
        prev = current;
        current = next;
    }
    
    // prev este noul head
    return prev;
}
```

### Cum Funcționează

```
Lista inițială: 1 -> 2 -> 3 -> 4 -> null

Pas 1: prev=null, current=1, next=2
       1 -> null (prev=1, current=2)

Pas 2: prev=1, current=2, next=3
       2 -> 1 -> null (prev=2, current=3)

Pas 3: prev=2, current=3, next=4
       3 -> 2 -> 1 -> null (prev=3, current=4)

Pas 4: prev=3, current=4, next=null
       4 -> 3 -> 2 -> 1 -> null (prev=4, current=null)

Rezultat: 4 -> 3 -> 2 -> 1 -> null
```

### Metoda 2: Recursivă

```java
Node inversare_recursiva(Node head) {
    // Caz de bază
    if (head == null || head.next == null) {
        return head;
    }
    
    // Inversează restul listei
    Node rest = inversare_recursiva(head.next);
    
    // Head-ul curent devine următorul pentru ultimul nod din rest
    head.next->next = head;
    head.next = null;
    
    // Rest devine noul head
    return rest;
}
```

### Cum Funcționează Recursiv

```
Lista: 1 -> 2 -> 3 -> 4 -> null

Apel 1: inversare_recursiva(1)
  Apel 2: inversare_recursiva(2)
    Apel 3: inversare_recursiva(3)
      Apel 4: inversare_recursiva(4)
        Returnează: 4 (caz de bază)
      
      Rest = 4
      3.next->next = 3 (4.next = 3)
      3.next = null
      Returnează: 4 -> 3
    
    Rest = 4 -> 3
    2.next->next = 2 (3.next = 2)
    2.next = null
    Returnează: 4 -> 3 -> 2
  
  Rest = 4 -> 3 -> 2
  1.next->next = 1 (2.next = 1)
  1.next = null
  Returnează: 4 -> 3 -> 2 -> 1
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu Iterativ**: O(1) - doar trei pointeri
- **Spațiu Recursiv**: O(n) - stivă de recursivitate

### Exemple din Viața Reală

1. **Inversare playlist**: Inversează ordinea melodiilor
2. **Undo/Redo**: Inversează ordinea acțiunilor
3. **Istoric**: Vezi istoricul în ordine inversă
4. **Stack**: Implementează un stack folosind inversare

### Variante

#### Inversare Parțială (de la poziție la poziție)

```java
Node inversare_partiala(Node head, int stanga, int dreapta) {
    if (head == null || stanga == dreapta) {
        return head;
    }
    
    // Găsește nodul de la poziția stanga - 1
    Node dummy = creare_nod(0);
    dummy.next = head;
    Node prev = dummy;
    
    for (int i = 0; i < stanga - 1; i++) {
        prev = prev.next;
    }
    
    // Inversează de la stanga la dreapta
    Node current = prev.next;
    Node next = null;
    
    for (int i = 0; i < dreapta - stanga; i++) {
        next = current.next;
        current.next = next.next;
        next.next = prev.next;
        prev.next = next;
    }
    
    return dummy.next;
}
```

#### Inversare în Grupuri de K

```java
Node inversare_grupuri_k(Node head, int k) {
    if (head == null || k == 1) {
        return head;
    }
    
    // Verifică dacă există k noduri
    Node current = head;
    int count = 0;
    while (current != null && count < k) {
        current = current.next;
        count++;
    }
    
    if (count == k) {
        // Inversează primele k noduri
        current = inversare_grupuri_k(current, k);
        
        // Inversează grupul curent
        while (count > 0) {
            Node temp = head.next;
            head.next = current;
            current = head;
            head = temp;
            count--;
        }
        head = current;
    }
    
    return head;
}
```

## 🎯 Concepte Cheie

1. **Three pointers**: prev, current, next pentru inversare iterativă
2. **Recursivitate**: Elegant dar consumă mai multă memorie
3. **Actualizare pointeri**: Ordinea actualizării este crucială
4. **Return head**: Noul head este ultimul nod al listei originale

## 📝 Exemple Practice

```java
// Verifică dacă o listă este palindrom (folosește inversare)
public static int este_palindrom(Node head) {
    if (head == null || head.next == null) {
        return 1;
    }
    
    // Găsește mijlocul
    Node slow = head;
    Node fast = head;
    
    while (fast.next != null && fast.next->next != null) {
        slow = slow.next;
        fast = fast.next->next;
    }
    
    // Inversează a doua jumătate
    Node second_half = inversare_iterativa(slow.next);
    
    // Compară cele două jumătăți
    Node first = head;
    Node second = second_half;
    
    while (second != null) {
        if (first.data != second.data) {
            // Restaurează lista
            slow.next = inversare_iterativa(second_half);
            return 0;
        }
        first = first.next;
        second = second.next;
    }
    
    // Restaurează lista
    slow.next = inversare_iterativa(second_half);
    return 1;
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Parcurgere și Afișare (Day 34)
- Concepte următoare: Linked List - Two Pointers - Middle Element (Day 36)

## 💻 Probleme LeetCode

- [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)
- [Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/)
- [Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/)
