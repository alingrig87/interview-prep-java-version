# Probleme LeetCode - Day 59: Queue - Probleme Complexe

## 🎯 Problema Recomandată: Perfect Squares (LeetCode 279) - cu BFS

### 📖 Descrierea Problemei
Găsește numărul minim de pătrate perfecte care sumă la n (folosind BFS).

**Exemplu:**
- Input: `n = 12`
- Output: `3` (12 = 4 + 4 + 4, deci 3 pătrate)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire număr minim de monede pătrate pentru a plăti o sumă**

Ai monede cu valori pătrate perfecte (1, 4, 9, 16, ...) și vrei să plătești o sumă folosind numărul minim de monede.

**Cum ai rezolva problema reală:**
1. Folosești BFS pentru a găsi drumul cel mai scurt:
   - Nivel 0: suma 0
   - Nivel 1: sume 1, 4, 9, ... (toate pătratele perfecte <= n)
   - Nivel 2: sume care se obțin adunând un pătrat perfect la sumele de pe nivelul 1
   - Continuă până când ajungi la suma n
2. Numărul de niveluri = numărul minim de pătrate

**Exemplu concret:**
- n = 12
- Nivel 0: 0
- Nivel 1: 1, 4, 9
- Nivel 2: 2 (1+1), 5 (1+4), 8 (4+4), 10 (1+9), 13 (4+9) - stop la 13
- Nivel 3: 3 (1+1+1), 6 (1+1+4), 9 (1+4+4), 12 (4+4+4) - găsit!
- Răspuns: 3 pătrate

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - `queue`: coadă pentru sume și numărul de pătrate
   - `visited`: set pentru sume vizitate
   - `queue.enqueue((0, 0))` (sumă, număr pătrate)
   - Cât timp `queue` nu este gol:
     - Dequeue sumă și număr pătrate
     - Dacă sumă == n, returnează număr pătrate
     - Pentru fiecare pătrat perfect <= n - sumă, adaugă la coadă

**Complexitate:** O(n * sqrt(n)) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Open the Lock (LeetCode 752)

### 📖 Descrierea Problemei
Găsește numărul minim de rotații pentru a deschide un lacăt cu 4 cifre (BFS).

**Exemplu:**
- Input: `deadends = ["0201","0101","0102","1212","2002"]`, `target = "0202"`
- Output: `6` (numărul minim de rotații)

### 🌍 Paralele cu Viața Reală

**Analogia: Deschidere lacăt cu cifre**

Ai un lacăt cu 4 cifre și vrei să-l deschizi rotind cifrele. Unele combinații sunt blocate (deadends). Vrei să găsești numărul minim de rotații.

**Cum ai rezolva problema reală:**
1. Folosești BFS pentru a găsi drumul cel mai scurt:
   - Nivel 0: "0000"
   - Nivel 1: toate combinațiile obținute rotind o cifră (8 combinații: 4 cifre * 2 direcții)
   - Continuă până când ajungi la target
2. Evită deadends-urile

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - `queue`: coadă pentru combinații și numărul de rotații
   - `visited`: set pentru combinații vizitate
   - `deadends`: set pentru combinații blocate
   - BFS: pentru fiecare combinație, generează toate combinațiile adiacente (rotind o cifră)

**Complexitate:** O(10^4) timp în cel mai rău caz, O(10^4) spațiu
