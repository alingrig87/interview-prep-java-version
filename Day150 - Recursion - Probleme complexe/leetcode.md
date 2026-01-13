# Probleme LeetCode - Day 150: Recursion - Probleme Complexe

## 🎯 Problema Recomandată: Word Search (LeetCode 79)

### 📖 Descrierea Problemei
Verifică dacă un cuvânt apare într-o matrice folosind DFS recursiv cu backtracking.

**Exemplu:**
- Input: `board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]]`, `word = "ABCCED"`
- Output: `true` (cuvântul apare în matrice)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare cuvânt într-un puzzle de cuvinte**

Ai un puzzle de cuvinte (matrice) și vrei să verifici dacă un cuvânt apare, explorând toate căile posibile.

**Cum ai rezolva problema reală:**
1. Folosești DFS recursiv cu backtracking:
   - Pentru fiecare celulă, verifici dacă începe cuvântul
   - Explorezi recursiv vecinii (sus, jos, stânga, dreapta)
   - Marchează celula ca vizitată temporar, apoi o demarchezi (backtrack) pentru a permite alte căi
   - Dacă găsești întregul cuvânt, returnează true

**Exemplu concret:**
- Matrice: A B C E
           S F C S
           A D E E
- Cuvânt: "ABCCED"
- Începe de la (0,0): A → explorează vecinii → B → explorează vecinii → C → explorează vecinii → C → E → D → găsit!

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Backtracking**:
   - Funcție helper `dfs(board, word, index, row, col, visited)`:
     - Base case: dacă `index == len(word)`, returnează `true`
     - Dacă `board[row][col] != word[index]` sau celula este vizitată, returnează `false`
     - Marchează celula ca vizitată
     - Explorează vecinii recursiv
     - Demarchează celula (backtrack)
     - Returnează `false` dacă nu găsește

**Complexitate:** O(m*n*4^L) timp, O(L) spațiu, unde L = lungimea cuvântului

---

## 🎯 Problema Suplimentară: Sudoku Solver (LeetCode 37) - varianta simplificată

### 📖 Descrierea Problemei
Rezolvă un Sudoku folosind backtracking recursiv.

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

**Complexitate:** O(9^m) timp în cel mai rău caz, unde m = numărul de celule goale, O(1) spațiu
