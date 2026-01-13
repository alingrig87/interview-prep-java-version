# Probleme LeetCode - Day 41: Stack - Introducere Concept LIFO

## 🎯 Problema Recomandată: Valid Parentheses (LeetCode 20)

### 📖 Descrierea Problemei
Verifică dacă un string de paranteze este valid (fiecare paranteză deschisă are o paranteză închisă corespunzătoare).

**Exemplu:**
- Input: `s = "()[]{}"`
- Output: `true` (toate parantezele sunt corect închise)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare paranteze pe o tablă**

Ai o expresie matematică scrisă pe tablă și vrei să verifici dacă toate parantezele sunt corect închise. Folosești un stack (grămadă) pentru a ține minte parantezele deschise.

**Cum ai rezolva problema reală:**
1. Ai expresia: ( ) [ ] { }
2. Parcurgi caracter cu caracter:
   - Când găsești o paranteză deschisă ( ( [ { ), o pui pe stack (grămadă)
   - Când găsești o paranteză închisă ( ) ] } ), verifici dacă se potrivește cu ultima paranteză deschisă de pe stack
   - Dacă se potrivește, o scoți de pe stack
   - Dacă nu se potrivește sau stack-ul este gol, expresia este invalidă
3. La sfârșit, dacă stack-ul este gol, toate parantezele sunt corect închise

**Exemplu concret:**
- String: "()[]{}"
- '(', push → stack: ['(']
- ')', match cu '(', pop → stack: []
- '[', push → stack: ['[']
- ']', match cu '[', pop → stack: []
- '{', push → stack: ['{']
- '}', match cu '{', pop → stack: []
- Stack gol → valid!

### 💡 Hinturi pentru Cod

1. **Folosește Stack**:
   - Creează un stack (array sau structură)
   - Pentru fiecare caracter:
     - Dacă este paranteză deschisă, push pe stack
     - Dacă este paranteză închisă:
       - Dacă stack-ul este gol, returnează false
       - Dacă nu se potrivește cu top-ul stack-ului, returnează false
       - Altfel, pop de pe stack
   - La sfârșit, returnează `stack.isEmpty()`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Min Stack (LeetCode 155)

### 📖 Descrierea Problemei
Implementează un stack care suportă push, pop, top și getMin în timp O(1).

**Exemplu:**
- `push(-2)`, `push(0)`, `push(-3)`, `getMin()` → `-3`
- `pop()`, `top()` → `0`, `getMin()` → `-2`

### 🌍 Paralele cu Viața Reală

**Analogia: Stack de cutii cu urmărire preț minim**

Ai o grămadă de cutii cu prețuri și vrei să știi instant care este prețul minim din grămadă, fără să cauți prin toate cutiile.

**Cum ai rezolva problema reală:**
1. Ai o grămadă de cutii: [Cutie1: 10, Cutie2: 5, Cutie3: 8]
2. Menții două grămezi:
   - Grămada principală: toate cutiile
   - Grămada de minime: doar cutiile care au fost minim la momentul adăugării
3. Când adaugi o cutie, dacă prețul ei <= minimul curent, o adaugi și pe grămada de minime
4. Când ștergi o cutie, dacă este minimul, o ștergi și de pe grămada de minime

### 💡 Hinturi pentru Cod

1. **Folosește două stack-uri**:
   - `stack`: stack-ul principal
   - `minStack`: stack-ul pentru minime
   - La push: dacă `val <= minStack.top()`, push și pe `minStack`
   - La pop: dacă `stack.top() == minStack.top()`, pop și de pe `minStack`

**Complexitate:** O(1) timp pentru toate operațiile, O(n) spațiu
