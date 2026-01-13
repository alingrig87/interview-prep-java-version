# Probleme LeetCode - Day 18: Sliding Window - Substring Caractere Unice

## 🎯 Problema Recomandată: Longest Substring Without Repeating Characters (LeetCode 3)

### 📖 Descrierea Problemei
Găsește lungimea celui mai lung substring fără caractere repetate.

**Exemplu:**
- Input: `s = "abcabcbb"`
- Output: `3` (substring-ul "abc" are lungimea 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire secvență de cărți unice**

Ai o grămadă de cărți de joc și vrei să găsești cea mai lungă secvență de cărți consecutive fără să se repete nicio carte.

**Cum ai rezolva problema reală:**
1. Ai cărțile: [A, B, C, A, B, C, B, B]
2. Începi cu prima carte (A) și extinzi secvența: A → AB → ABC
3. Când ajungi la a doua A, ai o repetare
4. "Glisezi" fereastra: ștergi prima A și continui cu B, C, A...
5. Ții minte cea mai lungă secvență găsită

**Exemplu concret:**
- String: "abcabcbb"
- Secvența 1: "abc" (lungime 3) → când ajungi la 'a' repetat, glisezi
- Secvența 2: "bca" (lungime 3)
- Secvența 3: "abc" (lungime 3)
- Secvența 4: "cb" (lungime 2)
- Maxim: 3

### 💡 Hinturi pentru Cod

1. **Folosește Sliding Window cu Hash Set**:
   - `left = 0`, `right = 0`
   - `charSet` pentru a ține caracterele din fereastra curentă
   - Cât timp `right < n`:
     - Dacă `s[right]` nu este în set, adaugă-l și `right++`
     - Dacă `s[right]` este în set, șterge `s[left]` din set și `left++`
     - Actualizează `maxLen = max(maxLen, right - left)`

**Complexitate:** O(n) timp, O(min(n,m)) spațiu (m = dimensiunea alfabetului)

---

## 🎯 Problema Suplimentară: Minimum Window Substring (LeetCode 76) - varianta simplificată

### 📖 Descrierea Problemei
Găsește cel mai scurt substring care conține toate caracterele dintr-un pattern.

**Exemplu:**
- Input: `s = "ADOBECODEBANC"`, `t = "ABC"`
- Output: `"BANC"` (cel mai scurt substring care conține A, B, C)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire secvență minimă de cărți care conține toate cărțile necesare**

Ai o grămadă de cărți și ai nevoie de anumite cărți specifice. Vrei să găsești cea mai scurtă secvență consecutivă care conține toate cărțile necesare.

**Cum ai rezolva problema reală:**
1. Ai cărțile: [A, D, O, B, E, C, O, D, E, B, A, N, C]
2. Ai nevoie de: [A, B, C]
3. Extinzi fereastra până când ai toate cărțile necesare
4. Apoi "strângi" fereastra de la stânga până când nu mai ai toate cărțile
5. Ții minte cea mai scurtă fereastră validă

### 💡 Hinturi pentru Cod

1. **Folosește Sliding Window**:
   - `left = 0`, `right = 0`
   - Extinde fereastra (`right++`) până când ai toate caracterele din `t`
   - Apoi strânge fereastra (`left++`) până când nu mai ai toate caracterele
   - Ține minte cea mai scurtă fereastră validă

**Complexitate:** O(n) timp, O(m) spațiu (m = lungimea lui t)
