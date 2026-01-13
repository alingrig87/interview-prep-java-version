# Probleme LeetCode - Day 172: Greedy - Activity Selection

## 🎯 Problema Recomandată: Non-overlapping Intervals (LeetCode 435)

### 📖 Descrierea Problemei
Găsește numărul minim de intervale de șters pentru a elimina toate suprapunerile (greedy).

**Exemplu:**
- Input: `intervals = [[1,2],[2,3],[3,4],[1,3]]`
- Output: `1` (șterge [1,3] pentru a elimina suprapunerea)

### 🌍 Paralele cu Viața Reală

**Analogia: Selectare activități care nu se suprapun**

Ai activități cu timpi de început și sfârșit și vrei să maximizezi numărul de activități care nu se suprapun.

**Cum ai rezolva problema reală:**
1. Strategie greedy: sortează intervalele după timpul de sfârșit
2. Alege activitățile care se termină cel mai devreme (lasă mai mult timp pentru altele)
3. Pentru fiecare interval, dacă se suprapune cu ultimul ales, șterge-l (sau nu-l alege)
4. Altfel, alege-l și actualizează ultimul timp de sfârșit

**Exemplu concret:**
- Intervale: [[1,2], [2,3], [3,4], [1,3]]
- Sortează după sfârșit: [[1,2], [2,3], [1,3], [3,4]]
- Alege [1,2]: end = 2
- [2,3]: start=2 >= end=2 → nu se suprapune → alege, end = 3
- [1,3]: start=1 < end=3 → se suprapune → șterge
- [3,4]: start=3 >= end=3 → nu se suprapune → alege, end = 4
- Rezultat: șterge 1 interval

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - Sortează intervalele după `end`
   - `end = intervals[0][1]`, `count = 0`
   - Pentru fiecare interval: dacă `start < end`, incrementează count (șterge intervalul)
   - Altfel, actualizează `end = interval[1]`
   - Returnează `count`

**Complexitate:** O(n log n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Meeting Rooms (LeetCode 252)

### 📖 Descrierea Problemei
Verifică dacă o persoană poate participa la toate întâlnirile (fără suprapuneri).

**Exemplu:**
- Input: `intervals = [[0,30],[5,10],[15,20]]`
- Output: `false` (se suprapun)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă poți participa la toate întâlnirile**

Similar cu Non-overlapping Intervals, dar verifici doar dacă există suprapuneri.

**Cum ai rezolva problema reală:**
1. Sortează intervalele după start
2. Verifică dacă `intervals[i][0] < intervals[i-1][1]` (suprapunere)

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - Sortează după start
   - Verifică suprapuneri consecutive

**Complexitate:** O(n log n) timp, O(1) spațiu
