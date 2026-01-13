# Probleme LeetCode - Day 132: Trie - Implementare Nod

## 🎯 Problema Recomandată: Implement Trie (Prefix Tree) (LeetCode 208)

### 📖 Descrierea Problemei
Implementează o structură Trie (Prefix Tree) cu operații insert, search și startsWith.

**Exemplu:**
- `Trie()`, `insert("apple")`, `search("apple")` → `true`, `search("app")` → `false`, `startsWith("app")` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dicționar ierarhic**

Ai un dicționar și vrei să-l organizezi ierarhic: fiecare nivel reprezintă o poziție în cuvânt, fiecare nod are copii pentru fiecare literă posibilă.

**Cum ai rezolva problema reală:**
1. Structura nodului Trie:
   - Array de 26 pointeri (pentru fiecare literă a-z)
   - Flag `isEnd` care indică dacă nodul este sfârșit de cuvânt
2. Pentru fiecare cuvânt, parcurgi Trie-ul caracter cu caracter:
   - Dacă nodul pentru caracter nu există, îl creezi
   - La sfârșitul cuvântului, marchezi nodul cu `isEnd=true`

**Exemplu concret:**
- Nod Trie: `{children[26], isEnd}`
- Pentru "apple": root → a → p → p → l → e (isEnd=true)

### 💡 Hinturi pentru Cod

1. **Implementează Structura Nodului**:
   - `struct TrieNode`: array de 26 pointeri și `isEnd`
   - `insert(word)`: parcurge word, creează noduri, marchează ultimul
   - `search(word)`: parcurge word, verifică existență și `isEnd`
   - `startsWith(prefix)`: parcurge prefix, verifică existență

**Complexitate:** O(m) timp pentru fiecare operație, O(26*m*n) spațiu

---

## 🎯 Problema Suplimentară: Add and Search Word (LeetCode 211)

### 📖 Descrierea Problemei
Implementează un dicționar care suportă căutare cu wildcard '.' (orice caracter).

**Exemplu:**
- `addWord("bad")`, `addWord("dad")`, `search("pad")` → `false`, `search("bad")` → `true`, `search(".ad")` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare cuvânt cu caractere necunoscute**

Ai un dicționar și vrei să cauți cuvinte unde unele litere sunt necunoscute (wildcard).

**Cum ai rezolva problema reală:**
1. Similar cu Trie normal, dar la căutare:
   - Dacă caracterul este '.', explorezi toate copiii nodului curent
   - Dacă caracterul este normal, continui pe copilul corespunzător

### 💡 Hinturi pentru Cod

1. **Folosește Trie cu DFS pentru Wildcard**:
   - `search(word)`: dacă caracterul este '.', explorezi recursiv toți copiii
   - Altfel, continui pe copilul corespunzător

**Complexitate:** O(26^m) timp în cel mai rău caz (toate wildcard-uri), O(m) spațiu
