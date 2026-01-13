# Probleme LeetCode - Day 194: Probleme Interviu - Microsoft Style

## 🎯 Problema Recomandată: Reverse Linked List (LeetCode 206)

### 📖 Descrierea Problemei
Inversează o listă simplu înlănțuită (problemă frecventă la Microsoft).

**Exemplu:**
- Input: `head = [1,2,3,4,5]`
- Output: `[5,4,3,2,1]`

### 🌍 Paralele cu Viața Reală

**Analogia: Răsturnare lanț de persoane**

Ai un lanț de persoane și vrei să-l răsturnezi (schimbi ordinea).

**Cum ai rezolva problema reală:**
1. **Iterativ**:
   - `prev = NULL`, `curr = head`
   - Cât timp `curr != NULL`:
     - `next = curr->next`
     - `curr->next = prev`
     - `prev = curr`, `curr = next`
   - Returnează `prev`

**Exemplu concret:**
- Lista: 1 → 2 → 3 → 4 → 5
- Pas 1: prev=NULL, curr=1 → next=2, 1→next=NULL, prev=1, curr=2
- Pas 2: prev=1, curr=2 → next=3, 2→next=1, prev=2, curr=3
- Continuă până la prev=5 (noua rădăcină)

### 💡 Hinturi pentru Cod

1. **Folosește Iterativ**:
   - `prev = NULL`, `curr = head`
   - Cât timp `curr != NULL`:
     - `next = curr->next`
     - `curr->next = prev`
     - `prev = curr`, `curr = next`
   - Returnează `prev`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Add Two Numbers (LeetCode 2)

### 📖 Descrierea Problemei
Adună două numere reprezentate ca liste înlănțuite.

**Exemplu:**
- Input: `l1 = [2,4,3]`, `l2 = [5,6,4]`
- Output: `[7,0,8]` (342 + 465 = 807)

### 🌍 Paralele cu Viața Reală

**Analogia: Adunare numere reprezentate ca liste**

Similar cu adunarea manuală, dar pentru liste înlănțuite.

**Cum ai rezolva problema reală:**
1. Parcurge ambele liste simultan
2. Adună cifrele și gestionează carry-ul

### 💡 Hinturi pentru Cod

1. **Folosește Parcurgere Simultană**:
   - `carry = 0`, `dummy = new Node(0)`, `curr = dummy`
   - Cât timp `l1 != NULL || l2 != NULL || carry != 0`:
     - `sum = carry + (l1 ? l1->val : 0) + (l2 ? l2->val : 0)`
     - `curr->next = new Node(sum % 10)`
     - `carry = sum / 10`
     - `curr = curr->next`, `l1 = l1 ? l1->next : NULL`, `l2 = l2 ? l2->next : NULL`
   - Returnează `dummy->next`

**Complexitate:** O(max(m,n)) timp, O(max(m,n)) spațiu
