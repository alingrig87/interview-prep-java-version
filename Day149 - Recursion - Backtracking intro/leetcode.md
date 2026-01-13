# Probleme LeetCode - Day 149: Recursion - Backtracking Intro

## 🎯 Problema Recomandată: Subsets (LeetCode 78)

### 📖 Descrierea Problemei
Generează toate subset-urile unui array folosind backtracking.

**Exemplu:**
- Input: `nums = [1,2,3]`
- Output: `[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]` (toate subset-urile)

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

## 🎯 Problema Suplimentară: Generate Parentheses (LeetCode 22)

### 📖 Descrierea Problemei
Generează toate combinațiile valide de n perechi de paranteze folosind backtracking.

**Exemplu:**
- Input: `n = 3`
- Output: `["((()))","(()())","(())()","()(())","()()()"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare toate modurile de a deschide și închide n perechi de uși**

Ai n perechi de uși și vrei să generezi toate modurile valide de a le deschide și închide (fiecare ușă deschisă trebuie închisă).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Poți adăuga '(' dacă numărul de '(' < n
   - Poți adăuga ')' dacă numărul de ')' < numărul de '('
   - Când ai n '(' și n ')', ai o combinație validă

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper `backtrack(current, open, close, n, result)`:
     - Base case: dacă `len(current) == 2*n`, adaugă la `result`
     - Dacă `open < n`, adaugă '(' și continuă recursiv
     - Dacă `close < open`, adaugă ')' și continuă recursiv

**Complexitate:** O(4^n / sqrt(n)) timp, O(n) spațiu
