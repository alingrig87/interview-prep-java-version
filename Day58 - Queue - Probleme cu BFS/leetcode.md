# Probleme LeetCode - Day 58: Queue - Probleme cu BFS

## 🎯 Problema Recomandată: Word Ladder (LeetCode 127)

### 📖 Descrierea Problemei
Găsește lungimea celei mai scurte secvențe de transformări de la un cuvânt la altul, schimbând o literă la fiecare pas.

**Exemplu:**
- Input: `beginWord = "hit"`, `endWord = "cog"`, `wordList = ["hot","dot","dog","lot","log","cog"]`
- Output: `5` (hit → hot → dot → dog → cog)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire drum minim între două cuvinte**

Ai un dicționar de cuvinte și vrei să găsești cea mai scurtă secvență de transformări de la un cuvânt la altul, schimbând o singură literă la fiecare pas.

**Cum ai rezolva problema reală:**
1. Ai cuvinte: "hit", "hot", "dot", "dog", "cog"
2. Folosești BFS pentru a găsi drumul cel mai scurt:
   - Începi cu "hit" (nivel 0)
   - Găsești toate cuvintele care diferă cu o literă: "hot" (nivel 1)
   - Continuă până când ajungi la "cog"
3. Numărul de niveluri = lungimea secvenței

**Exemplu concret:**
- Nivel 0: "hit"
- Nivel 1: "hot" (diferă cu o literă)
- Nivel 2: "dot", "lot" (diferă cu o literă de "hot")
- Nivel 3: "dog", "log" (diferă cu o literă)
- Nivel 4: "cog" (diferă cu o literă de "dog")
- Lungime: 5 transformări

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - `queue`: coadă pentru cuvinte și nivelul lor
   - `visited`: set pentru cuvinte vizitate
   - `queue.enqueue((beginWord, 1))`
   - Cât timp `queue` nu este gol:
     - Dequeue cuvânt și nivel
     - Dacă cuvânt == endWord, returnează nivel
     - Găsește toate cuvintele care diferă cu o literă și nu sunt vizitate
     - Enqueue cuvintele găsite cu nivel+1

**Complexitate:** O(n*m) timp, unde n = număr cuvinte, m = lungime cuvânt, O(n) spațiu

---

## 🎯 Problema Suplimentară: Rotting Oranges (LeetCode 994)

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
   - Începi cu toate portocalele putrede (nivel 0)
   - În fiecare minut, portocalele putrede infectează cele proaspete adiacente (nivel +1)
   - Continuă până când nu mai sunt portocale proaspete
2. Dacă rămân portocale proaspete, returnează -1

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - Găsește toate portocalele putrede și adaugă-le în coadă cu timp 0
   - BFS: pentru fiecare portocală putredă, infectează portocalele proaspete adiacente
   - Verifică dacă toate portocalele au putrezit

**Complexitate:** O(m*n) timp, O(m*n) spațiu
