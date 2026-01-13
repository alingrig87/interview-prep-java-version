# Probleme LeetCode - Day 180: Backtracking - N-Queens

## 🎯 Problema Recomandată: N-Queens (LeetCode 51)

### 📖 Descrierea Problemei
Plasează n regine pe o tablă de șah n x n astfel încât să nu se atace (backtracking).

**Exemplu:**
- Input: `n = 4`
- Output: `[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Plasare regine pe tablă fără conflict**

Ai o tablă de șah și vrei să plasezi n regine astfel încât să nu se atace (nu pe aceeași linie, coloană sau diagonală).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Plasează regine pe fiecare linie, una câte una
   - Pentru fiecare linie, încearcă fiecare coloană
   - Verifică dacă poziția este validă (nu conflict cu reginele anterioare)
   - Dacă este validă, plasează regina și continuă recursiv
   - Dacă nu găsești soluție, backtrack (elimină regina și încearcă următoarea coloană)

**Exemplu concret:**
- n = 4
- Linia 0: plasează regina la coloana 1 → valid
- Linia 1: plasează regina la coloana 3 → valid
- Linia 2: nu găsești coloană validă → backtrack
- Linia 1: mută regina la coloana 4 → valid
- Continuă până găsești toate soluțiile...

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper `backtrack(board, row, n, result)`:
     - Base case: dacă `row == n`, adaugă `board` la `result`
     - Pentru fiecare coloană:
       - Dacă poziția (row, col) este validă (nu conflict):
         - Plasează regina
         - Apelează recursiv `backtrack(board, row+1, n, result)`
         - Elimină regina (backtrack)
   - Funcție `isValid(board, row, col, n)`: verifică conflict pe linie, coloană, diagonale

**Complexitate:** O(n!) timp în cel mai rău caz, O(n²) spațiu

---

## 🎯 Problema Suplimentară: N-Queens II (LeetCode 52)

### 📖 Descrierea Problemei
Numără numărul de soluții pentru N-Queens (nu returnează soluțiile).

**Exemplu:**
- Input: `n = 4`
- Output: `2` (2 soluții)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare soluții N-Queens**

Similar cu N-Queens, dar vrei doar numărul de soluții, nu soluțiile în sine.

**Cum ai rezolva problema reală:**
1. Similar cu N-Queens, dar numără soluțiile în loc să le salveze

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking cu Numărare**:
   - Similar cu N-Queens, dar incrementează un contor în loc să salveze soluțiile

**Complexitate:** O(n!) timp, O(n) spațiu
