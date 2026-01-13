# Probleme LeetCode - Day 68: Hash Table - Grouping Problems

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

## 🎯 Problema Suplimentară: Group Shifted Strings (LeetCode 249)

### 📖 Descrierea Problemei
Grupează string-uri care pot fi obținute prin shiftarea caracterelor cu aceeași valoare.

**Exemplu:**
- Input: `strings = ["abc","bcd","acef","xyz","az","ba","a","z"]`
- Output: `[["abc","bcd","xyz"],["acef"],["az","ba"],["a","z"]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Gruparea mesajelor criptate cu același shift**

Ai mesaje criptate folosind Caesar cipher (shift de litere) și vrei să grupezi mesajele care folosesc același pattern de shift.

**Cum ai rezolva problema reală:**
1. Pentru fiecare string, calculează diferențele între caractere consecutive
2. String-urile cu aceleași diferențe sunt în același grup
3. Folosești hash map pentru a grupa după pattern-ul de diferențe

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map cu pattern de diferențe**:
   - Pentru fiecare string, calculează diferențele între caractere consecutive
   - `map[pattern] = listă de string-uri cu același pattern`
   - Returnează toate valorile din map

**Complexitate:** O(n*k) timp, O(n*k) spațiu
