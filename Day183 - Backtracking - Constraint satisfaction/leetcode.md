# Probleme LeetCode - Day 183: Backtracking - Constraint Satisfaction

## 🎯 Problema Recomandată: Sudoku Solver (LeetCode 37)

### 📖 Descrierea Problemei
Rezolvă un Sudoku folosind backtracking.

**Exemplu:**
- Input: `board = [["5","3",".",".","7",".",".",".","."],...]`
- Output: board rezolvat

### 🌍 Paralele cu Viața Reală

**Analogia: Rezolvare puzzle Sudoku**

Ai un puzzle Sudoku incomplet și vrei să-l rezolvi încercând toate posibilitățile.

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Găsești prima celulă goală
   - Încearcă toate numerele posibile (1-9)
   - Verifică dacă numărul este valid (nu apare în linie, coloană, sau box)
   - Dacă este valid, pune numărul și continuă recursiv
   - Dacă nu găsește soluție, backtrack (șterge numărul și încearcă următorul)

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție `solve(board)`:
     - Găsește prima celulă goală
     - Pentru fiecare număr 1-9:
       - Dacă numărul este valid, pune-l și continuă recursiv
       - Dacă `solve` returnează true, returnează true
       - Altfel, backtrack (șterge numărul)
     - Dacă nu găsește celulă goală, returnează true (Sudoku rezolvat)

**Complexitate:** O(9^m) timp, O(1) spațiu, unde m = numărul de celule goale

---

## 🎯 Problema Suplimentară: Valid Sudoku (LeetCode 36)

### 📖 Descrierea Problemei
Verifică dacă un Sudoku este valid (fără să-l rezolvi).

**Exemplu:**
- Input: `board = [["5","3",".",".","7",".",".",".","."],...]`
- Output: `true` (Sudoku valid)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare validitate Sudoku**

Similar cu Sudoku Solver, dar verifici doar dacă Sudoku-ul este valid, nu îl rezolvi.

**Cum ai rezolva problema reală:**
1. Verifică fiecare linie, coloană și box pentru duplicate
2. Nu folosești backtracking, doar validare

### 💡 Hinturi pentru Cod

1. **Folosește Validare Simplă**:
   - Verifică liniile, coloanele și box-urile pentru duplicate
   - Folosește hash sets pentru verificare rapidă

**Complexitate:** O(1) timp (81 de celule), O(1) spațiu
