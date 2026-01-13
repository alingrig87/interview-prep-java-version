import java.util.ArrayList;
import java.util.Arrays;

# Day 39 - Linked List: Merge Two Sorted Lists

## 📚 Teorie

### Combinarea a Două Liste Sortate

Combină două linked list-uri sortate într-una singură, păstrând ordinea sortată.

### Analogie din Viața Reală

Imaginează-ți că **combină două pachete de cărți sortate**:
- Ai două pachete, fiecare cu cărți sortate
- Compară prima carte din fiecare pachet
- Ia cartea mai mică și o pui în pachetul nou
- Repetă până când ai combinat ambele pachete
- Rezultatul: un pachet sortat mai mare

### Algoritm Iterativ

```java
Node merge_lists_iterativ(Node list1, Node list2) {
    // Creează un nod dummy pentru a simplifica logica
    Node dummy = creare_nod(0);
    Node current = dummy;
    
    // Combină listele până când una se termină
    while (list1 != null && list2 != null) {
        if (list1.data <= list2.data) {
            current.next = list1;
            list1 = list1.next;
        } else {
            current.next = list2;
            list2 = list2.next;
        }
        current = current.next;
    }
    
    // Adaugă restul elementelor din lista care nu s-a terminat
    if (list1 != null) {
        current.next = list1;
    } else {
        current.next = list2;
    }
    
    Node merged = dummy.next;
    // Garbage collector eliberează automat;
    
    return merged;
}
```

### Algoritm Recursiv

```java
Node merge_lists_recursiv(Node list1, Node list2) {
    // Caz de bază
    if (list1 == null) {
        return list2;
    }
    if (list2 == null) {
        return list1;
    }
    
    // Alege nodul mai mic și continuă recursiv
    if (list1.data <= list2.data) {
        list1.next = merge_lists_recursiv(list1.next, list2);
        return list1;
    } else {
        list2.next = merge_lists_recursiv(list1, list2.next);
        return list2;
    }
}
```

### Cum Funcționează

```
Lista 1: 1 -> 3 -> 5 -> null
Lista 2: 2 -> 4 -> 6 -> null

Pas 1: Compară 1 și 2 → 1 < 2 → adaugă 1
Pas 2: Compară 3 și 2 → 2 < 3 → adaugă 2
Pas 3: Compară 3 și 4 → 3 < 4 → adaugă 3
Pas 4: Compară 5 și 4 → 4 < 5 → adaugă 4
Pas 5: Compară 5 și 6 → 5 < 6 → adaugă 5
Pas 6: Adaugă restul (6)

Rezultat: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null
```

### Complexitate

- **Timp**: O(n + m) - unde n și m sunt lungimile listelor
- **Spațiu Iterativ**: O(1) - doar pointeri
- **Spațiu Recursiv**: O(n + m) - stivă de recursivitate

### Exemple din Viața Reală

1. **Merge sort**: Combină două liste sortate în merge sort
2. **Agende telefonice**: Combină două agende sortate alfabetic
3. **Liste de priorități**: Combină două cozi de priorități
4. **Stream-uri sortate**: Combină două stream-uri de date sortate

### Variante

#### Merge K Sorted Lists

```java
Node merge_k_lists(Node lists[], int k) {
    if (k == 0) {
        return null;
    }
    
    // Merge câte două liste până rămâne una
    while (k > 1) {
        for (int i = 0; i < k / 2; i++) {
            lists[i] = merge_lists_iterativ(lists[i], lists[k - 1 - i]);
        }
        k = (k + 1) / 2;
    }
    
    return lists[0];
}
```

#### Merge cu Eliminare Duplicate

```java
Node merge_fara_duplicate(Node list1, Node list2) {
    Node dummy = creare_nod(0);
    Node current = dummy;
    
    while (list1 != null && list2 != null) {
        if (list1.data < list2.data) {
            if (current == dummy || current.data != list1.data) {
                current.next = list1;
                current = current.next;
            }
            list1 = list1.next;
        } else if (list2.data < list1.data) {
            if (current == dummy || current.data != list2.data) {
                current.next = list2;
                current = current.next;
            }
            list2 = list2.next;
        } else {
            // Elemente egale - adaugă doar unul
            if (current == dummy || current.data != list1.data) {
                current.next = list1;
                current = current.next;
            }
            list1 = list1.next;
            list2 = list2.next;
        }
    }
    
    // Adaugă restul
    while (list1 != null) {
        if (current.data != list1.data) {
            current.next = list1;
            current = current.next;
        }
        list1 = list1.next;
    }
    
    while (list2 != null) {
        if (current.data != list2.data) {
            current.next = list2;
            current = current.next;
        }
        list2 = list2.next;
    }
    
    current.next = null;
    
    Node merged = dummy.next;
    // Garbage collector eliberează automat;
    
    return merged;
}
```

## 🎯 Concepte Cheie

1. **Comparare elemente**: Compară elemente din ambele liste
2. **Pointer management**: Menține pointerii corecți pentru ambele liste
3. **Dummy node**: Simplifică logica de început
4. **O(n+m) timp**: Eficient pentru liste sortate

## 📝 Exemple Practice

```java
// Verifică dacă două liste sortate sunt identice
public static int liste_identice(Node list1, Node list2) {
    while (list1 != null && list2 != null) {
        if (list1.data != list2.data) {
            return 0;
        }
        list1 = list1.next;
        list2 = list2.next;
    }
    
    // Ambele trebuie să fie null
    return (list1 == null && list2 == null);
}

// Găsește intersecția a două liste sortate
Node intersectie_liste_sortate(Node list1, Node list2) {
    Node dummy = creare_nod(0);
    Node current = dummy;
    
    while (list1 != null && list2 != null) {
        if (list1.data == list2.data) {
            current.next = creare_nod(list1.data);
            current = current.next;
            list1 = list1.next;
            list2 = list2.next;
        } else if (list1.data < list2.data) {
            list1 = list1.next;
        } else {
            list2 = list2.next;
        }
    }
    
    Node intersection = dummy.next;
    // Garbage collector eliberează automat;
    
    return intersection;
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Two Pointers - Nth from End (Day 38)
- Concepte următoare: Linked List - Probleme Complexe (Day 40)

## 💻 Probleme LeetCode

- [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/)
- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)
- [Intersection of Two Linked Lists](https://leetcode.com/problems/intersection-of-two-linked-lists/)
