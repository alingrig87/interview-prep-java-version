# Probleme LeetCode - Day 177: Backtracking - Permutations

## 🎯 Problema Recomandată: Permutations (LeetCode 46)

### 📖 Descrierea Problemei
Generează toate permutările unui array folosind backtracking.

**Exemplu:**
- Input: `nums = [1,2,3]`
- Output: `[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare toate aranjamentele de persoane**

Ai un grup de persoane și vrei să generezi toate modurile posibile de a le aranja într-un rând.

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Pentru fiecare poziție, alege un element disponibil
   - Adaugă-l la permutarea curentă
   - Marchează-l ca folosit
   - Continuă recursiv pentru următoarea poziție
   - La revenire, demarchează elementul (backtrack) și încearcă următorul

**Exemplu concret:**
- nums = [1, 2, 3]
- Permutare 1: [1, 2, 3] (alege 1, apoi 2, apoi 3)
- Permutare 2: [1, 3, 2] (alege 1, apoi 3, apoi 2)
- Continuă pentru toate permutările...

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper `backtrack(nums, current, used, result)`:
     - Base case: dacă `len(current) == len(nums)`, adaugă `current` la `result`
     - Pentru fiecare element disponibil:
       - Dacă nu este folosit, adaugă-l la `current`, marchează-l ca folosit
       - Apelează recursiv
       - Elimină din `current` și demarchează (backtrack)

**Complexitate:** O(n! * n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Permutations II (LeetCode 47)

### 📖 Descrierea Problemei
Generează toate permutările unui array cu duplicate (fără duplicate în rezultat).

**Exemplu:**
- Input: `nums = [1,1,2]`
- Output: `[[1,1,2],[1,2,1],[2,1,1]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare permutări cu elemente duplicate**

Similar cu Permutations, dar ai elemente duplicate și vrei să eviți permutările duplicate.

**Cum ai rezolva problema reală:**
1. Similar cu Permutations, dar:
   - Sortează array-ul
   - Dacă elementul este duplicat și elementul anterior nu este folosit, sari peste (evită duplicatele)

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking cu Evitare Duplicate**:
   - Sortează nums
   - Dacă `nums[i] == nums[i-1]` și `!used[i-1]`, sari peste

**Complexitate:** O(n! * n) timp, O(n) spațiu
