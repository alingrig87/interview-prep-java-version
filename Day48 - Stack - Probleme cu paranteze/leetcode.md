# Probleme LeetCode - Day 48: Stack - Probleme cu Paranteze

## 🎯 Problema Recomandată: Minimum Remove to Make Valid Parentheses (LeetCode 1249)

### 📖 Descrierea Problemei
Șterge numărul minim de paranteze pentru a face string-ul valid.

**Exemplu:**
- Input: `s = "lee(t(c)o)de)"`
- Output: `"lee(t(c)o)de"` (șterge o paranteză pentru a face valid)

### 🌍 Paralele cu Viața Reală

**Analogia: Corectare expresie cu paranteze greșite**

Ai o expresie cu paranteze și vrei să ștergi numărul minim de paranteze pentru a face expresia validă, păstrând restul textului.

**Cum ai rezolva problema reală:**
1. Ai expresia: "lee(t(c)o)de)"
2. Folosești un stack pentru a marca parantezele valide
3. Parcurgi string-ul:
   - Când găsești '(', pui indexul pe stack
   - Când găsești ')', dacă stack-ul nu este gol, pop (paranteză validă)
   - Dacă stack-ul este gol, marchează ')' pentru ștergere
4. Toate '(' rămase pe stack sunt pentru ștergere
5. Șterge parantezele marcate

**Exemplu concret:**
- String: "lee(t(c)o)de)"
- Stack: ['(' la index 3] → ['(' la 3, '(' la 5] → ['(' la 3] (')' la 6) → [] (')' la 9)
- '(' la index 3 este valid, ')' la index 9 este invalid → șterge ')'

### 💡 Hinturi pentru Cod

1. **Folosește Stack pentru a marca parantezele valide**:
   - Stack păstrează indicii parantezelor '('
   - Set de indici pentru paranteze de șters
   - Parcurge string-ul și marchează parantezele invalide
   - Construiește string-ul final fără parantezele marcate

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Score of Parentheses (LeetCode 856)

### 📖 Descrierea Problemei
Calculează scorul unei expresii cu paranteze: () = 1, (A) = 2*A, AB = A+B.

**Exemplu:**
- Input: `s = "(()(()))"`
- Output: `6` (() = 1, (1) = 2, (()(())) = 2*3 = 6)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul punctaj pentru expresie cu paranteze**

Ai o expresie cu paranteze și vrei să calculezi un punctaj bazat pe reguli: paranteză simplă = 1 punct, paranteză care conține altceva = dublu, expresii adiacente = sumă.

**Cum ai rezolva problema reală:**
1. Folosești stack pentru a calcula scorul la fiecare nivel de paranteze
2. Când găsești '(', adaugi 0 pe stack (scor nou)
3. Când găsești ')', calculează scorul:
   - Dacă scorul curent este 0, devine 1
   - Altfel, devine 2 * scorul curent
   - Adaugă scorul la nivelul anterior

### 💡 Hinturi pentru Cod

1. **Folosește Stack pentru scoruri**:
   - Stack păstrează scorurile la fiecare nivel
   - Când găsești '(', push 0
   - Când găsești ')', calculează scorul și adaugă-l la nivelul anterior

**Complexitate:** O(n) timp, O(n) spațiu
