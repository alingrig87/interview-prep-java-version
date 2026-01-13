# Probleme LeetCode - Day 174: Greedy - Greedy pe Strings

## 🎯 Problema Recomandată: Remove Duplicate Letters (LeetCode 316)

### 📖 Descrierea Problemei
Elimină litere duplicate dintr-un string astfel încât rezultatul să fie lexicografic minim (greedy).

**Exemplu:**
- Input: `s = "bcabc"`
- Output: `"abc"` (elimină duplicatele, rezultatul minim lexicografic)

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare litere în ordine minimă**

Ai un string cu litere duplicate și vrei să elimini duplicatele astfel încât rezultatul să fie cel mai mic lexicografic.

**Cum ai rezolva problema reală:**
1. Strategie greedy cu stack:
   - Parcurge string-ul și construiește rezultatul caracter cu caracter
   - Dacă caracterul curent este mai mic decât ultimul caracter din rezultat și ultimul caracter apare mai târziu, elimină ultimul caracter
   - Adaugă caracterul curent doar dacă nu este deja în rezultat
2. Verifică dacă un caracter apare mai târziu pentru a decide dacă îl poți elimina acum

**Exemplu concret:**
- s = "bcabc"
- 'b': adaugă → rezultat: "b"
- 'c': adaugă → rezultat: "bc"
- 'a': 'a' < 'c' și 'c' apare mai târziu → elimină 'c', 'a' < 'b' și 'b' apare mai târziu → elimină 'b', adaugă 'a' → rezultat: "a"
- 'b': adaugă → rezultat: "ab"
- 'c': adaugă → rezultat: "abc"

### 💡 Hinturi pentru Cod

1. **Folosește Greedy cu Stack**:
   - `stack` pentru rezultat, `visited` pentru caractere deja adăugate
   - Pentru fiecare caracter:
     - Dacă este deja în stack, continuă
     - Cât timp stack nu este gol, ultimul caracter > caracterul curent, și ultimul caracter apare mai târziu: elimină ultimul caracter
     - Adaugă caracterul curent în stack
   - Returnează string-ul din stack

**Complexitate:** O(n) timp, O(1) spațiu (pentru alfabet fix)

---

## 🎯 Problema Suplimentară: Remove K Digits (LeetCode 402)

### 📖 Descrierea Problemei
Elimină k cifre dintr-un număr astfel încât numărul rămas să fie minim (greedy).

**Exemplu:**
- Input: `num = "1432219"`, `k = 3`
- Output: `"1219"` (elimină 4, 3, 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Minimizare număr prin eliminare cifre**

Ai un număr și vrei să elimini k cifre astfel încât numărul rămas să fie minim.

**Cum ai rezolva problema reală:**
1. Strategie greedy cu stack:
   - Elimină cifrele mai mari care au cifre mai mici după ele
   - Construiește rezultatul păstrând doar cifrele optime

### 💡 Hinturi pentru Cod

1. **Folosește Greedy cu Stack**:
   - Similar cu Remove Duplicate Letters, dar elimină k cifre

**Complexitate:** O(n) timp, O(n) spațiu
