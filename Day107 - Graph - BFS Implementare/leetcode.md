# Probleme LeetCode - Day 107: Graph - BFS Implementare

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

## 🎯 Problema Suplimentară: Open the Lock (LeetCode 752)

### 📖 Descrierea Problemei
Găsește numărul minim de rotații pentru a deschide un lacăt cu 4 cifre (BFS).

**Exemplu:**
- Input: `deadends = ["0201","0101","0102","1212","2002"]`, `target = "0202"`
- Output: `6` (numărul minim de rotații)

### 🌍 Paralele cu Viața Reală

**Analogia: Deschidere lacăt cu cifre**

Ai un lacăt cu 4 cifre și vrei să-l deschizi rotind cifrele. Unele combinații sunt blocate (deadends). Vrei să găsești numărul minim de rotații.

**Cum ai rezolva problema reală:**
1. Folosești BFS pentru a găsi drumul cel mai scurt:
   - Nivel 0: "0000"
   - Nivel 1: toate combinațiile obținute rotind o cifră (8 combinații: 4 cifre * 2 direcții)
   - Continuă până când ajungi la target
2. Evită deadends-urile

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - `queue`: coadă pentru combinații și numărul de rotații
   - `visited`: set pentru combinații vizitate
   - `deadends`: set pentru combinații blocate
   - BFS: pentru fiecare combinație, generează toate combinațiile adiacente (rotind o cifră)

**Complexitate:** O(10^4) timp în cel mai rău caz, O(10^4) spațiu
