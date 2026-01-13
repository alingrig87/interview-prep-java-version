# Probleme LeetCode - Day 70: Hash Table - Probleme Complexe

## 🎯 Problema Recomandată: Longest Consecutive Sequence (LeetCode 128)

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi secvențe consecutive de numere dintr-un array nesortat.

**Exemplu:**
- Input: `nums = [100,4,200,1,3,2]`
- Output: `4` (secvența [1,2,3,4] are lungimea 4)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai lungă secvență de numere consecutive într-o listă**

Ai o listă de numere și vrei să găsești cea mai lungă secvență de numere consecutive (fără să fie neapărat în ordine în listă).

**Cum ai rezolva problema reală:**
1. Ai numere: [100, 4, 200, 1, 3, 2]
2. Folosești un hash set pentru a stoca toate numerele (pentru căutare O(1))
3. Pentru fiecare număr, verifici dacă este începutul unei secvențe (numărul-1 nu există)
4. Dacă este început, extinzi secvența cât timp numărul+1 există
5. Ții minte lungimea maximă

**Exemplu concret:**
- Numere: [100, 4, 200, 1, 3, 2]
- Set: {100, 4, 200, 1, 3, 2}
- Numărul 1: 0 nu există → început de secvență → extinde: 2, 3, 4 există → lungime 4
- Numărul 4: 3 există → nu este început
- Numărul 100: 99 nu există → început → lungime 1
- Maxim: 4

### 💡 Hinturi pentru Cod

1. **Folosește Hash Set**:
   - Creează un set cu toate numerele
   - Pentru fiecare număr, dacă `num-1` nu este în set (este început de secvență):
     - Extinde secvența cât timp `num+1` este în set
     - Actualizează lungimea maximă

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Design Underground System (LeetCode 1396)

### 📖 Descrierea Problemei
Implementează un sistem de metrou care înregistrează check-in/check-out și calculează timpul mediu de călătorie.

**Exemplu:**
- `checkIn(45, "Leyton", 3)`, `checkIn(32, "Paradise", 8)`
- `checkOut(45, "Waterloo", 15)`, `checkOut(32, "Paradise", 22)`
- `getAverageTime("Paradise", "Waterloo")` → `14.0`

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de tracking călătorii în metrou**

Ai un sistem de metrou unde utilizatorii fac check-in și check-out la stații diferite. Vrei să calculezi timpul mediu de călătorie între două stații.

**Cum ai rezolva problema reală:**
1. Folosești hash map pentru a ține minte check-in-urile active: `{id: (station, time)}`
2. La check-out, calculezi timpul de călătorie și îl adaugi la statistici
3. Folosești hash map pentru statistici: `{(start, end): (total_time, count)}`
4. La getAverageTime, calculezi `total_time / count`

### 💡 Hinturi pentru Cod

1. **Folosește două Hash Map-uri**:
   - `checkIns`: map id → (station, time)
   - `stats`: map (start, end) → (total_time, count)
   - `checkIn`: salvează în `checkIns`
   - `checkOut`: calculează timp, actualizează `stats`, șterge din `checkIns`
   - `getAverageTime`: returnează `stats[(start, end)].total_time / stats[(start, end)].count`

**Complexitate:** O(1) timp pentru toate operațiile, O(n) spațiu
