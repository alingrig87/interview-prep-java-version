# Probleme LeetCode - Day 33: Linked List - Ștergere și Căutare

## 🎯 Problema Recomandată: Remove Linked List Elements (LeetCode 203)

### 📖 Descrierea Problemei
Șterge toate nodurile cu o valoare dată dintr-o listă simplu înlănțuită.

**Exemplu:**
- Input: `head = [1,2,6,3,4,5,6]`, `val = 6`
- Output: `[1,2,3,4,5]` (toate nodurile cu valoarea 6 sunt șterse)

### 🌍 Paralele cu Viața Reală

**Analogia: Eliminare persoane cu anumită caracteristică din lanț**

Ai un lanț de persoane și vrei să elimini toate persoanele care au o anumită caracteristică (de exemplu, purtătorii de măști roșii).

**Cum ai rezolva problema reală:**
1. Ai lanțul: Persoana1 → Persoana2 (roșie) → Persoana3 → Persoana4 (roșie) → Persoana5
2. Parcurgi lanțul și pentru fiecare persoană:
   - Dacă următoarea persoană are caracteristica (roșie), o ștergi din lanț
   - Continuă până când ai parcurs tot lanțul
3. Atenție: poate prima persoană are caracteristica, deci trebuie să ștergi și de la început

**Exemplu concret:**
- Lista: 1 → 2 → 6 → 3 → 4 → 5 → 6, val = 6
- După ștergere: 1 → 2 → 3 → 4 → 5

### 💡 Hinturi pentru Cod

1. **Folosește un nod dummy** pentru a gestiona ștergerea de la început:
   - `dummy->next = head`
   - `curr = dummy`
   - Cât timp `curr->next != NULL`:
     - Dacă `curr->next->val == val`, `curr->next = curr->next->next`
     - Altfel, `curr = curr->next`
   - Returnează `dummy->next`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Remove Duplicates from Sorted List (LeetCode 83)

### 📖 Descrierea Problemei
Șterge duplicatele dintr-o listă sortată, păstrând doar o singură copie a fiecărui element.

**Exemplu:**
- Input: `head = [1,1,2,3,3]`
- Output: `[1,2,3]` (duplicatele sunt șterse)

### 🌍 Paralele cu Viața Reală

**Analogia: Eliminare persoane duplicate din lanț sortat**

Ai un lanț de persoane sortate după înălțime și vrei să elimini duplicatele (persoane cu aceeași înălțime).

**Cum ai rezolva problema reală:**
1. Parcurgi lanțul și pentru fiecare persoană:
   - Dacă următoarea persoană are aceeași înălțime, o ștergi
   - Continuă până când găsești o persoană cu înălțime diferită
2. Rezultat: lanț fără duplicate

### 💡 Hinturi pentru Cod

1. **Parcurge lista**:
   - `curr = head`
   - Cât timp `curr != NULL && curr->next != NULL`:
     - Dacă `curr->val == curr->next->val`, `curr->next = curr->next->next`
     - Altfel, `curr = curr->next`

**Complexitate:** O(n) timp, O(1) spațiu
