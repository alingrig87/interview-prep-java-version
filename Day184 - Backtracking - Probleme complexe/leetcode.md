# Probleme LeetCode - Day 184: Backtracking - Probleme Complexe

## 🎯 Problema Recomandată: Palindrome Partitioning (LeetCode 131)

### 📖 Descrierea Problemei
Partitionează un string în toate subsecvențele palindromice posibile folosind backtracking.

**Exemplu:**
- Input: `s = "aab"`
- Output: `[["a","a","b"],["aa","b"]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Partitionare text în palindroame**

Ai un text și vrei să-l împărțești în subsecvențe palindromice (care se citesc la fel în ambele sensuri).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Pentru fiecare poziție, încearcă toate subsecvențele posibile care încep de acolo
   - Verifică dacă subsecvența este palindrom
   - Dacă este, adaug-o la partiția curentă și continuă recursiv
   - Când ai procesat tot string-ul, ai o partiție completă
   - La revenire, elimină subsecvența (backtrack)

**Exemplu concret:**
- s = "aab"
- Partiție 1: ["a", "a", "b"] (împarte în caractere individuale)
- Partiție 2: ["aa", "b"] (împarte "aa" ca palindrom, apoi "b")

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper `backtrack(s, start, current, result)`:
     - Base case: dacă `start == len(s)`, adaugă `current` la `result`
     - Pentru `i` de la `start` la `len(s)`:
       - Dacă `s[start..i]` este palindrom:
         - Adaugă la `current`
         - Apelează recursiv `backtrack(s, i+1, current, result)`
         - Elimină din `current` (backtrack)

**Complexitate:** O(2^n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Word Break II (LeetCode 140)

### 📖 Descrierea Problemei
Găsește toate modurile de a împărți un string în cuvinte dintr-un dicționar (backtracking).

**Exemplu:**
- Input: `s = "catsanddog"`, `wordDict = ["cat","cats","and","sand","dog"]`
- Output: `["cats and dog","cat sand dog"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire toate modurile de a împărți text în cuvinte**

Similar cu Word Break, dar vrei toate modurile posibile, nu doar să verifici dacă este posibil.

**Cum ai rezolva problema reală:**
1. Similar cu Palindrome Partitioning, dar verifici dacă subsecvența este în dicționar

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Similar cu Palindrome Partitioning, dar verifică în wordDict

**Complexitate:** O(2^n) timp, O(n) spațiu
