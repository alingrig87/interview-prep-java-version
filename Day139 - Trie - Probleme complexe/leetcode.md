# Probleme LeetCode - Day 139: Trie - Probleme Complexe

## 🎯 Problema Recomandată: Maximum XOR of Two Numbers in an Array (LeetCode 421)

### 📖 Descrierea Problemei
Găsește XOR-ul maxim între oricare două numere dintr-un array (folosind Trie binar).

**Exemplu:**
- Input: `nums = [3,10,5,25,2,8]`
- Output: `28` (XOR-ul maxim este 25 XOR 5 = 28)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire combinație maximă într-un sistem binar**

Ai numere și vrei să găsești două numere care, când sunt combinate cu XOR, dau rezultatul maxim.

**Cum ai rezolva problema reală:**
1. Construiești Trie binar (0 și 1 în loc de litere a-z):
   - Fiecare nivel reprezintă un bit (de la MSB la LSB)
   - Fiecare nod are doi copii: 0 și 1
2. Pentru fiecare număr, cauți numărul care maximizează XOR-ul:
   - Pentru fiecare bit, alege opusul (dacă bitul este 0, caută 1 și invers)
   - Dacă opusul există, mergi pe acel drum (maximizează XOR-ul)
   - Dacă nu există, mergi pe drumul disponibil
3. Calculează XOR-ul și actualizează maximul

**Exemplu concret:**
- Numere: [3, 10, 5, 25, 2, 8]
- Reprezentare binară: 3=0011, 10=1010, 5=0101, 25=11001, etc.
- Pentru 25 (11001), caută numărul cu opusul la fiecare bit → 5 (00101) → XOR = 28

### 💡 Hinturi pentru Cod

1. **Folosește Trie Binar**:
   - Construiești Trie cu reprezentările binare ale numerelor (32 de biți)
   - Pentru fiecare număr, găsești numărul care maximizează XOR-ul
   - Actualizează XOR-ul maxim

**Complexitate:** O(n*32) timp, O(n*32) spațiu

---

## 🎯 Problema Suplimentară: Stream of Characters (LeetCode 1032)

### 📖 Descrierea Problemei
Verifică dacă ultimele k caractere dintr-un stream formează un cuvânt din dicționar (folosind Trie invers).

**Exemplu:**
- `StreamChecker(["cd","f","kl"])`, `query('a')` → `false`, `query('b')` → `false`, `query('c')` → `false`, `query('d')` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Detectare cuvinte în stream invers**

Ai un stream de caractere și vrei să detectezi dacă ultimele caractere formează un cuvânt din dicționar.

**Cum ai rezolva problema reală:**
1. Construiești Trie cu cuvintele inversate (de la sfârșit la început)
2. Păstrezi ultimele k caractere din stream
3. Caută în Trie inversat dacă ultimele caractere formează un cuvânt

### 💡 Hinturi pentru Cod

1. **Folosește Trie Inversat**:
   - Construiește Trie cu cuvintele inversate
   - La query, verifici dacă ultimele caractere formează un cuvânt în Trie inversat

**Complexitate:** O(n*m) timp pentru construcție, O(k) timp per query, O(n*m) spațiu
