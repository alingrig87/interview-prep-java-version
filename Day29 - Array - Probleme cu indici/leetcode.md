# Probleme LeetCode - Day 29: Array - Probleme cu Indici

## 🎯 Problema Recomandată: First Missing Positive (LeetCode 41)

### 📖 Descrierea Problemei
Găsește primul număr pozitiv lipsă dintr-un array nesortat.

**Exemplu:**
- Input: `nums = [3,4,-1,1]`
- Output: `2` (primul număr pozitiv lipsă)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire primul loc gol într-un hotel**

Ai un hotel cu camere numerotate de la 1 la n, dar unele camere sunt ocupate și altele libere. Vrei să găsești primul număr de cameră liberă (pozitivă).

**Cum ai rezolva problema reală:**
1. Ai camere: [3, 4, -1, 1] (cameră -1 nu există, ignoră)
2. Strategie: plasează fiecare număr pozitiv la poziția sa corectă (numărul x la indexul x-1)
3. Parcurge array-ul și verifică primul index unde `nums[i] != i + 1`
4. Acel index + 1 este primul număr pozitiv lipsă

**Exemplu concret:**
- Array: [3, 4, -1, 1]
- După plasare: [1, -1, 3, 4] (1 la index 0, 3 la index 2, 4 la index 3)
- Primul index unde `nums[i] != i + 1`: index 1 → număr lipsă = 2

### 💡 Hinturi pentru Cod

1. **Folosește Cyclic Sort logic**:
   - Pentru fiecare element `nums[i]`:
     - Dacă `nums[i]` este pozitiv și în intervalul [1, n], și `nums[i]` nu este la poziția corectă
     - Schimbă `nums[i]` cu `nums[nums[i] - 1]`
   - După sortare, găsește primul index unde `nums[i] != i + 1`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Find the Duplicate Number (LeetCode 287)

### 📖 Descrierea Problemei
Găsește numărul duplicat dintr-un array de n+1 elemente cu valori în [1, n].

**Exemplu:**
- Input: `nums = [1,3,4,2,2]`
- Output: `2` (numărul duplicat)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire student duplicat în clasă**

Ai o clasă cu n+1 studenți, dar locurile sunt numerotate de la 1 la n. Un student ocupă un loc deja ocupat (duplicat). Vrei să găsești numărul locului duplicat.

**Cum ai rezolva problema reală:**
1. Ai locuri ocupate: [1, 3, 4, 2, 2] (locul 2 este ocupat de două ori)
2. Metoda 1 - Hash Set: păstrează locurile văzute, primul duplicat găsit
3. Metoda 2 - Floyd's Cycle Detection: tratează array-ul ca un linked list cu ciclu

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Hash Set**:
   - Parcurge array-ul și verifică dacă elementul este deja în set
   - Dacă da, este duplicatul
2. **Metoda 2 - Floyd's Cycle** (mai eficient):
   - Tratează `nums[i]` ca pointer către următorul element
   - Găsește punctul de întâlnire al ciclului
   - Găsește începutul ciclului (duplicatul)

**Complexitate:** O(n) timp, O(1) spațiu cu Floyd's Cycle
