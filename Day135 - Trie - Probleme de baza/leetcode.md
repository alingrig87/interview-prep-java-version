# Probleme LeetCode - Day 135: Trie - Probleme de Bază

## 🎯 Problema Recomandată: Map Sum Pairs (LeetCode 677)

### 📖 Descrierea Problemei
Implementează o structură care inserează perechi (key, value) și calculează suma valorilor pentru toate cheile care încep cu un prefix dat.

**Exemplu:**
- `insert("apple", 3)`, `sum("ap")` → `3`
- `insert("app", 2)`, `sum("ap")` → `5` (3 + 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul sumă valori pentru produse cu prefix comun**

Ai un magazin cu produse și vrei să calculezi suma valorilor pentru toate produsele care încep cu un anumit prefix.

**Cum ai rezolva problema reală:**
1. Construiești Trie unde fiecare nod păstrează suma valorilor pentru toate cuvintele care trec prin el
2. La insert, actualizezi suma la fiecare nod de pe cale
3. La sum, parcurgi Trie-ul până la prefix și returnezi suma din nodul final

**Exemplu concret:**
- Insert "apple" cu valoarea 3: actualizează sume la a, ap, app, appl, apple
- Insert "app" cu valoarea 2: actualizează sume la a, ap, app
- Sum("ap"): parcurge până la "ap", returnează suma = 3 + 2 = 5

### 💡 Hinturi pentru Cod

1. **Folosește Trie cu Sumă**:
   - Fiecare nod păstrează `sum` (suma valorilor pentru toate cuvintele care trec prin el)
   - `insert(key, val)`: parcurge key, actualizează `sum` la fiecare nod
   - `sum(prefix)`: parcurge prefix, returnează `sum` din nodul final

**Complexitate:** O(m) timp pentru fiecare operație, O(26*m*n) spațiu

---

## 🎯 Problema Suplimentară: Maximum XOR of Two Numbers in an Array (LeetCode 421) - varianta simplificată

### 📖 Descrierea Problemei
Găsește XOR-ul maxim între oricare două numere dintr-un array (folosind Trie binar).

**Exemplu:**
- Input: `nums = [3,10,5,25,2,8]`
- Output: `28` (XOR-ul maxim este 25 XOR 5 = 28)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire combinație maximă într-un sistem binar**

Ai numere și vrei să găsești două numere care, când sunt combinate cu XOR, dau rezultatul maxim.

**Cum ai rezolva problema reală:**
1. Construiești Trie binar (0 și 1 în loc de litere)
2. Pentru fiecare număr, cauți numărul care maximizează XOR-ul:
   - Pentru fiecare bit, alege opusul (dacă bitul este 0, caută 1 și invers)
3. Calculează XOR-ul și actualizează maximul

### 💡 Hinturi pentru Cod

1. **Folosește Trie Binar**:
   - Construiești Trie cu reprezentările binare ale numerelor
   - Pentru fiecare număr, găsești numărul care maximizează XOR-ul
   - Actualizează XOR-ul maxim

**Complexitate:** O(n*32) timp, O(n*32) spațiu
