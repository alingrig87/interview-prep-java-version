# Probleme LeetCode - Day 197: Challenge - Problema Complexă 2

## 🎯 Problema Recomandată: Word Ladder (LeetCode 127)

### 📖 Descrierea Problemei
Găsește lungimea celei mai scurte secvențe de transformări de la un cuvânt la altul (combină Strings, Graphs, și BFS).

**Exemplu:**
- Input: `beginWord = "hit"`, `endWord = "cog"`, `wordList = ["hot","dot","dog","lot","log","cog"]`
- Output: `5` (hit → hot → dot → dog → cog)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire drum minim între două cuvinte**

Ai un dicționar de cuvinte și vrei să găsești cea mai scurtă secvență de transformări de la un cuvânt la altul, schimbând o singură literă la fiecare pas.

**Cum ai rezolva problema reală:**
1. Combină Strings (cuvinte), Graphs (reprezentare ca graph), și BFS (cale minimă):
   - Construiește graph: două cuvinte sunt conectate dacă diferă cu o literă
   - Folosești BFS pentru a găsi drumul cel mai scurt de la beginWord la endWord

**Exemplu concret:**
- Cuvinte: "hit", "hot", "dot", "dog", "cog"
- Graph: hit → hot → dot → dog → cog
- BFS: hit (nivel 0) → hot (nivel 1) → dot, lot (nivel 2) → dog, log (nivel 3) → cog (nivel 4)
- Lungime: 5 transformări

### 💡 Hinturi pentru Cod

1. **Combină Strings, Graphs, și BFS**:
   - Construiește graph: pentru fiecare cuvânt, generează toate variantele cu o literă schimbată
   - BFS: `queue` pentru (cuvânt, nivel), `visited` pentru cuvinte vizitate
   - Cât timp `queue` nu este gol:
     - Dequeue cuvânt și nivel
     - Dacă cuvânt == endWord, returnează nivel
     - Găsește toate cuvintele care diferă cu o literă și nu sunt vizitate
     - Enqueue cuvintele găsite cu nivel+1

**Complexitate:** O(n*m) timp, unde n = număr cuvinte, m = lungime cuvânt, O(n) spațiu

---

## 🎯 Problema Suplimentară: Word Ladder II (LeetCode 126)

### 📖 Descrierea Problemei
Găsește toate secvențele cele mai scurte de transformări (nu doar lungimea).

**Exemplu:**
- Input: `beginWord = "hit"`, `endWord = "cog"`, `wordList = ["hot","dot","dog","lot","log","cog"]`
- Output: `[["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire toate drumurile minime**

Similar cu Word Ladder, dar vrei toate secvențele, nu doar lungimea.

**Cum ai rezolva problema reală:**
1. Similar cu Word Ladder, dar păstrezi toate căile minime

### 💡 Hinturi pentru Cod

1. **Combină BFS cu Păstrare Căi**:
   - Similar cu Word Ladder, dar păstrezi toate căile minime

**Complexitate:** O(n*m) timp, O(n) spațiu
