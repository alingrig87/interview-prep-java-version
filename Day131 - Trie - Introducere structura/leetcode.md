# Probleme LeetCode - Day 131: Trie - Introducere Structură

## 🎯 Problema Recomandată: Implement Trie (Prefix Tree) (LeetCode 208)

### 📖 Descrierea Problemei
Implementează o structură Trie (Prefix Tree) cu operații insert, search și startsWith.

**Exemplu:**
- `Trie()`, `insert("apple")`, `search("apple")` → `true`, `search("app")` → `false`, `startsWith("app")` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dicționar ierarhic**

Ai un dicționar și vrei să-l organizezi ierarhic: fiecare nivel reprezintă o poziție în cuvânt, fiecare nod are copii pentru fiecare literă posibilă.

**Cum ai rezolva problema reală:**
1. Ai un dicționar: "apple", "app", "application"
2. Construiești un arbore:
   - Rădăcina: nivel 0
   - Nivel 1: 'a' (comun pentru toate)
   - Nivel 2: 'p' (comun)
   - Nivel 3: 'p' (comun pentru "app" și "apple")
   - Continuă...
3. Fiecare nod indică dacă este sfârșit de cuvânt (isEnd)

**Exemplu concret:**
- Trie pentru "apple", "app":
  ```
      root
       |
       a
       |
       p
       |
       p (isEnd=true pentru "app")
      / \
     l   (isEnd=false)
     |
     e (isEnd=true pentru "apple")
  ```

### 💡 Hinturi pentru Cod

1. **Implementează Structura Trie**:
   - `struct TrieNode`: array de 26 pointeri (pentru litere) și flag `isEnd`
   - `insert(word)`: parcurge word, creează noduri dacă nu există, marchează ultimul ca `isEnd=true`
   - `search(word)`: parcurge word, verifică dacă există și ultimul nod are `isEnd=true`
   - `startsWith(prefix)`: parcurge prefix, verifică dacă există (nu trebuie să fie sfârșit de cuvânt)

**Complexitate:** O(m) timp pentru insert/search/startsWith, unde m = lungimea cuvântului, O(26*m*n) spațiu

---

## 🎯 Problema Suplimentară: Longest Word in Dictionary (LeetCode 720)

### 📖 Descrierea Problemei
Găsește cel mai lung cuvânt dintr-un dicționar care poate fi construit adăugând o literă la fiecare pas.

**Exemplu:**
- Input: `words = ["w","wo","wor","worl","world"]`
- Output: `"world"` (cel mai lung cuvânt care poate fi construit pas cu pas)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cel mai lung cuvânt care poate fi construit incremental**

Ai un dicționar și vrei să găsești cel mai lung cuvânt care poate fi construit adăugând o literă la fiecare pas (toate prefixele sale există în dicționar).

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate cuvintele
2. Parcurge Trie-ul cu DFS și găsește cel mai lung cuvânt valid (toate prefixele sale sunt cuvinte valide)

### 💡 Hinturi pentru Cod

1. **Folosește Trie + DFS**:
   - Construiește Trie
   - DFS: pentru fiecare nod cu `isEnd=true`, continuă căutarea
   - Ține minte cel mai lung cuvânt valid găsit

**Complexitate:** O(n*m) timp, O(n*m) spațiu
