# Probleme LeetCode - Day 142: Recursion - Factorial și Fibonacci

## 🎯 Problema Recomandată: Climbing Stairs (LeetCode 70)

### 📖 Descrierea Problemei
Calculează numărul de moduri de a urca n trepte (poți urca 1 sau 2 trepte la fiecare pas) - varianta Fibonacci.

**Exemplu:**
- Input: `n = 3`
- Output: `3` (3 moduri: 1+1+1, 1+2, 2+1)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare moduri de a urca scări**

Ai o scară cu n trepte și vrei să numeri câte moduri există de a o urca (poți face 1 sau 2 trepte la fiecare pas).

**Cum ai rezolva problema reală:**
1. Observi pattern-ul Fibonacci:
   - Pentru a ajunge la treapta n, poți veni de la treapta n-1 (făcând 1 treaptă) sau de la treapta n-2 (făcând 2 trepte)
   - Numărul de moduri = numărul de moduri la n-1 + numărul de moduri la n-2
2. Base cases: treapta 1 = 1 mod, treapta 2 = 2 moduri
3. Folosești recursie cu memoization pentru a evita recalculările

**Exemplu concret:**
- Treapta 1: 1 mod (1 treaptă)
- Treapta 2: 2 moduri (1+1 sau 2)
- Treapta 3: 3 moduri (1+1+1, 1+2, 2+1) = treapta 1 + treapta 2
- Treapta 4: 5 moduri = treapta 2 + treapta 3

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Memoization**:
   - Base cases: `climbStairs(1) = 1`, `climbStairs(2) = 2`
   - Recursie: `climbStairs(n) = climbStairs(n-1) + climbStairs(n-2)`
   - Folosește memoization pentru a evita recalculările

**Complexitate:** O(n) timp cu memoization, O(n) spațiu

---

## 🎯 Problema Suplimentară: Fibonacci Number (LeetCode 509)

### 📖 Descrierea Problemei
Calculează al n-lea număr Fibonacci folosind recursie.

**Exemplu:**
- Input: `n = 4`
- Output: `3` (Fibonacci: 0, 1, 1, 2, 3, ...)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul secvență Fibonacci**

Ai o secvență unde fiecare număr este suma celor două anterioare și vrei să calculezi al n-lea număr.

**Cum ai rezolva problema reală:**
1. Base cases: F(0) = 0, F(1) = 1
2. Recursie: F(n) = F(n-1) + F(n-2)
3. Folosești memoization pentru eficiență

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Memoization**:
   - Base cases: `fib(0) = 0`, `fib(1) = 1`
   - Recursie: `fib(n) = fib(n-1) + fib(n-2)`
   - Memoization pentru a evita recalculările

**Complexitate:** O(n) timp cu memoization, O(n) spațiu
