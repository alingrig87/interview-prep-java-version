# Probleme LeetCode - Day 112: Graph - BFS Shortest Path Unweighted

## 🎯 Problema Recomandată: Shortest Path in Binary Matrix (LeetCode 1091)

### 📖 Descrierea Problemei
Găsește cea mai scurtă cale într-o matrice binară de la (0,0) la (n-1,n-1) (BFS pentru cale minimă).

**Exemplu:**
- Input: `grid = [[0,1],[1,0]]`
- Output: `2` (calea minimă are lungimea 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale minimă într-un labirint**

Ai un labirint (matrice binară) și vrei să găsești cea mai scurtă cale de la intrare la ieșire.

**Cum ai rezolva problema reală:**
1. BFS este ideal pentru găsirea căii minime în graph-uri neponderate (explorează nivel cu nivel)
2. DFS ar explora prea adânc înainte de a găsi calea minimă
3. Folosești BFS: începi de la (0,0), explorezi vecinii (8 direcții), continuă până ajungi la (n-1,n-1)

**Exemplu concret:**
- Grid: 0 1
        1 0
- BFS: (0,0) → nivel 1: (1,0), (0,1) → nivel 2: (1,1) → găsit!
- Lungime: 2

### 💡 Hinturi pentru Cod

1. **Folosește BFS pentru Cale Minimă**:
   - `queue`: coadă pentru (row, col, distanță)
   - `visited[][]`: matrice pentru celule vizitate
   - BFS: explorează vecinii (8 direcții) cu distanță +1
   - Când ajungi la (n-1, n-1), returnează distanța

**Complexitate:** O(n²) timp, O(n²) spațiu

---

## 🎯 Problema Suplimentară: Shortest Path to Get Food (LeetCode 1730)

### 📖 Descrierea Problemei
Găsește cea mai scurtă cale de la poziția ta la mâncare într-un grid (BFS).

**Exemplu:**
- Input: `grid = [["X","X","X","X","X","X"],["X","*","O","O","O","X"],["X","O","O","#","O","X"],["X","X","X","X","X","X"]]`
- Output: `3` (distanța minimă la mâncare)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale minimă la mâncare într-un labirint**

Ai un labirint și vrei să găsești cea mai scurtă cale de la poziția ta (*) la mâncare (#).

**Cum ai rezolva problema reală:**
1. Similar cu Shortest Path in Binary Matrix
2. BFS: începi de la poziția ta, explorezi vecinii (4 direcții), continuă până găsești mâncarea

### 💡 Hinturi pentru Cod

1. **Folosește BFS**:
   - Găsește poziția ta (*) și mâncarea (#)
   - BFS: explorează vecinii până găsești mâncarea

**Complexitate:** O(m*n) timp, O(m*n) spațiu
