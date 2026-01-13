# Probleme LeetCode - Day 118: Graph - Path Problems

## 🎯 Problema Recomandată: All Paths From Source to Target (LeetCode 797)

### 📖 Descrierea Problemei
Găsește toate căile de la nodul sursă la nodul țintă într-un graph direcționat aciclic (DAG).

**Exemplu:**
- Input: `graph = [[1,2],[3],[3],[]]`
- Output: `[[0,1,3],[0,2,3]]` (toate căile de la 0 la 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire toate rutele între două orașe**

Ai o hartă cu orașe și drumuri (graph) și vrei să găsești toate rutele posibile de la un oraș la altul.

**Cum ai rezolva problema reală:**
1. Ai graph-ul reprezentat ca adjacency list: `graph[i]` = lista de noduri accesibile din nodul i
2. Folosești DFS (backtracking) pentru a explora toate căile:
   - Începi de la nodul sursă
   - Pentru fiecare vecin, adaugi-l la cale și continui recursiv
   - Când ajungi la nodul țintă, salvezi calea
   - La revenire, elimini nodul din cale (backtrack)

**Exemplu concret:**
- Graph: 0 → [1, 2], 1 → [3], 2 → [3], 3 → []
- Căi de la 0 la 3:
  - 0 → 1 → 3
  - 0 → 2 → 3

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Backtracking**:
   - Funcție helper `dfs(node, target, path, result)`:
     - Adaugă `node` la `path`
     - Dacă `node == target`, adaugă `path` la `result`
     - Altfel, pentru fiecare vecin, apelează recursiv `dfs`
     - Elimină `node` din `path` (backtrack)

**Complexitate:** O(2^n * n) timp în cel mai rău caz, O(n) spațiu

---

## 🎯 Problema Suplimentară: Find if Path Exists in Graph (LeetCode 1971)

### 📖 Descrierea Problemei
Verifică dacă există o cale între două noduri într-un graph neorientat.

**Exemplu:**
- Input: `n = 3`, `edges = [[0,1],[1,2],[2,0]]`, `start = 0`, `end = 2`
- Output: `true` (există cale de la 0 la 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă există drum între două orașe**

Ai o hartă cu orașe și drumuri și vrei să verifici dacă există un drum între două orașe.

**Cum ai rezolva problema reală:**
1. Folosești DFS sau BFS pentru a explora graph-ul de la nodul start
2. Dacă ajungi la nodul end, există cale
3. Dacă ai explorat tot graph-ul fără să ajungi la end, nu există cale

### 💡 Hinturi pentru Cod

1. **Folosește DFS sau BFS**:
   - `visited[]`: set pentru noduri vizitate
   - `dfs(node, end)` sau `bfs(start, end)`:
     - Dacă `node == end`, returnează `true`
     - Marchează nodul ca vizitat
     - Explorează vecinii nevizitați
     - Returnează `false` dacă nu găsește cale

**Complexitate:** O(n + m) timp, O(n) spațiu
