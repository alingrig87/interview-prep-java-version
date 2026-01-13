# Probleme LeetCode - Day 02: Parcurgere și Căutare Liniară

## 🎯 Problema Recomandată: Find the Index of the First Occurrence in a String (LeetCode 28)

### 📖 Descrierea Problemei
Găsește indexul primei apariții a unui substring într-un string. Dacă nu există, returnează -1.

**Exemplu:**
- Input: `haystack = "sadbutsad"`, `needle = "sad"`
- Output: `0` (prima apariție la index 0)
- Input: `haystack = "leetcode"`, `needle = "leeto"`
- Output: `-1` (nu există)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare cuvânt într-o carte**

Imaginează-ți că cauți un cuvânt specific într-o carte. Parcurgi pagina cu pagina, linie cu linie, și când găsești prima apariție a cuvântului, notezi pagina și poziția.

**Cum ai rezolva problema reală:**
1. Începi de la începutul textului
2. Pentru fiecare poziție posibilă, verifici dacă substring-ul începe acolo
3. Compari caracter cu caracter substring-ul cu porțiunea corespunzătoare din text
4. Dacă toate caracterele se potrivesc, ai găsit prima apariție
5. Dacă ajungi la sfârșit fără să găsești, returnezi -1

**Exemplu concret:**
- Cauți "sad" în "sadbutsad"
- La poziția 0: "s" == "s" ✓, "a" == "a" ✓, "d" == "d" ✓ → găsit la index 0!

### 💡 Hinturi pentru Cod

1. **Parcurge string-ul principal** de la 0 la `len(haystack) - len(needle)`
2. **Pentru fiecare poziție `i`**: verifici dacă substring-ul începe la `i`
3. **Compară caracter cu caracter**: `haystack[i+j]` cu `needle[j]` pentru j de la 0 la len(needle)-1
4. **Dacă toate caracterele se potrivesc**: returnează `i`
5. **Dacă ajungi la sfârșit**: returnează -1

**Complexitate:** O(n*m) timp în cel mai rău caz, unde n = len(haystack), m = len(needle)

---

## 🎯 Problema Suplimentară: Search Insert Position (LeetCode 35)

### 📖 Descrierea Problemei
Găsește indexul unde ar trebui inserat un element într-un array sortat. Dacă elementul există deja, returnează indexul său.

**Exemplu:**
- Input: `nums = [1,3,5,6]`, `target = 5`
- Output: `2` (elementul există la index 2)
- Input: `nums = [1,3,5,6]`, `target = 2`
- Output: `1` (ar trebui inserat la index 1)

### 🌍 Paralele cu Viața Reală

**Analogia: Inserare carte în bibliotecă sortată**

Ai o bibliotecă cu cărți sortate alfabetic. Vrei să adaugi o carte nouă. Cauți poziția corectă unde ar trebui plasată pentru a menține ordinea.

**Cum ai rezolva problema reală:**
1. Parcurgi cărțile de la început
2. Compari titlul cărții noi cu fiecare carte existentă
3. Când găsești o carte care vine după (alfabetic), ai găsit poziția
4. Dacă găsești exact aceeași carte, notezi poziția ei

### 💡 Hinturi pentru Cod

1. **Parcurge array-ul liniar** de la 0 la n-1
2. **Dacă `nums[i] >= target`**: returnează `i` (poziția de inserare sau găsire)
3. **Dacă ajungi la sfârșit**: returnează `n` (elementul ar trebui la final)

**Complexitate:** O(n) timp cu căutare liniară (mai târziu vei învăța binary search pentru O(log n))

