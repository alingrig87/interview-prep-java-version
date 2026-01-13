# Probleme LeetCode - Day 75: Set - Probleme Practice

## 🎯 Problema Recomandată: Happy Number (LeetCode 202)

### 📖 Descrierea Problemei
Verifică dacă un număr este "happy" (suma pătratelor cifrelor converge la 1).

**Exemplu:**
- Input: `n = 19`
- Output: `true` (1² + 9² = 82 → 8² + 2² = 68 → 6² + 8² = 100 → 1² + 0² + 0² = 1)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un proces converge la un rezultat fix**

Ai un proces care transformă un număr calculând suma pătratelor cifrelor. Vrei să verifici dacă procesul converge la 1 (număr happy) sau intră într-un ciclu (număr nefericit).

**Cum ai rezolva problema reală:**
1. Ai numărul 19
2. Calculezi suma pătratelor cifrelor: 1² + 9² = 1 + 81 = 82
3. Continuă procesul: 8² + 2² = 64 + 4 = 68 → 6² + 8² = 36 + 64 = 100 → 1² + 0² + 0² = 1
4. Dacă ajungi la 1, numărul este happy
5. Dacă intră într-un ciclu (același număr apare din nou), folosești un set pentru a detecta ciclul

**Exemplu concret:**
- n = 19
- 19 → 1² + 9² = 82
- 82 → 8² + 2² = 68
- 68 → 6² + 8² = 100
- 100 → 1² + 0² + 0² = 1 → happy!

### 💡 Hinturi pentru Cod

1. **Folosește Set pentru detectarea ciclurilor**:
   - `seen`: set pentru numerele văzute
   - Cât timp `n != 1` și `n` nu este în `seen`:
     - Adaugă `n` în `seen`
     - Calculează suma pătratelor cifrelor lui `n`
     - `n = suma calculată`
   - Returnează `n == 1`

**Complexitate:** O(log n) timp, O(log n) spațiu

---

## 🎯 Problema Suplimentară: Jewels and Stones (LeetCode 771)

### 📖 Descrierea Problemei
Numără câte "pietre" sunt "bijuterii" dintr-un string.

**Exemplu:**
- Input: `jewels = "aA"`, `stones = "aAAbbbb"`
- Output: `3` (3 pietre sunt bijuterii: a, A, A)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare bijuterii într-o colecție de pietre**

Ai o colecție de pietre și o listă de tipuri de bijuterii. Vrei să numeri câte pietre din colecție sunt bijuterii.

**Cum ai rezolva problema reală:**
1. Ai bijuterii: "aA" și pietre: "aAAbbbb"
2. Folosești un set pentru a stoca tipurile de bijuterii (pentru căutare O(1))
3. Parcurgi pietrele și pentru fiecare, verifici dacă este în set-ul de bijuterii
4. Dacă da, incrementezi contorul

### 💡 Hinturi pentru Cod

1. **Folosește Set**:
   - Creează un set cu caracterele din `jewels`
   - Parcurge `stones` și pentru fiecare caracter, dacă este în set, incrementează contorul

**Complexitate:** O(n+m) timp, O(m) spațiu, unde n = len(stones), m = len(jewels)
