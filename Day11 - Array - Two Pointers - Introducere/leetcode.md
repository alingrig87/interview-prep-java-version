# Probleme LeetCode - Day 11: Two Pointers - Introducere

## 🎯 Problema Recomandată: Reverse String (LeetCode 344)

### 📖 Descrierea Problemei
Inversează un string folosind doi pointeri (modifică array-ul în-place).

**Exemplu:**
- Input: `s = ["h","e","l","l","o"]`
- Output: `["o","l","l","e","h"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Răsturnare cărți pe masă**

Ai o grămadă de cărți de joc pe masă și vrei să le răsturnezi. Nu le ridici pe toate și le rearanjezi - folosești două mâini: una la început și una la sfârșit, și schimbi cărțile două câte două.

**Cum ai rezolva problema reală:**
1. Pui o mână la prima carte (pointer `left`)
2. Pui cealaltă mână la ultima carte (pointer `right`)
3. Schimbi cele două cărți
4. Mută mâna stângă cu o poziție la dreapta
5. Mută mâna dreaptă cu o poziție la stânga
6. Continuă până când mâinile se întâlnesc

**Exemplu concret:**
- Cărți: [A, B, C, D, E]
- Schimbă A cu E → [E, B, C, D, A]
- Schimbă B cu D → [E, D, C, B, A]
- C este la mijloc, rămâne → [E, D, C, B, A]

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `left = 0`, `right = n - 1`
   - Cât timp `left < right`:
     - Schimbă `s[left]` cu `s[right]`
     - `left++`, `right--`
2. **Schimbarea elementelor**: folosește o variabilă temporară `temp`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Valid Palindrome (LeetCode 125)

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

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `left = 0`, `right = n - 1`
   - Cât timp `left < right`:
     - Sari peste caractere non-alfanumerice
     - Compară caracterele (convertite la lowercase)
     - Dacă diferă, returnează `false`
     - `left++`, `right--`
2. **Funcții helper**: `isAlphanumeric(char)`, `toLower(char)`

**Complexitate:** O(n) timp, O(1) spațiu
