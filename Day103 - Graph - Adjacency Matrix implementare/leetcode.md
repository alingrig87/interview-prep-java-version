# Probleme LeetCode - Day 103: Graph - Adjacency Matrix Implementare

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
   - Parcurgi toate nodurile conectate (direct sau indirect)
   - Numărul de componente = numărul de provincii

**Exemplu concret:**
- Matrix: [[1,1,0],[1,1,0],[0,0,1]]
- Oraș 0: conectat cu 1 → componentă {0,1}
- Oraș 2: nu este conectat → componentă {2}
- Total: 2 provincii

### 💡 Hinturi pentru Cod

1. **Folosește DFS sau BFS**:
   - `visited[]`: array pentru noduri vizitate
   - Pentru fiecare nod nevizitat:
     - Incrementează contorul de componente
     - Apelează DFS/BFS pentru a marca toate nodurile din componentă

**Complexitate:** O(n²) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Find the Celebrity (LeetCode 277)

### 📖 Descrierea Problemei
Găsește celebritatea într-un grup: toată lumea o cunoaște, dar ea nu cunoaște pe nimeni.

**Exemplu:**
- Input: `n = 3`, `knows(0,1) = true`, `knows(1,0) = false`, etc.
- Output: `1` (persoana 1 este celebritatea)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire celebritate într-un grup**

Ai un grup de persoane și relații de cunoaștere. Vrei să găsești persoana pe care toți o cunosc, dar care nu cunoaște pe nimeni.

**Cum ai rezolva problema reală:**
1. Similar cu Find the Town Judge, dar folosești funcția `knows(a, b)`
2. Găsește candidatul potențial (persoana care nu cunoaște pe nimeni)
3. Verifică dacă toată lumea cunoaște candidatul

### 💡 Hinturi pentru Cod

1. **Folosește Two Passes**:
   - Primul pass: găsește candidatul (persoana care nu cunoaște pe nimeni)
   - Al doilea pass: verifică dacă toată lumea cunoaște candidatul

**Complexitate:** O(n) timp, O(1) spațiu
