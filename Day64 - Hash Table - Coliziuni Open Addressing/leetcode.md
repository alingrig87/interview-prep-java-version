# Probleme LeetCode - Day 64: Hash Table - Coliziuni Open Addressing

## 🎯 Problema Recomandată: Design HashMap (LeetCode 706) - cu Open Addressing

### 📖 Descrierea Problemei
Implementează un hash map folosind open addressing (linear probing) pentru rezolvarea coliziunilor.

**Exemplu:**
- `put(1, 1)`, `put(2, 2)`, `get(1)` → `1`, `get(3)` → `-1`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire loc de parcare când locul tău este ocupat**

Ai un parcare cu locuri numerotate și vrei să parchezi mașina. Când locul tău este ocupat (coliziune), cauți următorul loc liber în ordine (linear probing).

**Cum ai rezolva problema reală:**
1. Ai locuri de parcare numerotate de la 0 la n-1
2. Când vrei să parchezi, calculezi locul folosind funcția hash
3. Dacă locul este liber, parchezi acolo
4. Dacă locul este ocupat (coliziune), cauți următorul loc liber (incrementezi indexul)
5. Continuă până găsești un loc liber sau verifici toate locurile

**Exemplu concret:**
- Mașină cu cheia 1 → hash(1) = 1 → loc 1 (liber) → parchează
- Mașină cu cheia 12 → hash(12) = 2 → loc 2 (liber) → parchează
- Mașină cu cheia 23 → hash(23) = 1 → loc 1 (ocupat) → loc 2 (ocupat) → loc 3 (liber) → parchează

### 💡 Hinturi pentru Cod

1. **Implementează Hash Map cu Open Addressing (Linear Probing)**:
   - `buckets[]`: array de perechi (key, value) sau NULL
   - `hash(key)`: funcție hash
   - `put(key, value)`: găsește loc folosind hash, dacă ocupat, incrementează până găsești loc liber
   - `get(key)`: găsește loc folosind hash, dacă cheia nu se potrivește, incrementează până găsești cheia sau NULL
   - `remove(key)`: marchează ca șters (tombstone) sau mută elementele

**Complexitate:** O(1) amortizat timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: First Unique Character in a String (LeetCode 387)

### 📖 Descrierea Problemei
Găsește primul caracter unic dintr-un string.

**Exemplu:**
- Input: `s = "leetcode"`
- Output: `0` (caracterul 'l' este primul unic)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire primul student cu nume unic într-o clasă**

Ai o listă de nume de studenți și vrei să găsești primul student al cărui nume apare o singură dată.

**Cum ai rezolva problema reală:**
1. Folosești un hash map pentru a număra frecvența fiecărui nume
2. Parcurgi lista din nou și găsești primul nume cu frecvența 1

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map pentru frecvențe**:
   - Numără frecvența fiecărui caracter
   - Parcurge string-ul și găsește primul caracter cu frecvența 1

**Complexitate:** O(n) timp, O(1) spațiu (pentru alfabet fix)
