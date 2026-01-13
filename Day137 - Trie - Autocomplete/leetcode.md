# Probleme LeetCode - Day 137: Trie - Autocomplete

## 🎯 Problema Recomandată: Search Suggestions System (LeetCode 1268)

### 📖 Descrierea Problemei
Implementează un sistem de sugestii de căutare: pentru fiecare prefix, returnează cele 3 cele mai relevante produse.

**Exemplu:**
- Input: `products = ["mobile","mouse","moneypot","monitor","mousepad"]`, `searchWord = "mouse"`
- Output: `[["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de autocomplete pentru căutare produse**

Ai un magazin online și vrei să oferi sugestii de produse pe măsură ce utilizatorul tastează.

**Cum ai rezolva problema reală:**
1. Construiești Trie cu toate produsele
2. Pentru fiecare prefix introdus:
   - Parcurgi Trie-ul până la prefix
   - Folosești DFS pentru a găsi toate cuvintele care încep cu prefix
   - Sortezi și returnezi primele 3 (sau folosești Min Heap pentru a menține primele 3)

**Exemplu concret:**
- Produse: ["mobile","mouse","moneypot","monitor","mousepad"]
- Prefix "m": toate produsele încep cu "m" → ["mobile","moneypot","monitor"] (primele 3 sortate)
- Prefix "mo": ["mobile","moneypot","monitor"]
- Prefix "mou": ["mouse","mousepad"]

### 💡 Hinturi pentru Cod

1. **Folosește Trie + DFS**:
   - Construiește Trie cu products
   - Pentru fiecare prefix, parcurge Trie-ul până la prefix
   - DFS din nodul prefix pentru a găsi toate cuvintele
   - Sortează și returnează primele 3

**Complexitate:** O(n*m + s*3) timp, O(n*m) spațiu, unde s = lungimea searchWord

---

## 🎯 Problema Suplimentară: Design Search Autocomplete System (LeetCode 642)

### 📖 Descrierea Problemei
Implementează un sistem de autocomplete cu frecvențe (sugestii bazate pe popularitate).

**Exemplu:**
- `input('i')` → `["i love you","island","iroman"]` (cele mai populare)
- `input(' ')` → `["i love you","i love leetcode"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de autocomplete cu sugestii populare**

Similar cu problema anterioară, dar sugestiile sunt sortate după frecvență/popularitate.

**Cum ai rezolva problema reală:**
1. Construiești Trie unde fiecare nod păstrează lista de cuvinte cu frecvențe
2. La input, găsești toate cuvintele care încep cu prefix
3. Sortezi după frecvență (descrescător) și returnezi primele 3

### 💡 Hinturi pentru Cod

1. **Folosește Trie cu Frecvențe**:
   - Fiecare nod păstrează lista de (cuvânt, frecvență)
   - La input, colectează toate cuvintele, sortează după frecvență
   - Returnează primele 3

**Complexitate:** O(n*m) timp, O(n*m) spațiu
