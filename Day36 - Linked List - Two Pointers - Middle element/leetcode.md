# Probleme LeetCode - Day 36: Linked List - Two Pointers - Middle Element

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

## 🎯 Problema Suplimentară: Reorder List (LeetCode 143)

### 📖 Descrierea Problemei
Reordonează o listă: L0 → L1 → ... → Ln-1 → Ln devine L0 → Ln → L1 → Ln-1 → ...

**Exemplu:**
- Input: `head = [1,2,3,4]`
- Output: `[1,4,2,3]`

### 🌍 Paralele cu Viața Reală

**Analogia: Reorganizare rând alternând de la început și de la sfârșit**

Ai un rând de persoane și vrei să le reorganizezi alternând: prima, ultima, a doua, penultima, etc.

**Cum ai rezolva problema reală:**
1. Găsește mijlocul listei (folosind Two Pointers)
2. Inversează a doua jumătate
3. Interclasează prima jumătate cu a doua jumătate inversată

### 💡 Hinturi pentru Cod

1. **Folosește Three Steps**:
   - Găsește mijlocul (Two Pointers)
   - Inversează a doua jumătate
   - Interclasează cele două jumătăți

**Complexitate:** O(n) timp, O(1) spațiu
