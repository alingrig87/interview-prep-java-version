# Probleme LeetCode - Day 179: Backtracking - Subsets

## 🎯 Problema Recomandată: Subsets (LeetCode 78)

### 📖 Descrierea Problemei
Generează toate subset-urile unui array folosind backtracking.

**Exemplu:**
- Input: `nums = [1,2,3]`
- Output: `[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare toate combinațiile de produse**

Ai un magazin cu produse și vrei să generezi toate combinațiile posibile de produse (inclusiv setul gol și setul complet).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Pentru fiecare produs, ai două opțiuni: îl incluzi sau nu
   - Explorezi ambele opțiuni recursiv
   - Când ai procesat toate produsele, ai un subset complet
   - La revenire, "anulezi" decizia (backtrack) și explorezi cealaltă opțiune

**Exemplu concret:**
- Produse: [1, 2, 3]
- Subset 1: [] (nu incluzi nimic)
- Subset 2: [1] (incluzi doar 1)
- Subset 3: [1, 2] (incluzi 1 și 2)
- Continuă pentru toate combinațiile...

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper `backtrack(nums, index, current, result)`:
     - Base case: dacă `index == n`, adaugă `current` la `result`
     - Opțiunea 1: nu incluzi `nums[index]` → apelează recursiv `backtrack(nums, index+1, current, result)`
     - Opțiunea 2: incluzi `nums[index]` → adaugă la `current`, apelează recursiv, apoi elimină (backtrack)

**Complexitate:** O(2^n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Subsets II (LeetCode 90)

### 📖 Descrierea Problemei
Generează toate subset-urile unui array cu duplicate (fără duplicate în rezultat).

**Exemplu:**
- Input: `nums = [1,2,2]`
- Output: `[[],[1],[1,2],[1,2,2],[2],[2,2]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare subset-uri cu elemente duplicate**

Similar cu Subsets, dar ai elemente duplicate și vrei să eviți subset-urile duplicate.

**Cum ai rezolva problema reală:**
1. Similar cu Subsets, dar:
   - Sortează array-ul
   - Dacă elementul este duplicat și elementul anterior nu este inclus, sari peste (evită duplicatele)

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking cu Evitare Duplicate**:
   - Sortează nums
   - Dacă `nums[i] == nums[i-1]` și `i > start`, sari peste

**Complexitate:** O(2^n) timp, O(n) spațiu
