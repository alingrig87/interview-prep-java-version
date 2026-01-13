# Probleme LeetCode - Day 147: Recursion - Strings Palindrom Reverse

## 🎯 Problema Recomandată: Valid Palindrome (LeetCode 125) - cu recursie

### 📖 Descrierea Problemei
Verifică dacă un string este palindrom folosind recursie.

**Exemplu:**
- Input: `s = "A man, a plan, a canal: Panama"`
- Output: `true` (este palindrom: "amanaplanacanalpanama")

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare palindrom pe o placă folosind verificări recursive**

Ai o placă cu text și vrei să verifici dacă se citește la fel de la stânga la dreapta și de la dreapta la stânga, verificând recursiv perechi de caractere.

**Cum ai rezolva problema reală:**
1. Strategie recursivă:
   - Base case: dacă string-ul are <= 1 caracter, este palindrom
   - Recursive case: compară primul și ultimul caracter (ignorând non-alfanumerice)
   - Dacă se potrivesc, verifică recursiv restul string-ului (fără primul și ultimul caracter)
   - Dacă nu se potrivesc, nu este palindrom

**Exemplu concret:**
- String: "aba"
- Compară 'a' cu 'a' → se potrivesc
- Verifică recursiv "b" → base case (1 caracter) → palindrom

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Funcție helper `isPalindrome(s, left, right)`:
     - Base case: dacă `left >= right`, returnează `true`
     - Sari peste caractere non-alfanumerice
     - Dacă `toLower(s[left]) != toLower(s[right])`, returnează `false`
     - Returnează `isPalindrome(s, left+1, right-1)`

**Complexitate:** O(n) timp, O(n) spațiu (call stack)

---

## 🎯 Problema Suplimentară: Reverse String (LeetCode 344) - cu recursie

### 📖 Descrierea Problemei
Inversează un string folosind recursie.

**Exemplu:**
- Input: `s = ["h","e","l","l","o"]`
- Output: `["o","l","l","e","h"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Răsturnare cărți folosind recursie**

Ai o grămadă de cărți și vrei să le răsturnezi folosind strategia recursivă.

**Cum ai rezolva problema reală:**
1. Base case: dacă string-ul are <= 1 caracter, returnează
2. Recursive case: schimbă primul cu ultimul, apoi inversează recursiv restul

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Funcție helper `reverse(s, left, right)`:
     - Base case: dacă `left >= right`, returnează
     - Schimbă `s[left]` cu `s[right]`
     - Apelează recursiv `reverse(s, left+1, right-1)`

**Complexitate:** O(n) timp, O(n) spațiu
