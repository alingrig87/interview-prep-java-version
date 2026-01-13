# Probleme LeetCode - Day 178: Backtracking - Combinations

## 🎯 Problema Recomandată: Combinations (LeetCode 77)

### 📖 Descrierea Problemei
Generează toate combinațiile de k elemente din n elemente folosind backtracking.

**Exemplu:**
- Input: `n = 4`, `k = 2`
- Output: `[[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Selectare k persoane dintr-un grup de n**

Ai un grup de n persoane și vrei să selectezi k persoane (ordinea nu contează, deci combinații, nu permutări).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Pentru fiecare poziție, alege un element disponibil (doar elemente mai mari decât ultimul ales pentru a evita duplicatele)
   - Adaugă-l la combinația curentă
   - Continuă recursiv pentru următoarea poziție
   - Când ai k elemente, ai o combinație completă
   - La revenire, elimină elementul (backtrack) și încearcă următorul

**Exemplu concret:**
- n = 4, k = 2
- Combinație 1: [1, 2] (alege 1, apoi 2)
- Combinație 2: [1, 3] (alege 1, apoi 3)
- Combinație 3: [1, 4] (alege 1, apoi 4)
- Combinație 4: [2, 3] (alege 2, apoi 3)
- Continuă...

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper `backtrack(n, k, start, current, result)`:
     - Base case: dacă `len(current) == k`, adaugă `current` la `result`
     - Pentru `i` de la `start` la n:
       - Adaugă `i` la `current`
       - Apelează recursiv `backtrack(n, k, i+1, current, result)`
       - Elimină `i` din `current` (backtrack)

**Complexitate:** O(C(n,k) * k) timp, O(k) spațiu

---

## 🎯 Problema Suplimentară: Combination Sum (LeetCode 39)

### 📖 Descrierea Problemei
Găsește toate combinațiile de numere care sumă la target (același număr poate fi folosit de mai multe ori).

**Exemplu:**
- Input: `candidates = [2,3,6,7]`, `target = 7`
- Output: `[[2,2,3],[7]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire combinații de monede pentru o sumă**

Similar cu Combinations, dar poți folosi același număr de mai multe ori și suma trebuie să fie exact target.

**Cum ai rezolva problema reală:**
1. Similar cu Combinations, dar:
   - Poți folosi același număr de mai multe ori (start rămâne i, nu i+1)
   - Dacă suma > target, oprește (pruning)
   - Dacă suma == target, adaugă combinația

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking cu Repetări**:
   - Similar cu Combinations, dar `start` rămâne `i` (nu `i+1`)
   - Verifică suma la fiecare pas

**Complexitate:** O(2^target) timp în cel mai rău caz, O(target) spațiu
