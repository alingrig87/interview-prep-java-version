# Probleme LeetCode - Day 133: Trie - Insert și Search

## 🎯 Problema Recomandată: Implement Trie (Prefix Tree) (LeetCode 208)

### 📖 Descrierea Problemei
Implementează o structură Trie (Prefix Tree) cu operații insert, search și startsWith.

**Exemplu:**
- `Trie()`, `insert("apple")`, `search("apple")` → `true`, `search("app")` → `false`, `startsWith("app")` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dicționar ierarhic**

Ai un dicționar și vrei să-l organizezi ierarhic pentru căutare rapidă.

**Cum ai rezolva problema reală:**
1. **Insert**: Adaugi un cuvânt în Trie:
   - Parcurgi cuvântul caracter cu caracter
   - Pentru fiecare caracter, verifici dacă există nod copil
   - Dacă nu există, îl creezi
   - La sfârșitul cuvântului, marchezi nodul cu `isEnd=true`
2. **Search**: Cauți un cuvânt complet:
   - Parcurgi Trie-ul caracter cu caracter
   - Dacă un caracter nu există, returnezi false
   - La sfârșit, verifici dacă `isEnd=true`
3. **StartsWith**: Verifici dacă există un prefix:
   - Similar cu search, dar nu verifici `isEnd`

**Exemplu concret:**
- Insert "apple": root → a → p → p → l → e (isEnd=true)
- Search "apple": parcurge aceeași cale, verifică isEnd=true → true
- Search "app": parcurge până la p, dar isEnd=false → false
- StartsWith "app": parcurge până la p, există → true

### 💡 Hinturi pentru Cod

1. **Implementează Operațiile**:
   - `insert(word)`: parcurge word, creează noduri, `isEnd=true` la sfârșit
   - `search(word)`: parcurge word, verifică existență și `isEnd`
   - `startsWith(prefix)`: parcurge prefix, verifică doar existență

**Complexitate:** O(m) timp pentru fiecare operație, O(26*m*n) spațiu

---

## 🎯 Problema Suplimentară: Word Search II (LeetCode 212) - varianta simplificată

### 📖 Descrierea Problemei
Găsește toate cuvintele dintr-un dicționar care apar într-o matrice (folosind Trie).

**Exemplu:**
- Input: `board = [["o","a","a","n"],["e","t","a","e"],["i","h","k","r"],["i","f","l","v"]]`, `words = ["oath","pea","eat","rain"]`
- Output: `["eat","oath"]` (cuvintele găsite)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cuvinte într-un puzzle de cuvinte**

Ai un puzzle de cuvinte (matrice) și un dicționar. Vrei să găsești toate cuvintele din dicționar care apar în puzzle.

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate cuvintele din dicționar
2. Folosești DFS pe matrice pentru a explora toate căile posibile
3. Pentru fiecare cale, verifici dacă formează un prefix valid în Trie
4. Dacă găsești un cuvânt complet, îl adaugi la rezultat

### 💡 Hinturi pentru Cod

1. **Folosește Trie + DFS**:
   - Construiește Trie cu words
   - DFS pe matrice: pentru fiecare celulă, explorează căile valide
   - Verifică dacă prefixul curent există în Trie
   - Dacă găsești cuvânt complet, adaugă-l la rezultat

**Complexitate:** O(m*n*4^L) timp, unde L = lungimea medie a cuvintelor, O(n*m) spațiu
