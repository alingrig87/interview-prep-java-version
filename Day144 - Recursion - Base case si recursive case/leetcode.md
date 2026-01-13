# Probleme LeetCode - Day 144: Recursion - Base Case și Recursive Case

## 🎯 Problema Recomandată: Power of Two (LeetCode 231)

### 📖 Descrierea Problemei
Verifică dacă un număr este putere a lui 2 folosind recursie.

**Exemplu:**
- Input: `n = 16`
- Output: `true` (16 = 2^4)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un număr poate fi obținut dublând repetat**

Ai un număr și vrei să verifici dacă poate fi obținut dublând repetat de la 1.

**Cum ai rezolva problema reală:**
1. Base case: dacă n == 1, este putere a lui 2 (2^0 = 1)
2. Base case: dacă n < 1 sau n este impar (și n != 1), nu este putere a lui 2
3. Recursive case: dacă n este par, verifică recursiv dacă n/2 este putere a lui 2

**Exemplu concret:**
- n = 16: 16 este par → verifică 16/2 = 8
- n = 8: 8 este par → verifică 8/2 = 4
- n = 4: 4 este par → verifică 4/2 = 2
- n = 2: 2 este par → verifică 2/2 = 1
- n = 1: base case → true

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Base Cases**:
   - Base case 1: dacă `n == 1`, returnează `true`
   - Base case 2: dacă `n < 1` sau `n % 2 != 0` (și n != 1), returnează `false`
   - Recursive case: returnează `isPowerOfTwo(n / 2)`

**Complexitate:** O(log n) timp, O(log n) spațiu

---

## 🎯 Problema Suplimentară: Power of Three (LeetCode 326)

### 📖 Descrierea Problemei
Verifică dacă un număr este putere a lui 3 folosind recursie.

**Exemplu:**
- Input: `n = 27`
- Output: `true` (27 = 3^3)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un număr poate fi obținut triplând repetat**

Similar cu Power of Two, dar pentru 3.

**Cum ai rezolva problema reală:**
1. Base case: dacă n == 1, este putere a lui 3
2. Base case: dacă n < 1 sau n nu este divizibil cu 3, nu este putere a lui 3
3. Recursive case: verifică recursiv dacă n/3 este putere a lui 3

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Base cases similare cu Power of Two
   - Recursive case: `isPowerOfThree(n / 3)`

**Complexitate:** O(log n) timp, O(log n) spațiu
