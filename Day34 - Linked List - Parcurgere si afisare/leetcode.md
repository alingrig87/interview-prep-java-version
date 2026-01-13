# Probleme LeetCode - Day 34: Linked List - Parcurgere și Afișare

## 🎯 Problema Recomandată: Middle of the Linked List (LeetCode 876)

### 📖 Descrierea Problemei
Găsește nodul de la mijlocul unei liste simplu înlănțuite (dacă sunt două, returnează al doilea).

**Exemplu:**
- Input: `head = [1,2,3,4,5]`
- Output: `[3,4,5]` (nodul de la mijloc este 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire persoană de la mijloc într-un rând**

Ai un rând de persoane și vrei să găsești persoana de la mijloc. Nu vrei să numeri toate persoanele - folosești strategia "tort și iepure": unul merge cu viteză normală, altul cu dublă viteză.

**Cum ai rezolva problema reală:**
1. Ai rândul: Persoana1 → Persoana2 → Persoana3 → Persoana4 → Persoana5
2. Folosești doi "cursori":
   - Unul merge cu viteză normală (un pas)
   - Altul merge cu dublă viteză (doi pași)
3. Când cel rapid ajunge la sfârșit, cel lent este la mijloc
4. Rezultat: Persoana3 (la mijloc)

**Exemplu concret:**
- Lista: 1 → 2 → 3 → 4 → 5
- Slow: 1 → 2 → 3
- Fast: 1 → 3 → 5 (NULL)
- Mijloc: 3

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers (Tort și Iepure)**:
   - `slow = head`, `fast = head`
   - Cât timp `fast != NULL && fast->next != NULL`:
     - `slow = slow->next` (un pas)
     - `fast = fast->next->next` (doi pași)
   - Returnează `slow` (nodul de la mijloc)

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Linked List Cycle (LeetCode 141)

### 📖 Descrierea Problemei
Verifică dacă o listă simplu înlănțuită are un ciclu.

**Exemplu:**
- Input: `head = [3,2,0,-4]`, `pos = 1` (ultimul nod indică nodul de la index 1)
- Output: `true` (listă cu ciclu)

### 🌍 Paralele cu Viața Reală

**Analogia: Detectare buclă într-o cursă circulară**

Ai o cursă pe o pistă și vrei să verifici dacă există o buclă (pista circulară). Folosești strategia "tort și iepure": dacă există o buclă, cel rapid va ajunge din urmă pe cel lent.

**Cum ai rezolva problema reală:**
1. Ai doi alergători pe pistă:
   - Unul merge cu viteză normală
   - Altul merge cu dublă viteză
2. Dacă există o buclă, cel rapid va ajunge din urmă pe cel lent (va fi în același loc)
3. Dacă nu există buclă, cel rapid va ajunge la final primul

### 💡 Hinturi pentru Cod

1. **Folosește Floyd's Cycle Detection (Tort și Iepure)**:
   - `slow = head`, `fast = head`
   - Cât timp `fast != NULL && fast->next != NULL`:
     - `slow = slow->next`, `fast = fast->next->next`
     - Dacă `slow == fast`, returnează `true` (ciclu detectat)
   - Dacă iese din loop, returnează `false`

**Complexitate:** O(n) timp, O(1) spațiu
