# Probleme LeetCode - Day 26: Rotire Array

## 🎯 Problema Recomandată: Rotate Array (LeetCode 189)

### 📖 Descrierea Problemei
Rotește un array la dreapta cu k pași.

**Exemplu:**
- Input: `nums = [1,2,3,4,5,6,7]`, `k = 3`
- Output: `[5,6,7,1,2,3,4]` (rotație la dreapta cu 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Rotire raft cu cărți**

Ai un raft cu cărți și vrei să rotești toate cărțile cu k poziții la dreapta (ultimele k cărți merg la început).

**Cum ai rezolva problema reală:**
1. Ai cărți: [A, B, C, D, E, F, G], k = 3
2. Metoda 1 - Reverse:
   - Inversează toate cărțile: [G, F, E, D, C, B, A]
   - Inversează primele k cărți: [E, F, G, D, C, B, A]
   - Inversează restul: [E, F, G, A, B, C, D]
3. Metoda 2 - Ciclic:
   - Mută fiecare element la poziția sa finală într-un mod ciclic

**Exemplu concret:**
- Array: [1, 2, 3, 4, 5, 6, 7], k = 3
- După rotație: [5, 6, 7, 1, 2, 3, 4]
- Ultimele 3 elemente (5, 6, 7) merg la început

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Reverse**:
   - `k = k % n` (pentru k > n)
   - Reverse întreg array-ul
   - Reverse primele k elemente
   - Reverse restul (de la k la n-1)
2. **Metoda 2 - Ciclic**:
   - Pentru fiecare element, calculează poziția sa finală: `(i + k) % n`
   - Mută elementele într-un mod ciclic (atenție la cicluri)

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Rotate Image (LeetCode 48)

### 📖 Descrierea Problemei
Rotește o matrice 2D cu 90 de grade în sensul acelor de ceasornic.

**Exemplu:**
- Input: `matrix = [[1,2,3],[4,5,6],[7,8,9]]`
- Output: `[[7,4,1],[8,5,2],[9,6,3]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Rotire tablă de șah**

Ai o tablă de șah și vrei să o rotești cu 90 de grade. Elementele de pe prima linie devin ultima coloană, elementele de pe a doua linie devin penultima coloană, etc.

**Cum ai rezolva problema reală:**
1. Transpune matricea (schimbă linii cu coloane)
2. Inversează fiecare linie
3. Sau folosește rotație directă: `matrix[i][j]` → `matrix[j][n-1-i]`

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Transpose + Reverse**:
   - Transpune matricea: `matrix[i][j]` ↔ `matrix[j][i]`
   - Inversează fiecare linie
2. **Metoda 2 - Rotație directă**:
   - Pentru fiecare element, calculează poziția sa după rotație
   - Folosește swap-uri pentru a roti în loc

**Complexitate:** O(n²) timp, O(1) spațiu
