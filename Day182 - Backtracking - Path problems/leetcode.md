# Probleme LeetCode - Day 182: Backtracking - Path Problems

## 🎯 Problema Recomandată: Word Search (LeetCode 79)

### 📖 Descrierea Problemei
Verifică dacă un cuvânt apare într-o matrice folosind DFS cu backtracking.

**Exemplu:**
- Input: `board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]]`, `word = "ABCCED"`
- Output: `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare cuvânt într-un puzzle**

Ai un puzzle de cuvinte și vrei să verifici dacă un cuvânt apare, explorând toate căile posibile.

**Cum ai rezolva problema reală:**
1. Folosești DFS cu backtracking:
   - Pentru fiecare celulă, verifici dacă începe cuvântul
   - Explorezi recursiv vecinii (sus, jos, stânga, dreapta)
   - Marchează celula ca vizitată temporar, apoi o demarchezi (backtrack)

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Backtracking**:
   - Funcție helper `dfs(board, word, index, row, col, visited)`:
     - Base case: dacă `index == len(word)`, returnează true
     - Dacă celula este invalidă sau vizitată sau nu se potrivește, returnează false
     - Marchează celula ca vizitată
     - Explorează vecinii recursiv
     - Demarchează celula (backtrack)

**Complexitate:** O(m*n*4^L) timp, O(L) spațiu

---

## 🎯 Problema Suplimentară: Word Search II (LeetCode 212)

### 📖 Descrierea Problemei
Găsește toate cuvintele dintr-un dicționar care apar într-o matrice (folosind Trie + backtracking).

**Exemplu:**
- Input: `board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]]`, `words = ["oath","pea","eat","rain"]`
- Output: `["eat","oath"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire multiple cuvinte într-un puzzle**

Similar cu Word Search, dar cauți multiple cuvinte simultan (folosești Trie pentru optimizare).

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate cuvintele
2. Folosești DFS cu backtracking, dar verifici în Trie dacă prefixul există (pruning)

### 💡 Hinturi pentru Cod

1. **Folosește Trie + Backtracking**:
   - Construiește Trie cu words
   - DFS: dacă prefixul nu există în Trie, oprește (pruning)

**Complexitate:** O(m*n*4^L) timp, O(n*m) spațiu
