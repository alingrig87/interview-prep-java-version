# Probleme LeetCode - Day 175: Greedy - Probleme Complexe

## 🎯 Problema Recomandată: Gas Station (LeetCode 134)

### 📖 Descrierea Problemei
Găsește indexul de start pentru a completa un circuit de benzinării (greedy).

**Exemplu:**
- Input: `gas = [1,2,3,4,5]`, `cost = [3,4,5,1,2]`
- Output: `3` (începi de la index 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire punct de start pentru circuit benzinării**

Ai benzinării cu benzină disponibilă și costuri de călătorie. Vrei să găsești de unde să începi pentru a completa circuitul.

**Cum ai rezolva problema reală:**
1. Strategie greedy:
   - Dacă `sum(gas) < sum(cost)`, nu poți completa circuitul → returnează -1
   - Parcurge circuitul și calculează `total` (diferența acumulată)
   - Dacă `total < 0`, nu poți începe de la pozițiile anterioare → încearcă de la următoarea poziție
   - `start = i + 1` când `total < 0`

**Exemplu concret:**
- gas = [1,2,3,4,5], cost = [3,4,5,1,2]
- total = 0, start = 0
- i=0: total += 1-3 = -2 < 0 → start = 1, total = 0
- i=1: total += 2-4 = -2 < 0 → start = 2, total = 0
- i=2: total += 3-5 = -2 < 0 → start = 3, total = 0
- i=3: total += 4-1 = 3 > 0 → continuă
- i=4: total += 5-2 = 6 > 0 → completat!
- Rezultat: start = 3

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - Dacă `sum(gas) < sum(cost)`, returnează -1
   - `total = 0`, `start = 0`
   - Pentru `i` de la 0 la n-1:
     - `total += gas[i] - cost[i]`
     - Dacă `total < 0`: `start = i + 1`, `total = 0`
   - Returnează `start`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Candy (LeetCode 135)

### 📖 Descrierea Problemei
Distribuie bomboane copiilor astfel încât fiecare copil primește mai multe decât vecinii cu rating mai mic (greedy).

**Exemplu:**
- Input: `ratings = [1,0,2]`
- Output: `5` (distribuie 2, 1, 2 bomboane)

### 🌍 Paralele cu Viața Reală

**Analogia: Distribuire bomboane corectă**

Ai copii cu rating-uri și vrei să distribui bomboane astfel încât copiii cu rating mai mare să primească mai multe decât vecinii.

**Cum ai rezolva problema reală:**
1. Strategie greedy în două treceri:
   - Prima trecere (stânga-dreapta): dacă rating[i] > rating[i-1], candy[i] = candy[i-1] + 1
   - A doua trecere (dreapta-stânga): dacă rating[i] > rating[i+1], candy[i] = max(candy[i], candy[i+1] + 1)

### 💡 Hinturi pentru Cod

1. **Folosește Greedy în Două Trecere**:
   - Inițializează toate cu 1
   - Trecere stânga-dreapta: actualizează dacă rating[i] > rating[i-1]
   - Trecere dreapta-stânga: actualizează dacă rating[i] > rating[i+1]
   - Returnează suma

**Complexitate:** O(n) timp, O(n) spațiu
