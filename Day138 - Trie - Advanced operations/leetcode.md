# Probleme LeetCode - Day 138: Trie - Advanced Operations

## 🎯 Problema Recomandată: Word Search II (LeetCode 212)

### 📖 Descrierea Problemei
Găsește toate cuvintele dintr-un dicționar care apar într-o matrice (folosind Trie optimizat).

**Exemplu:**
- Input: `board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]]`, `words = ["oath","pea","eat","rain"]`
- Output: `["eat","oath"]` (cuvintele găsite)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cuvinte într-un puzzle de cuvinte optimizat**

Ai un puzzle de cuvinte și un dicționar mare. Vrei să găsești eficient toate cuvintele din dicționar care apar în puzzle.

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate cuvintele (optimizează căutarea)
2. Folosești DFS pe matrice cu optimizări:
   - Dacă prefixul curent nu există în Trie, oprești căutarea (pruning)
   - Marchezi cuvintele găsite pentru a evita duplicatele
   - Elimini cuvintele găsite din Trie pentru a evita căutări duplicate

**Exemplu concret:**
- Trie: construiește cu toate cuvintele
- DFS: începe de la 'o', verifică în Trie → 'o' există → continuă
- Dacă 'o' nu ar exista în Trie, ai opri imediat (optimizare)

### 💡 Hinturi pentru Cod

1. **Folosește Trie + DFS cu Optimizări**:
   - Construiește Trie cu words
   - DFS cu pruning: dacă prefixul nu există în Trie, oprește
   - Marchează cuvintele găsite și elimină-le din Trie (pentru a evita duplicatele)

**Complexitate:** O(m*n*4^L) timp, O(n*m) spațiu

---

## 🎯 Problema Suplimentară: Concatenated Words (LeetCode 472)

### 📖 Descrierea Problemei
Găsește toate cuvintele care pot fi formate concatenând alte cuvinte din dicționar (folosind Trie).

**Exemplu:**
- Input: `words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]`
- Output: `["catsdogcats","dogcatsdog","ratcatdogcat"]` (cuvinte concatenate)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cuvinte compuse**

Ai un dicționar și vrei să găsești cuvintele care sunt formate din alte cuvinte din dicționar.

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate cuvintele
2. Pentru fiecare cuvânt, verifici dacă poate fi împărțit în subcuvinte valide:
   - Folosești DFS pentru a găsi toate modurile de a împărți cuvântul
   - Verifici dacă fiecare subcuvânt există în Trie

### 💡 Hinturi pentru Cod

1. **Folosește Trie + DFS**:
   - Construiește Trie
   - Pentru fiecare cuvânt, verifici dacă poate fi împărțit recursiv în subcuvinte valide

**Complexitate:** O(n*m²) timp, O(n*m) spațiu
