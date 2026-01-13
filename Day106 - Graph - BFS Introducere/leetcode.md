# Probleme LeetCode - Day 106: Graph - BFS Introducere

## 🎯 Problema Recomandată: Rotting Oranges (LeetCode 994)

### 📖 Descrierea Problemei
Calculează timpul minim pentru ca toate portocalele să putrezească (BFS pe grid).

**Exemplu:**
- Input: `grid = [[2,1,1],[1,1,0],[0,1,1]]` (2=putred, 1=fresh, 0=gol)
- Output: `4` (4 minute pentru ca toate să putrezească)

### 🌍 Paralele cu Viața Reală

**Analogia: Răspândire putrezire portocale**

Ai o grămadă de portocale, unele putrede și unele proaspete. Portocalele putrede infectează portocalele proaspete adiacente în fiecare minut. Vrei să știi cât timp durează până toate portocalele putrezesc.

**Cum ai rezolva problema reală:**
1. Folosești BFS pentru a simula răspândirea:
   - Începi cu toate portocalele putrede (nivel 0) în coadă
   - În fiecare minut (nivel), portocalele putrede infectează cele proaspete adiacente (nivel +1)
   - Continuă până când nu mai sunt portocale proaspete
2. Dacă rămân portocale proaspete, returnează -1

**Exemplu concret:**
- Grid: 2 1 1
        1 1 0
        0 1 1
- Minut 0: portocale putrede la (0,0)
- Minut 1: infectează (0,1) și (1,0)
- Minut 2: infectează (0,2), (1,1), (2,1)
- Minut 3: infectează (1,2)
- Minut 4: infectează (2,2)
- Total: 4 minute

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - Găsește toate portocalele putrede și adaugă-le în coadă cu timp 0
   - BFS: pentru fiecare portocală putredă, infectează portocalele proaspete adiacente
   - Verifică dacă toate portocalele au putrezit

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: 01 Matrix (LeetCode 542)

### 📖 Descrierea Problemei
Găsește distanța de la fiecare celulă la cel mai apropiat 0 (BFS multi-source).

**Exemplu:**
- Input: `mat = [[0,0,0],[0,1,0],[0,0,0]]`
- Output: `[[0,0,0],[0,1,0],[0,0,0]]` (distanțele la cel mai apropiat 0)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire distanță la cel mai apropiat punct de referință**

Ai o hartă cu puncte de referință (0) și vrei să găsești distanța de la fiecare loc la cel mai apropiat punct de referință.

**Cum ai rezolva problema reală:**
1. Folosești BFS multi-source: începi cu toate 0-urile în coadă
2. BFS: pentru fiecare 0, actualizează distanțele vecinilor
3. Continuă până când toate celulele au fost procesate

### 💡 Hinturi pentru Cod

1. **Folosește BFS Multi-Source**:
   - Adaugă toate 0-urile în coadă cu distanță 0
   - BFS: pentru fiecare celulă, actualizează distanțele vecinilor

**Complexitate:** O(m*n) timp, O(m*n) spațiu
