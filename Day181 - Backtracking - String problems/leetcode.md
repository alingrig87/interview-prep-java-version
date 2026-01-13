# Probleme LeetCode - Day 181: Backtracking - String Problems

## 🎯 Problema Recomandată: Letter Combinations of a Phone Number (LeetCode 17)

### 📖 Descrierea Problemei
Generează toate combinațiile de litere pentru un număr de telefon folosind backtracking.

**Exemplu:**
- Input: `digits = "23"`
- Output: `["ad","ae","af","bd","be","bf","cd","ce","cf"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Generare combinații de litere pentru număr telefon**

Ai un număr de telefon și vrei să generezi toate combinațiile de litere posibile (fiecare cifră corespunde la litere pe tastatura telefonului).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Pentru fiecare cifră, ai mai multe opțiuni de litere
   - Explorezi toate combinațiile recursiv
   - Când ai procesat toate cifrele, ai o combinație completă

**Exemplu concret:**
- digits = "23"
- '2' → ['a', 'b', 'c']
- '3' → ['d', 'e', 'f']
- Combinații: "ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Map pentru cifră → litere
   - Funcție helper `backtrack(digits, index, current, result, map)`:
     - Base case: dacă `index == len(digits)`, adaugă `current` la `result`
     - Pentru fiecare literă corespunzătoare cifrei:
       - Adaugă litera la `current`
       - Apelează recursiv
       - Elimină litera (backtrack)

**Complexitate:** O(4^n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Restore IP Addresses (LeetCode 93)

### 📖 Descrierea Problemei
Restaurează toate adresele IP valide dintr-un string folosind backtracking.

**Exemplu:**
- Input: `s = "25525511135"`
- Output: `["255.255.11.135","255.255.111.35"]`

### 🌍 Paralele cu Viața Reală

**Analogia: Restaurare adrese IP**

Ai un string de cifre și vrei să găsești toate modurile valide de a-l împărți în 4 părți (adresă IP).

**Cum ai rezolva problema reală:**
1. Folosești backtracking:
   - Împarte string-ul în 4 părți
   - Fiecare parte trebuie să fie între 0 și 255
   - Verifică validitatea fiecărei părți

### 💡 Hinturi pentru Cod

1. **Folosește Backtracking**:
   - Funcție helper care împarte string-ul în 4 părți
   - Verifică validitatea fiecărei părți (0-255, fără leading zeros)

**Complexitate:** O(1) timp (max 27 combinații), O(1) spațiu
