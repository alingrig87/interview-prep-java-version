# Probleme LeetCode - Day 45: Stack - Evaluare Expresii

## 🎯 Problema Recomandată: Evaluate Reverse Polish Notation (LeetCode 150)

### 📖 Descrierea Problemei
Evaluează o expresie în notație poloneză inversă (RPN).

**Exemplu:**
- Input: `tokens = ["2","1","+","3","*"]`
- Output: `9` (echivalent cu (2+1)*3 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul manual folosind o grămadă de numere**

Ai o expresie matematică scrisă în notație poloneză inversă (postfix) și vrei să o calculezi folosind o grămadă (stack) de numere.

**Cum ai rezolva problema reală:**
1. Ai expresia: 2 1 + 3 * (în notație poloneză inversă)
2. Parcurgi token cu token:
   - Dacă este număr, îl pui pe grămadă
   - Dacă este operator (+, -, *, /), scoți două numere de pe grămadă, aplici operatorul, și pui rezultatul înapoi pe grămadă
3. La sfârșit, rămâne un singur număr pe grămadă (rezultatul)

**Exemplu concret:**
- Tokens: ["2","1","+","3","*"]
- "2": push 2 → stack: [2]
- "1": push 1 → stack: [2, 1]
- "+": pop 1, pop 2, 2+1=3, push 3 → stack: [3]
- "3": push 3 → stack: [3, 3]
- "*": pop 3, pop 3, 3*3=9, push 9 → stack: [9]
- Rezultat: 9

### 💡 Hinturi pentru Cod

1. **Folosește Stack**:
   - Pentru fiecare token:
     - Dacă este număr, push pe stack
     - Dacă este operator, pop două numere, aplică operatorul, push rezultatul
   - Returnează `stack.top()`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Basic Calculator (LeetCode 224) - varianta simplificată

### 📖 Descrierea Problemei
Evaluează o expresie matematică care conține +, -, ( și ).

**Exemplu:**
- Input: `s = "(1+(4+5+2)-3)+(6+8)"`
- Output: `23`

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul expresie matematică cu paranteze**

Ai o expresie matematică cu paranteze și vrei să o calculezi respectând ordinea operațiilor.

**Cum ai rezolva problema reală:**
1. Folosești un stack pentru a gestiona parantezele și semnele
2. Când întâlnești '(', pui rezultatul curent și semnul pe stack
3. Când întâlnești ')', calculează rezultatul din paranteză și adaugă-l la rezultatul anterior
4. Respectă semnele + și -

### 💡 Hinturi pentru Cod

1. **Folosește Stack pentru paranteze**:
   - Stack păstrează rezultatele și semnele înainte de paranteze
   - Când găsești '(', salvează rezultatul și semnul curent
   - Când găsești ')', calculează rezultatul din paranteză și adaugă-l la rezultatul salvat

**Complexitate:** O(n) timp, O(n) spațiu
