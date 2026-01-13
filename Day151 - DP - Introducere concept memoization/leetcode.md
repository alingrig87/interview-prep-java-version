# Probleme LeetCode - Day 151: DP - Introducere Concept Memoization

## 🎯 Problema Recomandată: Fibonacci Number (LeetCode 509) - cu memoization

### 📖 Descrierea Problemei
Calculează al n-lea număr Fibonacci folosind memoization pentru a evita recalculările.

**Exemplu:**
- Input: `n = 4`
- Output: `3` (Fibonacci: 0, 1, 1, 2, 3, ...)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul Fibonacci cu notițe pentru a evita recalculările**

Ai nevoie să calculezi numere Fibonacci și vrei să eviți să recalculezi aceleași valori de mai multe ori.

**Cum ai rezolva problema reală:**
1. Fără memoization: calculezi F(4) = F(3) + F(2), F(3) = F(2) + F(1), F(2) = F(1) + F(0) → multe recalculări
2. Cu memoization: ții un "notițe" (memo) cu valorile deja calculate:
   - Calculezi F(0) = 0, notezi în memo
   - Calculezi F(1) = 1, notezi în memo
   - Calculezi F(2) = F(1) + F(0) = 1 + 0 = 1, notezi în memo
   - Când ai nevoie de F(2) din nou, verifici memo în loc să recalculezi

**Exemplu concret:**
- F(4) = F(3) + F(2)
- F(3) = F(2) + F(1) → F(2) este deja în memo → nu recalculezi
- F(2) = F(1) + F(0) → ambele sunt în memo → nu recalculezi
- Rezultat: mult mai rapid!

### 💡 Hinturi pentru Cod

1. **Folosește Memoization**:
   - `memo[]`: array pentru a stoca valorile calculate
   - Funcție `fib(n, memo)`:
     - Dacă `memo[n] != -1`, returnează `memo[n]` (deja calculat)
     - Base cases: `memo[0] = 0`, `memo[1] = 1`
     - Calculează `memo[n] = fib(n-1, memo) + fib(n-2, memo)`
     - Returnează `memo[n]`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Climbing Stairs (LeetCode 70) - cu memoization

### 📖 Descrierea Problemei
Calculează numărul de moduri de a urca n trepte folosind memoization.

**Exemplu:**
- Input: `n = 3`
- Output: `3` (3 moduri: 1+1+1, 1+2, 2+1)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare moduri de a urca scări cu notițe**

Similar cu Fibonacci, dar pentru numărul de moduri de a urca scări.

**Cum ai rezolva problema reală:**
1. Pattern Fibonacci: `ways(n) = ways(n-1) + ways(n-2)`
2. Folosești memoization pentru a evita recalculările

### 💡 Hinturi pentru Cod

1. **Folosește Memoization**:
   - Similar cu Fibonacci, dar pentru numărul de moduri

**Complexitate:** O(n) timp, O(n) spațiu
