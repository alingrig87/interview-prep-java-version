# Probleme LeetCode - Day 49: Stack - Probleme cu Expresii

## 🎯 Problema Recomandată: Basic Calculator II (LeetCode 227)

### 📖 Descrierea Problemei
Evaluează o expresie matematică care conține +, -, *, / și spații.

**Exemplu:**
- Input: `s = "3+2*2"`
- Output: `7` (3 + 4 = 7, respectând ordinea operațiilor)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul expresie matematică respectând ordinea operațiilor**

Ai o expresie matematică și vrei să o calculezi respectând ordinea operațiilor: * și / au prioritate față de + și -.

**Cum ai rezolva problema reală:**
1. Ai expresia: "3+2*2"
2. Folosești un stack pentru a gestiona operațiile:
   - Dacă operatorul este + sau -, păstrează numărul cu semnul său
   - Dacă operatorul este * sau /, calculează imediat cu numărul anterior
3. La sfârșit, sumă toate numerele din stack

**Exemplu concret:**
- Expresie: "3+2*2"
- Număr 3, operator +: push 3 → stack: [3]
- Număr 2, operator *: calculează 2*2=4, push 4 → stack: [3, 4]
- Sumă: 3+4=7

### 💡 Hinturi pentru Cod

1. **Folosește Stack pentru numere**:
   - Parcurge string-ul și extragi numerele și operatorii
   - Dacă operatorul este + sau -, păstrează numărul cu semnul său
   - Dacă operatorul este * sau /, calculează imediat cu ultimul număr din stack
   - La sfârșit, sumă toate numerele din stack

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Decode String (LeetCode 394)

### 📖 Descrierea Problemei
Decodifică un string: "3[a]2[bc]" devine "aaabcbc".

**Exemplu:**
- Input: `s = "3[a2[c]]"`
- Output: `"accaccacc"` (2[c] = cc, apoi 3[a cc] = accaccacc)

### 🌍 Paralele cu Viața Reală

**Analogia: Decodificare mesaj comprimat**

Ai un mesaj comprimat unde un număr urmat de paranteze înseamnă repetarea conținutului de atâtea ori.

**Cum ai rezolva problema reală:**
1. Folosești două stack-uri: unul pentru numere, unul pentru string-uri
2. Când găsești '[', salvează numărul și string-ul curent
3. Când găsești ']', repetă string-ul de număr ori și adaugă-l la string-ul anterior
4. Continuă până când ai procesat tot string-ul

### 💡 Hinturi pentru Cod

1. **Folosește două Stack-uri**:
   - `numStack`: pentru numere
   - `strStack`: pentru string-uri
   - Când găsești '[', push numărul și string-ul curent
   - Când găsești ']', repetă string-ul și adaugă-l la string-ul anterior

**Complexitate:** O(n) timp, O(n) spațiu
