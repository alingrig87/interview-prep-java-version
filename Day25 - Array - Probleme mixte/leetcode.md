# Probleme LeetCode - Day 25: Array - Probleme Mixte

## 🎯 Problema Recomandată: Product of Array Except Self (LeetCode 238)

### 📖 Descrierea Problemei
Găsește un array unde fiecare element este produsul tuturor elementelor din array, exceptând elementul curent (fără să folosești diviziune).

**Exemplu:**
- Input: `nums = [1,2,3,4]`
- Output: `[24,12,8,6]` (24=2*3*4, 12=1*3*4, etc.)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul preț total fără un produs**

Ai un magazin cu produse și vrei să calculezi pentru fiecare produs: cât costă toate celelalte produse împreună (fără produsul curent).

**Cum ai rezolva problema reală:**
1. Ai prețuri: [1, 2, 3, 4]
2. Pentru produsul 1: prețul celorlalte = 2 * 3 * 4 = 24
3. Pentru produsul 2: prețul celorlalte = 1 * 3 * 4 = 12
4. Strategie: calculează produsul elementelor la stânga și produsul elementelor la dreapta
5. Pentru fiecare poziție: rezultat = produs stânga * produs dreapta

**Exemplu concret:**
- Array: [1, 2, 3, 4]
- Produs stânga: [1, 1, 2, 6] (produsul elementelor de la stânga)
- Produs dreapta: [24, 12, 4, 1] (produsul elementelor de la dreapta)
- Rezultat: [1*24, 1*12, 2*4, 6*1] = [24, 12, 8, 6]

### 💡 Hinturi pentru Cod

1. **Folosește două parcurgeri**:
   - Prima parcurgere: calculează produsul elementelor de la stânga pentru fiecare poziție
   - A doua parcurgere: calculează produsul elementelor de la dreapta și înmulțește cu produsul de la stânga
2. **Sau folosește un array auxiliar** pentru produsul de la dreapta

**Complexitate:** O(n) timp, O(1) spațiu (dacă nu numărăm array-ul de rezultat)

---

## 🎯 Problema Suplimentară: Missing Number (LeetCode 268)

### 📖 Descrierea Problemei
Găsește numărul lipsă dintr-un array care conține n numere distincte din intervalul [0, n].

**Exemplu:**
- Input: `nums = [3,0,1]`
- Output: `2` (lipsește numărul 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire student lipsă din clasă**

Ai o clasă cu n+1 locuri numerotate de la 0 la n, dar un student lipsește. Vrei să găsești numărul locului gol.

**Cum ai rezolva problema reală:**
1. Ai locuri ocupate: [3, 0, 1] (din 4 locuri posibile: 0, 1, 2, 3)
2. Metoda 1: Calculează suma așteptată (0+1+2+3=6) și suma reală (0+1+3=4), diferența = 2
3. Metoda 2: Folosește XOR - XOR toate numerele de la 0 la n cu toate numerele din array

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Sumă**:
   - `expectedSum = n * (n + 1) / 2`
   - `actualSum = sum(nums)`
   - Returnează `expectedSum - actualSum`
2. **Metoda 2 - XOR**:
   - XOR toate numerele de la 0 la n cu toate numerele din array
   - Rezultatul este numărul lipsă

**Complexitate:** O(n) timp, O(1) spațiu
