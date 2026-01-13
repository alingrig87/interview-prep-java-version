# Probleme LeetCode - Day 105: Graph - DFS Implementare

## 🎯 Problema Recomandată: Clone Graph (LeetCode 133)

### 📖 Descrierea Problemei
Clonează un graph neorientat (creează o copie completă).

**Exemplu:**
- Input: `adjList = [[2,4],[1,3],[2,4],[1,3]]`
- Output: o copie nouă a graph-ului

### 🌍 Paralele cu Viața Reală

**Analogia: Copiere rețea de prieteni**

Ai o rețea de prieteni (graph) și vrei să creezi o copie completă a rețelei.

**Cum ai rezolva problema reală:**
1. Folosești DFS pentru a parcurge graph-ul original
2. Pentru fiecare nod, creezi un nod nou și îl păstrezi într-un hash map (original → copie)
3. Când găsești un nod deja clonat, folosești copia din hash map
4. Construiește legăturile între nodurile clonate

**Exemplu concret:**
- Graph: 1 → [2, 4], 2 → [1, 3], 3 → [2, 4], 4 → [1, 3]
- Clonează: creează noduri noi 1', 2', 3', 4' cu aceleași legături

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Hash Map**:
   - `map`: hash map pentru mapare nod original → nod clonat
   - Funcție `cloneNode(node)`:
     - Dacă nodul este deja clonat, returnează copia din map
     - Altfel, creează nod nou, adaugă-l în map
     - Clonează recursiv toți vecinii
     - Returnează nodul clonat

**Complexitate:** O(n + m) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Keys and Rooms (LeetCode 841)

### 📖 Descrierea Problemei
Verifică dacă poți vizita toate camerele folosind cheile disponibile.

**Exemplu:**
- Input: `rooms = [[1],[2],[3],[]]`
- Output: `true` (poți vizita toate camerele: 0 → 1 → 2 → 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Explorare casă cu chei**

Ai o casă cu camere și chei. Începi în camera 0 și vrei să verifici dacă poți accesa toate camerele.

**Cum ai rezolva problema reală:**
1. Folosești DFS pentru a explora camerele accesibile
2. Începi din camera 0
3. Pentru fiecare cameră vizitată, colectezi cheile și explorezi camerele deschise
4. Verifici dacă toate camerele au fost vizitate

### 💡 Hinturi pentru Cod

1. **Folosește DFS**:
   - `visited[]`: set pentru camere vizitate
   - `dfs(room)`: marchează camera ca vizitată, explorează camerele accesibile prin chei
   - Verifică dacă `visited.size() == rooms.size()`

**Complexitate:** O(n + m) timp, O(n) spațiu
