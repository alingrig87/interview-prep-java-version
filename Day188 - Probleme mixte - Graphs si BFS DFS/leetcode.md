# Probleme LeetCode - Day 188: Probleme Mixte - Graphs și BFS/DFS

## 🎯 Problema Recomandată: Number of Islands (LeetCode 200)

### 📖 Descrierea Problemei
Găsește numărul de insule într-o matrice 2D (combină Graphs și DFS).

**Exemplu:**
- Input: `grid = [["1","1","1","1","0"],["1","1","0","1","0"],["1","1","0","0","0"],["0","0","0","0","0"]]`
- Output: `1`

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare insule pe o hartă**

Ai o hartă cu apă (0) și pământ (1) și vrei să numeri câte insule există (zone de pământ conectate).

**Cum ai rezolva problema reală:**
1. Combină Graphs (reprezentare ca grid) cu DFS (explorare):
   - Parcurge matricea și pentru fiecare celulă de pământ (1) nevizitată:
     - Incrementează contorul de insule
     - Folosește DFS pentru a marca toate celulele conectate ca vizitate
   - Continuă până când ai parcurs toată matricea

**Exemplu concret:**
- Grid: 1 1 1 1 0
        1 1 0 1 0
        1 1 0 0 0
        0 0 0 0 0
- Celula (0,0): 1 → insulă nouă → DFS marchează toate celulele conectate
- Rezultat: 1 insulă

### 💡 Hinturi pentru Cod

1. **Combină Graphs și DFS**:
   - `visited[][]`: matrice pentru celule vizitate
   - Pentru fiecare celulă `grid[i][j] == '1'` nevizitată:
     - Incrementează contorul
     - Apelează `dfs(i, j)` pentru a marca toate celulele conectate
   - DFS: marchează celula ca vizitată, explorează vecinii (sus, jos, stânga, dreapta)

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: Rotting Oranges (LeetCode 994)

### 📖 Descrierea Problemei
Calculează timpul minim pentru ca toate portocalele să putrezească (combină Graphs și BFS).

**Exemplu:**
- Input: `grid = [[2,1,1],[1,1,0],[0,1,1]]`
- Output: `4`

### 🌍 Paralele cu Viața Reală

**Analogia: Răspândire putrezire portocale**

Combină Graphs (grid) cu BFS (nivel cu nivel).

**Cum ai rezolva problema reală:**
1. Similar cu Number of Islands, dar folosești BFS pentru a simula răspândirea

### 💡 Hinturi pentru Cod

1. **Combină Graphs și BFS**:
   - BFS cu queue pentru portocale putrede
   - Simulează răspândirea nivel cu nivel

**Complexitate:** O(m*n) timp, O(m*n) spațiu
