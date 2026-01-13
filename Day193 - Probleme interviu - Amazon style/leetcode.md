# Probleme LeetCode - Day 193: Probleme Interviu - Amazon Style

## 🎯 Problema Recomandată: Group Anagrams (LeetCode 49)

### 📖 Descrierea Problemei
Grupează string-uri care sunt anagrame (problemă frecventă la Amazon).

**Exemplu:**
- Input: `strs = ["eat","tea","tan","ate","nat","bat"]`
- Output: `[["bat"],["nat","tan"],["ate","eat","tea"]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Grupare produse după caracteristici comune**

Ai produse și vrei să le grupezi după anumite caracteristici comune (anagrame = aceleași litere, ordine diferită).

**Cum ai rezolva problema reală:**
1. Folosești Hash Map:
   - Pentru fiecare string, sortează caracterele pentru a obține o cheie
   - String-urile cu aceeași cheie sunt anagrame
   - Grupează string-urile după cheie

**Exemplu concret:**
- strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
- "eat" → sort → "aet" → map["aet"] = ["eat"]
- "tea" → sort → "aet" → map["aet"] = ["eat", "tea"]
- "tan" → sort → "ant" → map["ant"] = ["tan"]
- Continuă...
- Rezultat: [["eat","tea","ate"], ["tan","nat"], ["bat"]]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map**:
   - `map`: hash map pentru `{sorted_string: [original_strings]}`
   - Pentru fiecare string:
     - Sortează caracterele pentru a obține cheia
     - Adaugă string-ul la lista corespunzătoare cheii
   - Returnează toate valorile din map

**Complexitate:** O(n * k log k) timp, O(n * k) spațiu, unde k = lungimea medie a string-urilor

---

## 🎯 Problema Suplimentară: Top K Frequent Elements (LeetCode 347)

### 📖 Descrierea Problemei
Găsește cele k elemente cele mai frecvente (combină Hash Map și Heap).

**Exemplu:**
- Input: `nums = [1,1,1,2,2,3]`, `k = 2`
- Output: `[1,2]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produsele cele mai vândute**

Combină Hash Map (frecvențe) cu Heap (sortare).

**Cum ai rezolva problema reală:**
1. Numără frecvențele cu Hash Map
2. Folosești Min Heap de dimensiune k pentru a păstra cele k cele mai frecvente

### 💡 Hinturi pentru Cod

1. **Combină Hash Map și Heap**:
   - Numără frecvențele
   - Min Heap de dimensiune k

**Complexitate:** O(n log k) timp, O(n) spațiu
