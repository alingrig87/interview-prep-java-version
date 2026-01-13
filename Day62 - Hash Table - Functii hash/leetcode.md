# Probleme LeetCode - Day 62: Hash Table - Funcții Hash

## 🎯 Problema Recomandată: Group Anagrams (LeetCode 49)

### 📖 Descrierea Problemei
Grupează cuvintele care sunt anagrame unul față de altul.

**Exemplu:**
- Input: `strs = ["eat","tea","tan","ate","nat","bat"]`
- Output: `[["bat"],["nat","tan"],["ate","eat","tea"]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Gruparea cărților de joc după conținut**

Ai o grămadă de cărți de joc și vrei să le grupezi astfel încât cărțile cu aceleași cărți (indiferent de ordine) să fie împreună.

**Cum ai rezolva problema reală:**
1. Ai cuvinte: ["eat","tea","tan","ate","nat","bat"]
2. Folosești o funcție hash care normalizează cuvintele (de exemplu, sortează literele)
3. Pentru fiecare cuvânt, calculezi "semnătura" sa (literele sortate)
4. Grupezi cuvintele cu aceeași semnătură într-un hash map
5. Rezultat: cuvintele cu aceeași semnătură sunt anagrame

**Exemplu concret:**
- "eat" → sortat: "aet"
- "tea" → sortat: "aet"
- "ate" → sortat: "aet"
- Toate trei au semnătura "aet" → anagrame!

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map cu semnătură**:
   - Pentru fiecare cuvânt, sortează literele pentru a obține semnătura
   - `map[semnătură] = listă de cuvinte cu aceeași semnătură`
   - Returnează toate valorile din map

**Complexitate:** O(n*k log k) timp, unde n = număr cuvinte, k = lungime medie cuvânt, O(n*k) spațiu

---

## 🎯 Problema Suplimentară: Valid Anagram (LeetCode 242)

### 📖 Descrierea Problemei
Verifică dacă două string-uri sunt anagrame.

**Exemplu:**
- Input: `s = "anagram"`, `t = "nagaram"`
- Output: `true` (sunt anagrame)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă două cuvinte au aceleași litere**

Ai două cuvinte și vrei să verifici dacă au exact aceleași litere (indiferent de ordine).

**Cum ai rezolva problema reală:**
1. Metoda 1: Sortează ambele cuvinte și compară
2. Metoda 2: Numără frecvența fiecărei litere în ambele cuvinte și compară

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Sortare**:
   - Sortează ambele string-uri
   - Compară string-urile sortate
2. **Metoda 2 - Hash Map pentru frecvențe**:
   - Numără frecvența fiecărei litere în primul string
   - Scade frecvența pentru al doilea string
   - Dacă toate frecvențele sunt 0, sunt anagrame

**Complexitate:** O(n log n) timp cu sortare, O(n) timp cu hash map
