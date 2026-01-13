# Probleme LeetCode - Day 116: Graph - Connected Components

## 🎯 Problema Recomandată: Number of Provinces (LeetCode 547)

### 📖 Descrierea Problemei
Găsește numărul de provincii (componente conexe) într-un graph neorientat.

**Exemplu:**
- Input: `isConnected = [[1,1,0],[1,1,0],[0,0,1]]`
- Output: `2` (2 provincii: {0,1} și {2})

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare grupuri de prieteni conectați**

Ai o rețea socială și vrei să numeri câte grupuri de prieteni există (prietenii sunt conectați direct sau indirect).

**Cum ai rezolva problema reală:**
1. Ai un graph reprezentat ca adjacency matrix: `isConnected[i][j] = 1` dacă orașul i este conectat cu orașul j
2. Folosești DFS sau BFS pentru a găsi componentele conexe:
   - Pentru fiecare nod nevizitat, începi o nouă componentă
   - Parcurgi toate nodurile conectate (direct sau indirect) folosind DFS/BFS
   - Numărul de componente = numărul de provincii

**Exemplu concret:**
- Matrix: [[1,1,0],[1,1,0],[0,0,1]]
- Oraș 0: conectat cu 1 → componentă {0,1}
- Oraș 2: nu este conectat → componentă {2}
- Total: 2 provincii

### 💡 Hinturi pentru Cod

1. **Folosește DFS sau BFS**:
   - `visited[]`: array pentru noduri vizitate
   - `count = 0`
   - Pentru fiecare nod `i` nevizitat:
     - Incrementează `count`
     - Apelează `dfs(i)` sau `bfs(i)` pentru a marca toate nodurile din componentă
   - Returnează `count`

**Complexitate:** O(n²) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Number of Connected Components in an Undirected Graph (LeetCode 323)

### 📖 Descrierea Problemei
Găsește numărul de componente conexe într-un graph neorientat (cu edges date).

**Exemplu:**
- Input: `n = 5`, `edges = [[0,1],[1,2],[3,4]]`
- Output: `2` (2 componente: {0,1,2} și {3,4})

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare grupuri izolate**

Similar cu problema anterioară, dar graph-ul este dat ca listă de muchii.

**Cum ai rezolva problema reală:**
1. Construiește adjacency list din edges
2. Folosești DFS/BFS pentru a găsi componentele conexe

### 💡 Hinturi pentru Cod

1. **Construiește Graph și Găsește Componente**:
   - Construiește adjacency list din edges
   - Folosește DFS/BFS pentru a găsi componentele conexe

**Complexitate:** O(n + m) timp, O(n + m) spațiu
