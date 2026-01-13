# Probleme LeetCode - Day 19: Sliding Window - Lungime Fixă

## 🎯 Problema Recomandată: Find All Anagrams in a String (LeetCode 438)

### 📖 Descrierea Problemei
Găsește toate începuturile de anagrame ale unui pattern într-un string.

**Exemplu:**
- Input: `s = "cbaebabacd"`, `p = "abc"`
- Output: `[0,6]` (anagramele "cba" și "bac" încep la indici 0 și 6)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire secvențe de cărți identice**

Ai o grămadă de cărți și un set de cărți țintă. Vrei să găsești toate secvențele consecutive de lungime fixă care conțin exact aceleași cărți ca setul țintă (indiferent de ordine).

**Cum ai rezolva problema reală:**
1. Ai cărțile: [C, B, A, E, B, A, B, A, C, D]
2. Setul țintă: [A, B, C] (trebuie să găsești secvențe cu exact A, B, C)
3. Verifici fiecare fereastră de lungime 3:
   - Fereastra [0-2]: [C, B, A] → conține A, B, C → anagramă!
   - Fereastra [1-3]: [B, A, E] → nu conține C → nu
   - Fereastra [6-8]: [B, A, C] → conține A, B, C → anagramă!

**Exemplu concret:**
- String: "cbaebabacd", pattern: "abc"
- Fereastra 1: "cba" → anagramă (conține a, b, c)
- Fereastra 2: "bac" → anagramă (conține a, b, c)

### 💡 Hinturi pentru Cod

1. **Folosește Sliding Window de lungime fixă**:
   - `windowSize = len(p)`
   - Creează un array de frecvență pentru `p`
   - Pentru fiecare fereastră de lungime `windowSize`:
     - Creează array de frecvență pentru fereastra curentă
     - Compară cu array-ul de frecvență al lui `p`
     - Dacă sunt identice, adaugă indexul de start la rezultat
2. **Optimizare**: actualizează frecvența când glisezi fereastra (scade primul caracter, adaugă noul)

**Complexitate:** O(n) timp, O(1) spațiu (pentru array-uri de frecvență)

---

## 🎯 Problema Suplimentară: Permutation in String (LeetCode 567)

### 📖 Descrierea Problemei
Verifică dacă un string conține o permutare (anagramă) a altui string.

**Exemplu:**
- Input: `s1 = "ab"`, `s2 = "eidbaooo"`
- Output: `true` (s2 conține "ba" care este anagramă a "ab")

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o secvență de cărți conține un set țintă**

Ai o grămadă de cărți și vrei să verifici dacă există vreo secvență consecutivă care conține exact aceleași cărți ca setul țintă (indiferent de ordine).

**Cum ai rezolva problema reală:**
1. Ai cărțile: [E, I, D, B, A, O, O, O]
2. Setul țintă: [A, B]
3. Verifici fiecare fereastră de lungime 2:
   - [E, I] → nu
   - [I, D] → nu
   - [D, B] → nu
   - [B, A] → da! (conține A și B)

### 💡 Hinturi pentru Cod

1. **Similar cu problema anterioară**:
   - Folosește sliding window de lungime fixă `len(s1)`
   - Verifică dacă frecvențele caracterelor din fereastră coincid cu frecvențele din `s1`
   - Dacă găsești o potrivire, returnează `true`

**Complexitate:** O(n) timp, O(1) spațiu
