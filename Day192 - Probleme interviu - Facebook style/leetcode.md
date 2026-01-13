# Probleme LeetCode - Day 192: Probleme Interviu - Facebook Style

## 🎯 Problema Recomandată: Valid Parentheses (LeetCode 20)

### 📖 Descrierea Problemei
Verifică dacă un string de paranteze este valid (problemă frecventă la Facebook).

**Exemplu:**
- Input: `s = "()[]{}"`
- Output: `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă ușile sunt închise corect**

Ai o serie de uși (paranteze) și vrei să verifici dacă fiecare ușă deschisă este închisă corect.

**Cum ai rezolva problema reală:**
1. Folosești Stack:
   - Pentru fiecare paranteză deschisă, adaugă-o în stack
   - Pentru fiecare paranteză închisă, verifică dacă se potrivește cu ultima deschisă
   - Dacă stack-ul este gol la sfârșit, este valid

**Exemplu concret:**
- s = "()[]{}"
- '(' → push → stack = ['(']
- ')' → pop → stack = [] (se potrivește)
- '[' → push → stack = ['[']
- ']' → pop → stack = [] (se potrivește)
- '{' → push → stack = ['{']
- '}' → pop → stack = [] (se potrivește)
- Stack gol → valid!

### 💡 Hinturi pentru Cod

1. **Folosește Stack**:
   - `stack`: stack pentru paranteze deschise
   - Pentru fiecare caracter:
     - Dacă este paranteză deschisă, push
     - Dacă este paranteză închisă, verifică dacă se potrivește cu top-ul stack-ului
   - Returnează `stack.isEmpty()`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Longest Valid Parentheses (LeetCode 32)

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi secvențe valide de paranteze.

**Exemplu:**
- Input: `s = ")()())"`
- Output: `4` (secvența "()()")

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai lungă secvență validă**

Similar cu Valid Parentheses, dar găsești cea mai lungă secvență validă.

**Cum ai rezolva problema reală:**
1. Folosești Stack sau DP pentru a găsi secvența maximă

### 💡 Hinturi pentru Cod

1. **Folosește Stack sau DP**:
   - Stack: păstrează indicii pentru a calcula lungimea
   - DP: `dp[i]` = lungimea secvenței valide care se termină la i

**Complexitate:** O(n) timp, O(n) spațiu
