# Probleme LeetCode - Day 38: Linked List - Two Pointers - Nth from End

## 🎯 Problema Recomandată: Remove Nth Node From End of List (LeetCode 19)

### 📖 Descrierea Problemei
Șterge al n-lea nod de la sfârșitul unei liste simplu înlănțuite.

**Exemplu:**
- Input: `head = [1,2,3,4,5]`, `n = 2`
- Output: `[1,2,3,5]` (al doilea nod de la sfârșit, adică 4, este șters)

### 🌍 Paralele cu Viața Reală

**Analogia: Eliminare persoană de la o anumită poziție de la sfârșit**

Ai un rând de persoane și vrei să elimini persoana care este a n-a de la sfârșit. Nu vrei să numeri toate persoanele - folosești doi pointeri cu distanță fixă.

**Cum ai rezolva problema reală:**
1. Ai rândul: Persoana1 → Persoana2 → Persoana3 → Persoana4 → Persoana5
2. Vrei să ștergi a 2-a persoană de la sfârșit (Persoana4)
3. Strategie cu doi pointeri:
   - Pui primul pointer la început
   - Pui al doilea pointer la n pași în față
   - Mută ambele pointeri până când al doilea ajunge la sfârșit
   - Primul pointer indică acum persoana înainte de cea de șters
4. Șterge persoana următoare

**Exemplu concret:**
- Lista: 1 → 2 → 3 → 4 → 5, n = 2
- Fast: 1 → 2 → 3 → 4 → 5 (NULL)
- Slow: 1 → 2 → 3 (la 3 pași în urmă)
- Șterge nodul după slow (4)

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers cu distanță fixă**:
   - `fast = head`, `slow = head`
   - Mută `fast` cu n pași înainte
   - Apoi mută ambele pointeri până când `fast->next == NULL`
   - `slow->next` este nodul de șters
   - `slow->next = slow->next->next`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Intersection of Two Linked Lists (LeetCode 160)

### 📖 Descrierea Problemei
Găsește nodul de intersecție a două liste simplu înlănțuite.

**Exemplu:**
- Input: `listA = [4,1,8,4,5]`, `listB = [5,6,1,8,4,5]`
- Output: nodul cu valoarea 8 (punctul de intersecție)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire punct de întâlnire a două drumuri**

Ai două drumuri care se întâlnesc la un moment dat. Vrei să găsești exact punctul de intersecție.

**Cum ai rezolva problema reală:**
1. Ai două drumuri de lungimi diferite care se întâlnesc
2. Strategie: parcurge ambele drumuri simultan
3. Când unul ajunge la sfârșit, mută-l la începutul celuilalt drum
4. Când ambele ajung la sfârșit, se vor întâlni la punctul de intersecție

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `ptrA = headA`, `ptrB = headB`
   - Cât timp `ptrA != ptrB`:
     - `ptrA = ptrA ? ptrA->next : headB`
     - `ptrB = ptrB ? ptrB->next : headA`
   - Returnează `ptrA` (sau `ptrB`)

**Complexitate:** O(m+n) timp, O(1) spațiu
