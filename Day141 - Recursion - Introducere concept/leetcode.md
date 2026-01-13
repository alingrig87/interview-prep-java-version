# Probleme LeetCode - Day 141: Recursion - Introducere Concept

## 🎯 Problema Recomandată: Pow(x, n) (LeetCode 50)

### 📖 Descrierea Problemei
Calculează x ridicat la puterea n folosind recursie (divide and conquer).

**Exemplu:**
- Input: `x = 2.00000`, `n = 10`
- Output: `1024.00000`

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul putere prin împărțire repetată**

Ai nevoie să calculezi o putere mare (de exemplu, 2^10) și vrei să o faci eficient prin împărțire repetată.

**Cum ai rezolva problema reală:**
1. În loc să înmulțești x de n ori (ineficient), folosești divide and conquer:
   - Dacă n este par: x^n = (x^(n/2))^2
   - Dacă n este impar: x^n = x * (x^((n-1)/2))^2
2. Continuă recursiv până ajungi la base case (n = 0 → returnează 1)

**Exemplu concret:**
- 2^10 = (2^5)^2
- 2^5 = 2 * (2^2)^2
- 2^2 = (2^1)^2
- 2^1 = 2 * (2^0)^2 = 2 * 1 = 2
- 2^2 = 2^2 = 4
- 2^5 = 2 * 4^2 = 2 * 16 = 32
- 2^10 = 32^2 = 1024

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Divide and Conquer**:
   - Base case: dacă `n == 0`, returnează 1
   - Dacă `n < 0`, returnează `1 / pow(x, -n)`
   - Dacă `n` este par: `pow(x, n) = pow(x, n/2) * pow(x, n/2)`
   - Dacă `n` este impar: `pow(x, n) = x * pow(x, (n-1)/2) * pow(x, (n-1)/2)`

**Complexitate:** O(log n) timp, O(log n) spațiu

---

## 🎯 Problema Suplimentară: Reverse String (LeetCode 344) - cu recursie

### 📖 Descrierea Problemei
Inversează un string folosind recursie.

**Exemplu:**
- Input: `s = ["h","e","l","l","o"]`
- Output: `["o","l","l","e","h"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Răsturnare cărți folosind recursie**

Ai o grămadă de cărți și vrei să le răsturnezi folosind strategia recursivă: răstoarnă restul, apoi pune prima la sfârșit.

**Cum ai rezolva problema reală:**
1. Strategie recursivă:
   - Dacă string-ul are <= 1 caracter, returnează (deja inversat)
   - Altfel, inversează restul string-ului (fără primul și ultimul caracter)
   - Schimbă primul cu ultimul caracter

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Funcție helper `reverse(left, right)`:
     - Dacă `left >= right`, returnează
     - Schimbă `s[left]` cu `s[right]`
     - Apelează recursiv `reverse(left+1, right-1)`

**Complexitate:** O(n) timp, O(n) spațiu (call stack)
