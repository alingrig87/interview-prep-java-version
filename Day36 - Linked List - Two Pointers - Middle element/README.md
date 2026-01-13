import java.util.ArrayList;
import java.util.Arrays;

# Day 36 - Linked List: Two Pointers - Middle Element

## 📚 Teorie

### Găsirea Elementului din Mijloc

Folosind tehnica two pointers (fast & slow), putem găsi elementul din mijloc al unei linked list într-o singură parcurgere.

### Analogie din Viața Reală

Imaginează-ți că ai **doi alergători** pe o pistă:
- Unul aleargă cu viteză normală (slow)
- Celălalt aleargă de două ori mai repede (fast)
- Când fast ajunge la sfârșit, slow este exact la mijloc
- Rezultatul: găsești mijlocul fără să știi lungimea

### Algoritm Fast & Slow Pointer

```java
Node gaseste_mijloc(Node head) {
    if (head == null || head.next == null) {
        return head;
    }
    
    Node slow = head;
    Node fast = head;
    
    // Fast se mișcă de două ori mai repede
    while (fast != null && fast.next != null) {
        slow = slow.next;        // Un pas
        fast = fast.next->next;  // Doi pași
    }
    
    // Când fast ajunge la sfârșit, slow este la mijloc
    return slow;
}
```

### Cum Funcționează

```
Lista: 1 -> 2 -> 3 -> 4 -> 5 -> null

Pas 1: slow=1, fast=1
Pas 2: slow=2, fast=3
Pas 3: slow=3, fast=5
Pas 4: fast.next == null → STOP

Mijloc: 3 ✅
```

### Pentru Liste cu Număr Par de Elemente

```java
Node gaseste_mijloc_par(Node head) {
    if (head == null) {
        return null;
    }
    
    Node slow = head;
    Node fast = head;
    
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next->next;
    }
    
    // Pentru liste pare, slow este al doilea element din mijloc
    return slow;
}
```

### Găsirea Penultimului Element

```java
Node gaseste_penultimul(Node head) {
    if (head == null || head.next == null) {
        return null;
    }
    
    Node slow = head;
    Node fast = head.next;
    
    while (fast.next != null) {
        slow = slow.next;
        fast = fast.next;
    }
    
    return slow;
}
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(1) - doar doi pointeri

### Exemple din Viața Reală

1. **Găsire mijloc**: Găsești punctul de mijloc într-o coadă
2. **Împărțire listă**: Împarți o listă în două părți egale
3. **Optimizare**: Găsești mijlocul fără să știi lungimea
4. **Algoritmi**: Baza pentru mulți algoritmi (merge sort pe liste)

### Variante

#### Găsirea Al N-lea Element de la Sfârșit

```java
Node gaseste_al_n_lea_de_la_sfarsit(Node head, int n) {
    Node slow = head;
    Node fast = head;
    
    // Mută fast cu n poziții înainte
    for (int i = 0; i < n && fast != null; i++) {
        fast = fast.next;
    }
    
    if (fast == null) {
        return null;  // Lista are mai puțin de n elemente
    }
    
    // Mută ambele pointeri până fast ajunge la sfârșit
    while (fast != null) {
        slow = slow.next;
        fast = fast.next;
    }
    
    return slow;
}
```

#### Verificare dacă Lista are Număr Par sau Impar de Elemente

```java
public static int are_numar_par_elemente(Node head) {
    if (head == null) {
        return 1;  // 0 elemente = par
    }
    
    Node fast = head;
    
    while (fast != null && fast.next != null) {
        fast = fast.next->next;
    }
    
    // Dacă fast este null, lista are număr par de elemente
    return (fast == null);
}
```

## 🎯 Concepte Cheie

1. **Fast & Slow**: Doi pointeri care se mișcă cu viteze diferite
2. **O(n) timp**: O singură parcurgere prin listă
3. **O(1) spațiu**: Doar doi pointeri
4. **Eficient**: Nu necesită să știi lungimea listei

## 📝 Exemple Practice

```java
// Împarte lista în două părți egale
public static void imparte_lista(Node head, Node* prima_jumatate, 
                   Node* a_doua_jumatate) {
    if (head == null || head.next == null) {
        *prima_jumatate = head;
        *a_doua_jumatate = null;
        return;
    }
    
    Node slow = head;
    Node fast = head.next;
    
    // Găsește mijlocul
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next->next;
    }
    
    // Împarte lista
    *prima_jumatate = head;
    *a_doua_jumatate = slow.next;
    slow.next = null;  // Taie legătura
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Inversare Listă Simplă (Day 35)
- Concepte următoare: Linked List - Two Pointers - Detectare Ciclu (Day 37)

## 💻 Probleme LeetCode

- [Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/)
- [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)
