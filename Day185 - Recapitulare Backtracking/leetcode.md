# Probleme LeetCode - Day 185: Recapitulare Backtracking

## 🎯 Problema Recomandată: Combination Sum II (LeetCode 40)

### 📖 Descrierea Problemei
Găsește toate combinațiile de numere care sumă la target (fără duplicate, fiecare număr folosit o singură dată).

**Exemplu:**
- Input: `candidates = [10,1,2,7,6,1,5]`, `target = 8`
- Output: `[[1,1,6],[1,2,5],[1,7],[2,6]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire combinații de monede pentru o sumă (fără duplicate)**

Similar cu Combination Sum, dar fiecare număr poate fi folosit doar o dată și vrei să eviți combinațiile duplicate.

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Sortează candidates
   - Pentru fiecare număr, ai opțiunea de a-l include sau nu
   - Dacă suma > target, oprește (pruning)
   - Dacă suma == target, adaugă combinația
   - Evită duplicatele: dacă `candidates[i] == candidates[i-1]` și `i > start`, sari peste

**Exemplu concret:**
- candidates = [1,1,2,5,6,7,10], target = 8
- Combinație 1: [1, 1, 6] (suma = 8)
- Combinație 2: [1, 2, 5] (suma = 8)
- Combinație 3: [1, 7] (suma = 8)
- Combinație 4: [2, 6] (suma = 8)

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking cu Evitare Duplicate**:
   - Sortează candidates
   - Funcție helper `backtrack(candidates, target, start, current, result)`:
     - Base case: dacă `target == 0`, adaugă `current` la `result`
     - Dacă `target < 0`, returnează (pruning)
     - Pentru `i` de la `start` la `len(candidates)`:
       - Dacă `i > start && candidates[i] == candidates[i-1]`, sari peste (evită duplicatele)
       - Adaugă `candidates[i]` la `current`
       - Apelează recursiv `backtrack(candidates, target-candidates[i], i+1, current, result)`
       - Elimină `candidates[i]` din `current` (backtrack)

**Complexitate:** O(2^n) timp, O(target) spațiu

---

## 🎯 Problema Suplimentară: Permutations (LeetCode 46) - recap

### 📖 Descrierea Problemei
Generează toate permutările unui array folosind backtracking.

**Exemplu:**
- Input: `nums = [1,2,3]`
- Output: `[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare toate aranjamentele**

Recap: backtracking pentru permutări.

**Cum ai rezolva problema reală:**
1. Backtracking clasic: alege element, explorează, backtrack

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Template clasic de backtracking

**Complexitate:** O(n! * n) timp, O(n) spațiu
