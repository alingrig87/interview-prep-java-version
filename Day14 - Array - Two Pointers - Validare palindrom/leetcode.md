# Probleme LeetCode - Day 14: Two Pointers - Validare Palindrom

## 🎯 Problema Recomandată: Valid Palindrome (LeetCode 125)

### 📖 Descrierea Problemei
Verifică dacă un string este palindrom (ignoră caracterele non-alfanumerice și diferențele de majuscule/minuscule).

**Exemplu:**
- Input: `s = "A man, a plan, a canal: Panama"`
- Output: `true` (este palindrom: "amanaplanacanalpanama")

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare palindrom pe o placă de stradă**

Ai o placă de stradă cu text și vrei să verifici dacă se citește la fel de la stânga la dreapta și de la dreapta la stânga (ignorând spațiile și semnele de punctuație).

**Cum ai rezolva problema reală:**
1. Pui un deget la începutul textului (pointer `left`)
2. Pui alt deget la sfârșitul textului (pointer `right`)
3. Dacă caracterul de la `left` nu este literă/cifră, mută `left` la dreapta
4. Dacă caracterul de la `right` nu este literă/cifră, mută `right` la stânga
5. Compară caracterele (ignoră majuscule/minuscule)
6. Dacă sunt diferite, nu este palindrom
7. Continuă până când pointerii se întâlnesc

**Exemplu concret:**
- Text: "A man, a plan, a canal: Panama"
- Ignoră spații și punctuație: "amanaplanacanalpanama"
- Compară: a=a, m=m, a=a, n=n... → palindrom!

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `left = 0`, `right = n - 1`
   - Cât timp `left < right`:
     - Sari peste caractere non-alfanumerice (incrementează/decrementează pointerii)
     - Compară `toLower(s[left])` cu `toLower(s[right])`
     - Dacă diferă, returnează `false`
     - `left++`, `right--`
2. **Funcții helper**: `isAlphanumeric(char)`, `toLower(char)`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Valid Palindrome II (LeetCode 680)

### 📖 Descrierea Problemei
Verifică dacă un string poate deveni palindrom ștergând cel mult un caracter.

**Exemplu:**
- Input: `s = "abca"`
- Output: `true` (poți șterge 'c' pentru a obține "aba")

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare palindrom cu o greșeală permisă**

Ai o placă cu text și vrei să verifici dacă este palindrom, dar ai voie să corectezi (ștergi) un singur caracter dacă este greșit.

**Cum ai rezolva problema reală:**
1. Folosești Two Pointers ca la problema anterioară
2. Când găsești o nepotrivire, ai două opțiuni:
   - Șterge caracterul de la `left` și continuă verificarea
   - Șterge caracterul de la `right` și continuă verificarea
3. Dacă oricare dintre aceste opțiuni rezultă într-un palindrom, răspunsul este `true`

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers cu funcție helper**:
   - Funcție `isPalindrome(s, left, right)` care verifică palindrom între doi indici
   - Când găsești nepotrivire, verifică dacă `isPalindrome(s, left+1, right)` sau `isPalindrome(s, left, right-1)` returnează `true`

**Complexitate:** O(n) timp, O(1) spațiu
