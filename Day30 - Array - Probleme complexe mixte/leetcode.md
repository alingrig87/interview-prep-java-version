# Probleme LeetCode - Day 30: Array - Probleme Complexe Mixte

## 🎯 Problema Recomandată: Merge Intervals (LeetCode 56)

### 📖 Descrierea Problemei
Fuzionează toate intervalele care se suprapun.

**Exemplu:**
- Input: `intervals = [[1,3],[2,6],[8,10],[15,18]]`
- Output: `[[1,6],[8,10],[15,18]]` ([1,3] și [2,6] se suprapun și sunt fuzionate)

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare programări care se suprapun**

Ai o listă de programări (intervale de timp) și vrei să fuzionezi programările care se suprapun într-una singură.

**Cum ai rezolva problema reală:**
1. Ai programări: [9:00-11:00], [10:00-12:00], [14:00-15:00], [16:00-17:00]
2. Sortează programările după ora de început
3. Pentru fiecare programare:
   - Dacă se suprapune cu programarea anterioară (început <= sfârșit anterior), fuzionează-le
   - Altfel, adaugă programarea anterioară la rezultat și continuă cu cea curentă
4. Rezultat: [9:00-12:00], [14:00-15:00], [16:00-17:00]

**Exemplu concret:**
- Intervale: [[1,3], [2,6], [8,10], [15,18]]
- Sortat: [[1,3], [2,6], [8,10], [15,18]]
- [1,3] și [2,6] se suprapun → fuzionează în [1,6]
- [1,6] și [8,10] nu se suprapun → păstrează ambele
- Rezultat: [[1,6], [8,10], [15,18]]

### 💡 Hinturi pentru Cod

1. **Sortează intervalele** după `start`
2. **Parcurge intervalele**:
   - Dacă intervalul curent se suprapune cu ultimul interval din rezultat (`start <= end`), actualizează `end`
   - Altfel, adaugă intervalul curent la rezultat

**Complexitate:** O(n log n) timp (sortare), O(n) spațiu

---

## 🎯 Problema Suplimentară: Insert Interval (LeetCode 57)

### 📖 Descrierea Problemei
Inserează un interval nou într-o listă de intervale sortate și non-suprapuse, fuzionând dacă este necesar.

**Exemplu:**
- Input: `intervals = [[1,3],[6,9]]`, `newInterval = [2,5]`
- Output: `[[1,5],[6,9]]` ([2,5] se suprapune cu [1,3] și sunt fuzionate)

### 🌍 Paralele cu Viața Reală

**Analogia: Adăugare programare nouă**

Ai o listă de programări și vrei să adaugi o programare nouă. Dacă se suprapune cu programări existente, fuzionează-le.

**Cum ai rezolva problema reală:**
1. Ai programări: [9:00-11:00], [14:00-15:00]
2. Adaugi programare: [10:00-12:00]
3. Parcurgi programările:
   - Adaugă programările care se termină înainte de noua programare
   - Fuzionează toate programările care se suprapun cu noua programare
   - Adaugă programările care încep după noua programare

### 💡 Hinturi pentru Cod

1. **Parcurge intervalele**:
   - Adaugă intervalele care se termină înainte de `newInterval.start`
   - Fuzionează toate intervalele care se suprapun cu `newInterval`
   - Adaugă intervalele care încep după `newInterval.end`

**Complexitate:** O(n) timp, O(n) spațiu
