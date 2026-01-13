# Probleme LeetCode - Day 152: DP - Fibonacci cu Memoization

## 🎯 Problema Recomandată: Fibonacci Number (LeetCode 509) - implementare memoization

### 📖 Descrierea Problemei
Calculează al n-lea număr Fibonacci folosind memoization (top-down DP).

**Exemplu:**
- Input: `n = 4`
- Output: `3` (Fibonacci: 0, 1, 1, 2, 3, ...)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul Fibonacci optimizat cu notițe**

Ai nevoie să calculezi numere Fibonacci eficient, evitând recalculările.

**Cum ai rezolva problema reală:**
1. Memoization (top-down):
   - Începi de la problema mare (F(n))
   - Descompui în subprobleme (F(n-1), F(n-2))
   - Verifici dacă subproblema este deja calculată (în memo)
   - Dacă da, folosești valoarea din memo
   - Dacă nu, calculezi și o salvezi în memo

**Exemplu concret:**
- F(4) = F(3) + F(2)
- F(3) = F(2) + F(1) → F(2) nu este în memo → calculează F(2) = F(1) + F(0) = 1, salvează în memo
- F(2) este acum în memo → nu recalculezi
- Rezultat: eficient!

### 💡 Hinturi pentru Cod

1. **Implementează Memoization**:
   - `memo[]`: array inițializat cu -1
   - Funcție `fib(n, memo)`:
     - Dacă `n <= 1`, returnează n
     - Dacă `memo[n] != -1`, returnează `memo[n]`
     - Calculează `memo[n] = fib(n-1, memo) + fib(n-2, memo)`
     - Returnează `memo[n]`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Tribonacci Number (LeetCode 1137)

### 📖 Descrierea Problemei
Calculează al n-lea număr Tribonacci (similar cu Fibonacci, dar suma ultimelor 3 numere).

**Exemplu:**
- Input: `n = 4`
- Output: `4` (Tribonacci: 0, 1, 1, 2, 4, 7, ...)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul secvență Tribonacci**

Similar cu Fibonacci, dar fiecare număr este suma ultimelor 3 numere.

**Cum ai rezolva problema reală:**
1. Base cases: T(0) = 0, T(1) = 1, T(2) = 1
2. Recursie: T(n) = T(n-1) + T(n-2) + T(n-3)
3. Folosești memoization pentru eficiență

### 💡 Hinturi pentru Cod

1. **Folosește Memoization**:
   - Similar cu Fibonacci, dar pentru 3 numere anterioare

**Complexitate:** O(n) timp, O(n) spațiu
