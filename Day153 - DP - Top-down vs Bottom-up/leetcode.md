# Probleme LeetCode - Day 153: DP - Top-down vs Bottom-up

## 🎯 Problema Recomandată: Climbing Stairs (LeetCode 70) - ambele abordări

### 📖 Descrierea Problemei
Calculează numărul de moduri de a urca n trepte folosind atât top-down (memoization) cât și bottom-up (iterativ).

**Exemplu:**
- Input: `n = 3`
- Output: `3` (3 moduri: 1+1+1, 1+2, 2+1)

### 🌍 Paralele cu Viața Reală

**Analogia: Construire clădire de jos în sus vs de sus în jos**

Ai nevoie să construiești o clădire și ai două abordări:
1. **Top-down (memoization)**: Începi de la etajul n și construiești recursiv către baza (etajul 0)
2. **Bottom-up (iterativ)**: Începi de la baza (etajul 0) și construiești iterativ până la etajul n

**Cum ai rezolva problema reală:**
1. **Top-down (memoization)**:
   - Începi cu `ways(n)` (etajul n)
   - Descompui în `ways(n-1) + ways(n-2)`
   - Verifici memo pentru a evita recalculările
   - Continuă recursiv până la base cases
2. **Bottom-up (iterativ)**:
   - Începi cu base cases: `ways[0] = 1`, `ways[1] = 1`
   - Construiești iterativ: `ways[i] = ways[i-1] + ways[i-2]`
   - Continuă până la `ways[n]`

**Exemplu concret:**
- Top-down: ways(3) → ways(2) + ways(1) → ways(1) + ways(0) + 1 → 1 + 1 + 1 = 3
- Bottom-up: ways[0]=1, ways[1]=1, ways[2]=2, ways[3]=3

### 💡 Hinturi pentru Cod

1. **Top-down (Memoization)**:
   - Funcție recursivă cu memo
   - Verifici memo înainte de calcul
2. **Bottom-up (Iterativ)**:
   - Array `dp[]` pentru a stoca rezultatele
   - Construiești iterativ de la 0 la n

**Complexitate:** O(n) timp, O(n) spațiu (ambele abordări)

---

## 🎯 Problema Suplimentară: Fibonacci Number (LeetCode 509) - ambele abordări

### 📖 Descrierea Problemei
Calculează al n-lea număr Fibonacci folosind ambele abordări.

**Exemplu:**
- Input: `n = 4`
- Output: `3`

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul Fibonacci cu ambele metode**

Similar cu Climbing Stairs, dar pentru Fibonacci.

**Cum ai rezolva problema reală:**
1. Top-down: recursiv cu memo
2. Bottom-up: iterativ de la 0 la n

### 💡 Hinturi pentru Cod

1. **Implementează ambele abordări**:
   - Top-down: recursiv cu memoization
   - Bottom-up: iterativ cu array

**Complexitate:** O(n) timp, O(n) spațiu
