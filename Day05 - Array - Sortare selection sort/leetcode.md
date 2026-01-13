# Probleme LeetCode - Day 05: Sortare Selection Sort

## 🎯 Problema Recomandată: Sort Colors (LeetCode 75)

### 📖 Descrierea Problemei
Sortează un array care conține doar 0, 1 și 2 (roșu, alb, albastru) în ordine, fără să folosești funcții de sortare built-in.

**Exemplu:**
- Input: `nums = [2,0,2,1,1,0]`
- Output: `[0,0,1,1,2,2]`

### 🌍 Paralele cu Viața Reală

**Analogia: Sortare bile de culori**

Ai o cutie cu bile de trei culori: roșu (0), alb (1) și albastru (2). Vrei să le sortezi astfel încât toate bilele roșii să fie la început, apoi albe, apoi albastre.

**Cum ai rezolva problema reală:**
1. Parcurgi cutia și identifici fiecare culoare
2. Folosești Selection Sort: pentru fiecare poziție, cauți cea mai mică culoare rămasă
3. Schimbi bilele astfel încât să fie în ordinea corectă
4. Continuă până când toate sunt sortate

**Exemplu concret:**
- Cutia inițială: [albastru, roșu, albastru, alb, alb, roșu]
- După sortare: [roșu, roșu, alb, alb, albastru, albastru]

### 💡 Hinturi pentru Cod

1. **Folosește Selection Sort**:
   - Pentru fiecare poziție `i` de la 0 la n-1
   - Găsește indexul elementului minim din restul array-ului (de la i la n-1)
   - Schimbă elementul de la poziția `i` cu elementul minim găsit
2. **Sau folosește Counting Sort** (dacă ai învățat):
   - Numără câte 0, 1 și 2 există
   - Reconstruiește array-ul cu numărul corect de fiecare

**Complexitate:** O(n²) timp cu Selection Sort, O(n) cu Counting Sort

---

## 🎯 Problema Suplimentară: Third Maximum Number (LeetCode 414)

### 📖 Descrierea Problemei
Găsește al treilea număr maxim dintr-un array. Dacă nu există, returnează maximul.

**Exemplu:**
- Input: `nums = [3,2,1]`
- Output: `1` (al treilea maxim)
- Input: `nums = [2,2,3,1]`
- Output: `1` (al treilea maxim distinct)

### 🌍 Paralele cu Viața Reală

**Analogia: Clasament atleți**

Ai o listă de timpi la o cursă. Vrei să găsești timpul celui de-al treilea cel mai rapid atlet (medalia de bronz).

**Cum ai rezolva problema reală:**
1. Sortezi lista de timpi (sau folosești Selection Sort pentru a găsi maximele)
2. Găsești primul maxim (aur), apoi al doilea (argint), apoi al treilea (bronz)
3. Dacă nu există trei atleți distincți, returnezi cel mai bun timp

### 💡 Hinturi pentru Cod

1. **Folosește Selection Sort modificat**:
   - Găsește primul maxim, apoi al doilea, apoi al treilea
   - Ignoră duplicatele
2. **Sau folosește trei variabile**: `first`, `second`, `third`
   - Parcurge array-ul și actualizează aceste trei valori

**Complexitate:** O(n) timp cu trei variabile, O(n²) cu Selection Sort
