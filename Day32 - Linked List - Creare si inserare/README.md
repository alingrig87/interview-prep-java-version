# Day 32 - Linked List: Creare și Inserare

## 📚 Teorie

### Creare și Inserare în Linked List

Învață cum să creezi noduri noi și să le inserezi în linked list în diferite poziții.

### Analogie din Viața Reală

Imaginează-ți că adaugi **cărți într-o bibliotecă**:
- Creezi o carte nouă (nod nou)
- O pui la început (inserare la head)
- O pui la sfârșit (inserare la tail)
- O pui între două cărți (inserare la poziție)
- Rezultatul: organizare flexibilă a cărților

### Creare Nod

#### Implementare de la Zero

```java
// Folosind Node.java din Day31
public static Node creareNod(int data) {
    return new Node(data);
}
```

#### Cu Java Collections Framework

```java
import java.util.LinkedList;

LinkedList<Integer> list = new LinkedList<>();
list.addFirst(10);  // Inserare la început
list.addLast(20);   // Inserare la sfârșit
```

### Inserare la Început (Head)

#### Implementare de la Zero

```java
public static Node inserareInceput(Node head, int data) {
    Node nodNou = new Node(data);
    nodNou.next = head;
    return nodNou;  // Noul head
}
```

#### Cu LinkedList din Collections

```java
LinkedList<Integer> list = new LinkedList<>();
list.addFirst(data);  // O(1)
```

### Inserare la Sfârșit (Tail)

```java
Node inserare_sfarsit(Node head, int data) {
    Node nod_nou = creare_nod(data);
    
    // Dacă lista este goală
    if (head == null) {
        return nod_nou;
    }
    
    // Găsește ultimul nod
    Node current = head;
    while (current.next != null) {
        current = current.next;
    }
    
    // Inserează la sfârșit
    current.next = nod_nou;
    return head;
}
```

### Inserare la Poziție Specificată

```java
Node inserare_pozitie(Node head, int data, int pozitie) {
    Node nod_nou = creare_nod(data);
    
    // Inserare la început
    if (pozitie == 0) {
        nod_nou.next = head;
        return nod_nou;
    }
    
    // Găsește nodul de la poziția pozitie - 1
    Node current = head;
    for (int i = 0; i < pozitie - 1 && current != null; i++) {
        current = current.next;
    }
    
    // Verifică dacă poziția este validă
    if (current == null) {
        System.out.println("Poziție invalidă!\n");
        // Garbage collector eliberează automat;
        return head;
    }
    
    // Inserează nodul
    nod_nou.next = current.next;
    current.next = nod_nou;
    
    return head;
}
```

### Inserare După un Nod

```java
public static void inserare_dupa_nod(Node nod_anterior, int data) {
    if (nod_anterior == null) {
        System.out.println("Nodul anterior nu poate fi null!\n");
        return;
    }
    
    Node nod_nou = creare_nod(data);
    nod_nou.next = nod_anterior.next;
    nod_anterior.next = nod_nou;
}
```

### Inserare în Listă Sortată

```java
Node inserare_sortat(Node head, int data) {
    Node nod_nou = creare_nod(data);
    
    // Dacă lista este goală sau data este mai mică decât head
    if (head == null || data < head.data) {
        nod_nou.next = head;
        return nod_nou;
    }
    
    // Găsește poziția corectă
    Node current = head;
    while (current.next != null && current.next->data < data) {
        current = current.next;
    }
    
    // Inserează nodul
    nod_nou.next = current.next;
    current.next = nod_nou;
    
    return head;
}
```

### Complexitate

- **Inserare la început**: O(1)
- **Inserare la sfârșit**: O(n) - trebuie să găsești ultimul nod
- **Inserare la poziție**: O(n) - trebuie să parcurgi până la poziție
- **Inserare sortată**: O(n) - în cel mai rău caz

### Exemple din Viața Reală

1. **Inserare la început**: Adaugă o notă nouă la începutul listei
2. **Inserare la sfârșit**: Adaugă un task nou la sfârșitul cozii
3. **Inserare sortată**: Adaugă un nume în agenda sortată alfabetic
4. **Inserare după nod**: Adaugă un element după un element specific

### Variante

#### Inserare cu Tail Pointer

```java
class LinkedList {
    Node head;
    Node tail;  // Pointer către ultimul nod
};

public static void inserare_sfarsit_optimizat(LinkedList list, int data) {
    Node nod_nou = creare_nod(data);
    
    if (list.head == null) {
        list.head = nod_nou;
        list.tail = nod_nou;
    } else {
        list.tail->next = nod_nou;
        list.tail = nod_nou;
    }
}
```

**Avantaj**: Inserare la sfârșit devine O(1)

## 🎯 Concepte Cheie

1. **Alocare memorie**: Folosește malloc pentru noduri noi
2. **Actualizare pointeri**: Actualizează legăturile corect
3. **Verificare null**: Verifică întotdeauna pentru null
4. **Return head**: Returnează head-ul (poate schimba)

## 📝 Exemple Practice

```java
// Creează o listă din array
Node creare_lista_din_array(int[] arr, int n) {
    Node head = null;
    
    for (int i = n - 1; i >= 0; i--) {
        head = inserare_inceput(head, arr[i]);
    }
    
    return head;
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Introducere (Day 31)
- Concepte următoare: Linked List - Ștergere și Căutare (Day 33)

## 💻 Probleme LeetCode

- [Insert into a Sorted Circular Linked List](https://leetcode.com/problems/insert-into-a-sorted-circular-linked-list/)
- [Insertion Sort List](https://leetcode.com/problems/insertion-sort-list/)
