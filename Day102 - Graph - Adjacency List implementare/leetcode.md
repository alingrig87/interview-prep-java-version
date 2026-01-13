# Probleme LeetCode - Day 102: Graph - Adjacency List Implementare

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

## 🎯 Problema Suplimentară: Course Schedule (LeetCode 207)

### 📖 Descrierea Problemei
Verifică dacă poți finaliza toate cursurile (detectare ciclu în graph direcționat).

**Exemplu:**
- Input: `numCourses = 2`, `prerequisites = [[1,0]]`
- Output: `true` (poți finaliza cursurile)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă poți finaliza toate cursurile**

Ai cursuri cu prerequisituri și vrei să verifici dacă poți finaliza toate cursurile (fără dependențe circulare).

**Cum ai rezolva problema reală:**
1. Construiește graph direcționat: curs → prerequisit
2. Verifică dacă există cicluri (folosind DFS cu colorare)
3. Dacă există ciclu, nu poți finaliza toate cursurile

### 💡 Hinturi pentru Cod

1. **Folosește DFS pentru Detectare Ciclu**:
   - Colorează nodurile: alb (nevizitat), gri (în procesare), negru (finalizat)
   - Dacă găsești un nod gri în timpul DFS, există ciclu

**Complexitate:** O(n + m) timp, O(n) spațiu
