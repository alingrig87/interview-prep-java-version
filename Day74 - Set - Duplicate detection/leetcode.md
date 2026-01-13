# Probleme LeetCode - Day 74: Set - Duplicate Detection

## 🎯 Problema Recomandată: Find All Duplicates in an Array (LeetCode 442)

### 📖 Descrierea Problemei
Găsește toate duplicatele dintr-un array unde fiecare element apare de 1 sau 2 ori.

**Exemplu:**
- Input: `nums = [4,3,2,7,8,2,3,1]`
- Output: `[2,3]` (elementele care apar de 2 ori)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produse duplicate în inventar**

Ai un inventar cu produse numerotate de la 1 la n, dar unele produse apar de două ori (duplicate). Vrei să găsești toate produsele duplicate.

**Cum ai rezolva problema reală:**
1. Ai produse: [4, 3, 2, 7, 8, 2, 3, 1]
2. Metoda 1 - Hash Set:
   - Parcurgi produsele și pentru fiecare, verifici dacă este deja în set
   - Dacă da, este duplicat
   - Dacă nu, îl adaugi în set
3. Metoda 2 - Marking (fără spațiu extra):
   - Folosești semnul elementelor pentru a marca elementele văzute
   - Dacă un element este deja marcat, este duplicat

**Exemplu concret:**
- Produse: [4, 3, 2, 7, 8, 2, 3, 1]
- Set: {}
- Produs 4: nu e în set → adaugă {4}
- Produs 3: nu e în set → adaugă {4, 3}
- Produs 2: nu e în set → adaugă {4, 3, 2}
- Produs 7: nu e în set → adaugă {4, 3, 2, 7}
- Produs 8: nu e în set → adaugă {4, 3, 2, 7, 8}
- Produs 2: este în set → duplicat!
- Produs 3: este în set → duplicat!
- Rezultat: [2, 3]

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Hash Set**:
   - `set`: set pentru elemente văzute
   - `result`: listă pentru duplicate
   - Pentru fiecare element, dacă este în set, adaugă-l la result
   - Altfel, adaugă-l în set
2. **Metoda 2 - Marking**:
   - Pentru fiecare element, folosește `abs(nums[i]) - 1` ca index
   - Dacă `nums[index]` este negativ, elementul este duplicat
   - Altfel, marchează-l negativ

**Complexitate:** O(n) timp, O(n) spațiu cu Set, O(1) cu marking

---

## 🎯 Problema Suplimentară: Find the Duplicate Number (LeetCode 287)

### 📖 Descrierea Problemei
Găsește numărul duplicat dintr-un array de n+1 elemente cu valori în [1, n].

**Exemplu:**
- Input: `nums = [1,3,4,2,2]`
- Output: `2` (numărul duplicat)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire student duplicat în clasă**

Ai o clasă cu n+1 studenți, dar locurile sunt numerotate de la 1 la n. Un student ocupă un loc deja ocupat (duplicat). Vrei să găsești numărul locului duplicat.

**Cum ai rezolva problema reală:**
1. Metoda 1 - Hash Set: păstrează locurile văzute, primul duplicat găsit
2. Metoda 2 - Floyd's Cycle Detection: tratează array-ul ca un linked list cu ciclu

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Hash Set**:
   - Parcurge array-ul și verifică dacă elementul este deja în set
   - Dacă da, este duplicatul
2. **Metoda 2 - Floyd's Cycle** (mai eficient):
   - Tratează `nums[i]` ca pointer către următorul element
   - Găsește punctul de întâlnire al ciclului
   - Găsește începutul ciclului (duplicatul)

**Complexitate:** O(n) timp, O(1) spațiu cu Floyd's Cycle
