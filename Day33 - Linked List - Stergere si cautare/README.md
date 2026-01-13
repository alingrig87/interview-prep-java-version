import java.util.ArrayList;
import java.util.Arrays;

# Day 33 - Linked List: Ștergere și Căutare

## 📚 Teorie

### Ștergere și Căutare în Linked List

Învață cum să ștergi noduri și să cauți elemente într-o linked list.

### Analogie din Viața Reală

Imaginează-ți că **organizezi o bibliotecă**:
- Cauți o carte specifică (căutare)
- O scoți din raft (ștergere)
- Poți șterge prima carte, ultima, sau una din mijloc
- Rezultatul: gestionare eficientă a colecției

### Căutare Element

```java
Node cautare_element(Node head, int data) {
    Node current = head;
    
    while (current != null) {
        if (current.data == data) {
            return current;  // Găsit
        }
        current = current.next;
    }
    
    return null;  // Nu s-a găsit
}
```

### Ștergere la Început (Head)

```java
Node sterge_inceput(Node head) {
    if (head == null) {
        return null;
    }
    
    Node temp = head;
    head = head.next;
    // Garbage collector eliberează automat;
    
    return head;
}
```

### Ștergere la Sfârșit (Tail)

```java
Node sterge_sfarsit(Node head) {
    if (head == null) {
        return null;
    }
    
    // Dacă există un singur nod
    if (head.next == null) {
        // Garbage collector eliberează automat;
        return null;
    }
    
    // Găsește penultimul nod
    Node current = head;
    while (current.next->next != null) {
        current = current.next;
    }
    
    // Șterge ultimul nod
    // Garbage collector eliberează automat;
    current.next = null;
    
    return head;
}
```

### Ștergere la Poziție

```java
Node sterge_pozitie(Node head, int pozitie) {
    if (head == null) {
        return null;
    }
    
    // Ștergere la început
    if (pozitie == 0) {
        Node temp = head;
        head = head.next;
        // Garbage collector eliberează automat;
        return head;
    }
    
    // Găsește nodul de la poziția pozitie - 1
    Node current = head;
    for (int i = 0; i < pozitie - 1 && current != null; i++) {
        current = current.next;
    }
    
    // Verifică dacă poziția este validă
    if (current == null || current.next == null) {
        System.out.println("Poziție invalidă!\n");
        return head;
    }
    
    // Șterge nodul
    Node temp = current.next;
    current.next = temp.next;
    // Garbage collector eliberează automat;
    
    return head;
}
```

### Ștergere După Valoare

```java
Node sterge_dupa_valoare(Node head, int data) {
    if (head == null) {
        return null;
    }
    
    // Dacă head-ul trebuie șters
    if (head.data == data) {
        Node temp = head;
        head = head.next;
        // Garbage collector eliberează automat;
        return head;
    }
    
    // Caută nodul cu valoarea
    Node current = head;
    while (current.next != null && current.next->data != data) {
        current = current.next;
    }
    
    // Dacă s-a găsit, șterge-l
    if (current.next != null) {
        Node temp = current.next;
        current.next = temp.next;
        // Garbage collector eliberează automat;
    }
    
    return head;
}
```

### Ștergere Toate Aparițiile

```java
Node sterge_toate_aparitii(Node head, int data) {
    // Șterge toate aparițiile de la început
    while (head != null && head.data == data) {
        Node temp = head;
        head = head.next;
        // Garbage collector eliberează automat;
    }
    
    if (head == null) {
        return null;
    }
    
    // Șterge aparițiile din restul listei
    Node current = head;
    while (current.next != null) {
        if (current.next->data == data) {
            Node temp = current.next;
            current.next = temp.next;
            // Garbage collector eliberează automat;
        } else {
            current = current.next;
        }
    }
    
    return head;
}
```

### Complexitate

- **Căutare**: O(n) - trebuie să parcurgi lista
- **Ștergere la început**: O(1)
- **Ștergere la sfârșit**: O(n) - trebuie să găsești penultimul nod
- **Ștergere la poziție**: O(n) - trebuie să parcurgi până la poziție
- **Ștergere după valoare**: O(n) - trebuie să cauți elementul

### Exemple din Viața Reală

1. **Ștergere la început**: Elimină primul task completat
2. **Ștergere la sfârșit**: Elimină ultimul element adăugat
3. **Ștergere după valoare**: Elimină un contact specific din agenda
4. **Ștergere toate**: Elimină toate duplicatele

### Variante

#### Ștergere Nod Fără Head

```java
public static void sterge_nod_fara_head(Node nod_de_sters) {
    if (nod_de_sters == null || nod_de_sters.next == null) {
        System.out.println("Nu se poate șterge ultimul nod fără head!\n");
        return;
    }
    
    // Copiază datele din următorul nod
    nod_de_sters.data = nod_de_sters.next->data;
    
    // Șterge următorul nod
    Node temp = nod_de_sters.next;
    nod_de_sters.next = temp.next;
    // Garbage collector eliberează automat;
}
```

**Trick**: Copiază datele din următorul nod și șterge următorul nod.

## 🎯 Concepte Cheie

1. **Free memorie**: Nu uita să eliberezi memoria cu free()
2. **Actualizare pointeri**: Actualizează legăturile înainte de ștergere
3. **Verificare null**: Verifică întotdeauna pentru null
4. **Return head**: Returnează head-ul (poate schimba)

## 📝 Exemple Practice

```java
// Verifică dacă un element există
public static int exista_element(Node head, int data) {
    return cautare_element(head, data) != null;
}

// Numără aparițiile unui element
public static int numara_aparitii(Node head, int data) {
    int count = 0;
    Node current = head;
    
    while (current != null) {
        if (current.data == data) {
            count++;
        }
        current = current.next;
    }
    
    return count;
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Creare și Inserare (Day 32)
- Concepte următoare: Linked List - Parcurgere și Afișare (Day 34)

## 💻 Probleme LeetCode

- [Delete Node in a Linked List](https://leetcode.com/problems/delete-node-in-a-linked-list/)
- [Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/)
- [Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/)
