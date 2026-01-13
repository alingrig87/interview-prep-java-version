# Probleme LeetCode - Day 136: Trie - Word Search

## 🎯 Problema Recomandată: Word Search II (LeetCode 212)

### 📖 Descrierea Problemei
Găsește toate cuvintele dintr-un dicționar care apar într-o matrice (folosind Trie).

**Exemplu:**
- Input: `board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]]`, `words = ["oath","pea","eat","rain"]`
- Output: `["eat","oath"]` (cuvintele găsite)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cuvinte într-un puzzle de cuvinte**

Ai un puzzle de cuvinte (matrice) și un dicționar. Vrei să găsești toate cuvintele din dicționar care apar în puzzle.

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate cuvintele din dicționar
2. Folosești DFS pe matrice pentru a explora toate căile posibile:
   - Pentru fiecare celulă, începi o căutare
   - Explorezi vecinii (sus, jos, stânga, dreapta)
   - Pentru fiecare cale, verifici dacă formează un prefix valid în Trie
3. Dacă găsești un cuvânt complet (`isEnd=true`), îl adaugi la rezultat și îl marchezi ca găsit (pentru a evita duplicatele)

**Exemplu concret:**
- Matrice: o a a n
           e t a e
           i h k r
           i f l v
- Cuvinte: "oath", "pea", "eat", "rain"
- Trie: construiește cu toate cuvintele
- DFS: începe de la 'o', verifică în Trie → 'o' există → continuă cu 'a' → 'oa' există → continuă...

### 💡 Hinturi pentru Cod

1. **Folosește Trie + DFS**:
   - Construiește Trie cu words
   - DFS pe matrice: pentru fiecare celulă, explorează căile valide
   - Verifică dacă prefixul curent există în Trie
   - Dacă găsești cuvânt complet, adaugă-l la rezultat și marchează-l ca găsit

**Complexitate:** O(m*n*4^L) timp, unde L = lungimea medie a cuvintelor, O(n*m) spațiu

---

## 🎯 Problema Suplimentară: Word Search (LeetCode 79)

### 📖 Descrierea Problemei
Verifică dacă un cuvânt apare într-o matrice (fără Trie, doar DFS).

**Exemplu:**
- Input: `board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]]`, `word = "ABCCED"`
- Output: `true` (cuvântul apare în matrice)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un cuvânt apare într-un puzzle**

Similar cu problema anterioară, dar verifici doar un singur cuvânt.

**Cum ai rezolva problema reală:**
1. Folosești DFS pentru a explora toate căile posibile
2. Pentru fiecare celulă, verifici dacă începe cuvântul
3. Explorezi recursiv vecinii până găsești întregul cuvânt

### 💡 Hinturi pentru Cod

1. **Folosește DFS**:
   - Pentru fiecare celulă, dacă `board[i][j] == word[0]`, începe DFS
   - DFS: explorează vecinii, verifică dacă următorul caracter se potrivește
   - Marchează celula ca vizitată temporar, apoi o demarchezi (backtrack)

**Complexitate:** O(m*n*4^L) timp, O(L) spațiu
