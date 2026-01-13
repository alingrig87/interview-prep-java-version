# Probleme LeetCode - Day 140: Recapitulare Heap și Trie

## 🎯 Problema Recomandată: Design Add and Search Words Data Structure (LeetCode 211)

### 📖 Descrierea Problemei
Implementează un dicționar care suportă adăugare și căutare cu wildcard '.' (orice caracter).

**Exemplu:**
- `addWord("bad")`, `addWord("dad")`, `search("pad")` → `false`, `search("bad")` → `true`, `search(".ad")` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare cuvânt cu caractere necunoscute**

Ai un dicționar și vrei să cauți cuvinte unde unele litere sunt necunoscute (wildcard).

**Cum ai rezolva problema reală:**
1. Folosești Trie pentru stocare eficientă
2. La căutare:
   - Dacă caracterul este '.', explorezi toate copiii nodului curent (toate literele posibile)
   - Dacă caracterul este normal, continui pe copilul corespunzător
3. Folosești DFS pentru a explora toate posibilitățile când întâlnești '.'

**Exemplu concret:**
- Trie: bad, dad
- Search ".ad": '.' → explorează toate copiii (b, d) → găsește "bad" și "dad" → true

### 💡 Hinturi pentru Cod

1. **Folosește Trie cu DFS pentru Wildcard**:
   - `search(word)`: dacă caracterul este '.', explorezi recursiv toți copiii
   - Altfel, continui pe copilul corespunzător

**Complexitate:** O(26^m) timp în cel mai rău caz (toate wildcard-uri), O(m) spațiu

---

## 🎯 Problema Suplimentară: Kth Largest Element in a Stream (LeetCode 703)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mare element dintr-un stream de date (folosind Min Heap).

**Exemplu:**
- `KthLargest(3, [4,5,8,2])`, `add(3)` → `4`, `add(5)` → `5`, `add(10)` → `5`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai bun produs dintr-un stream**

Ai un stream continuu de produse și vrei să știi mereu care este al k-lea cel mai bun produs.

**Cum ai rezolva problema reală:**
1. Folosești Min Heap de dimensiune k
2. La fiecare adăugare, dacă heap-ul are k elemente și noul element > minimul, elimină minimul și adaugă noul element
3. Al k-lea cel mai mare este întotdeauna minimul din heap

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap de Dimensiune k**:
   - La inițializare, construiește heap cu primele k elemente
   - La `add(val)`: dacă `val > heap.top()`, elimină minimul și adaugă val
   - Returnează `heap.top()` (al k-lea cel mai mare)

**Complexitate:** O(n log k) timp, O(k) spațiu
