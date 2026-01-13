# Probleme LeetCode - Day 44: Stack - Validare Paranteze

## 🎯 Problema Recomandată: Generate Parentheses (LeetCode 22)

### 📖 Descrierea Problemei
Generează toate combinațiile valide de n perechi de paranteze.

**Exemplu:**
- Input: `n = 3`
- Output: `["((()))","(()())","(())()","()(())","()()()"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare toate modurile de a deschide și închide n perechi de uși**

Ai n perechi de uși și vrei să generezi toate modurile valide de a le deschide și închide (fiecare ușă deschisă trebuie închisă înainte de a deschide o nouă pereche).

**Cum ai rezolva problema reală:**
1. Ai n perechi de uși (paranteze)
2. Folosești backtracking (vei învăța mai târziu) sau construiești recursiv:
   - Poți adăuga '(' dacă numărul de '(' < n
   - Poți adăuga ')' dacă numărul de ')' < numărul de '('
3. Când ai n '(' și n ')', ai o combinație validă

**Exemplu concret:**
- n = 2
- Opțiuni: "()()", "(())"
- Reguli: deschide când poți, închide când ai deschise

### 💡 Hinturi pentru Cod

1. **Folosește recursie/backtracking**:
   - Funcție helper cu parametri: string curent, număr '(' deschise, număr ')' închise
   - Dacă ambele sunt n, adaugă string-ul la rezultat
   - Dacă `open < n`, adaugă '(' și continuă recursiv
   - Dacă `close < open`, adaugă ')' și continuă recursiv

**Complexitate:** O(4^n / sqrt(n)) timp (numărul de combinații valide), O(n) spațiu

---

## 🎯 Problema Suplimentară: Remove Invalid Parentheses (LeetCode 301) - varianta simplificată

### 📖 Descrierea Problemei
Șterge numărul minim de paranteze pentru a face string-ul valid.

**Exemplu:**
- Input: `s = "()())()"`
- Output: `["()()()","(())()"]` (toate combinațiile valide după ștergere)

### 🌍 Paralele cu Viața Reală

**Analogia: Corectare expresie cu paranteze greșite**

Ai o expresie cu paranteze și vrei să ștergi numărul minim de paranteze pentru a face expresia validă.

**Cum ai rezolva problema reală:**
1. Numără parantezele deschise și închise neechilibrate
2. Folosește backtracking pentru a încerca toate combinațiile de ștergere
3. Verifică dacă expresia rezultată este validă
4. Păstrează doar combinațiile valide cu numărul minim de ștergeri

### 💡 Hinturi pentru Cod

1. **Folosește backtracking**:
   - Calculează numărul de '(' și ')' de șters
   - Generează toate combinațiile posibile de ștergere
   - Verifică validitatea fiecărei combinații
   - Returnează doar cele valide

**Complexitate:** O(2^n) timp în cel mai rău caz, O(n) spațiu
