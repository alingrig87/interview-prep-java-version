# Probleme LeetCode - Day 191: Probleme Interviu - Google Style

## 🎯 Problema Recomandată: Merge Intervals (LeetCode 56)

### 📖 Descrierea Problemei
Fuzionează intervale suprapuse (problemă frecventă la Google).

**Exemplu:**
- Input: `intervals = [[1,3],[2,6],[8,10],[15,18]]`
- Output: `[[1,6],[8,10],[15,18]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare perioade de rezervare**

Ai perioade de rezervare care se suprapun și vrei să le fuzionezi într-un singur interval.

**Cum ai rezolva problema reală:**
1. Sortează intervalele după start
2. Parcurge intervalele și fuzionează cele suprapuse:
   - Dacă `intervals[i][0] <= merged[-1][1]`, fuzionează: `merged[-1][1] = max(merged[-1][1], intervals[i][1])`
   - Altfel, adaugă un interval nou

**Exemplu concret:**
- Intervale: [[1,3], [2,6], [8,10], [15,18]]
- Sortează: [[1,3], [2,6], [8,10], [15,18]]
- merged = [[1,3]]
- [2,6]: 2 <= 3 → fuzionează → merged = [[1,6]]
- [8,10]: 8 > 6 → adaugă → merged = [[1,6], [8,10]]
- [15,18]: 15 > 10 → adaugă → merged = [[1,6], [8,10], [15,18]]

### 💡 Hinturi pentru Cod

1. **Folosește Sortare și Fuzionare**:
   - Sortează intervalele după `start`
   - `merged = [intervals[0]]`
   - Pentru fiecare interval: dacă se suprapune, fuzionează; altfel, adaugă

**Complexitate:** O(n log n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Insert Interval (LeetCode 57)

### 📖 Descrierea Problemei
Inserează un interval nou într-o listă sortată de intervale (fuzionează dacă este necesar).

**Exemplu:**
- Input: `intervals = [[1,3],[6,9]]`, `newInterval = [2,5]`
- Output: `[[1,5],[6,9]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Inserare perioadă de rezervare**

Similar cu Merge Intervals, dar inserezi un interval nou.

**Cum ai rezolva problema reală:**
1. Similar cu Merge Intervals, dar inserezi intervalul nou în poziția corectă

### 💡 Hinturi pentru Cod

1. **Folosește Inserare și Fuzionare**:
   - Inserează intervalul nou în poziția corectă
   - Aplică Merge Intervals

**Complexitate:** O(n) timp, O(n) spațiu
