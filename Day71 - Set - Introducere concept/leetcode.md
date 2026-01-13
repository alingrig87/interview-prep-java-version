# Probleme LeetCode - Day 71: Set - Introducere Concept

## 🎯 Problema Recomandată: Contains Duplicate (LeetCode 217)

### 📖 Descrierea Problemei
Verifică dacă un array conține duplicate folosind Set.

**Exemplu:**
- Input: `nums = [1,2,3,1]`
- Output: `true` (1 apare de două ori)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare duplicate într-o listă de contacte**

Ai o listă de contacte și vrei să verifici rapid dacă există duplicate (același nume de două ori). Folosești un set pentru a ține minte contactele văzute.

**Cum ai rezolva problema reală:**
1. Ai contacte: [Ana, Bogdan, Cristian, Ana]
2. Folosești un set (colecție de elemente unice) pentru a ține minte contactele văzute
3. Pentru fiecare contact, verifici dacă este deja în set
4. Dacă da, există duplicate
5. Dacă nu, adaugi contactul în set

**Exemplu concret:**
- Contacte: [1, 2, 3, 1]
- Set: {}
- Contact 1: nu e în set → adaugă {1}
- Contact 2: nu e în set → adaugă {1, 2}
- Contact 3: nu e în set → adaugă {1, 2, 3}
- Contact 1: este în set → duplicate găsit!

### 💡 Hinturi pentru Cod

1. **Folosește Hash Set**:
   - `set`: hash set pentru elemente văzute
   - Pentru fiecare element, dacă este în set, returnează `true`
   - Altfel, adaugă-l în set
   - Dacă ajungi la sfârșit, returnează `false`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Single Number (LeetCode 136)

### 📖 Descrierea Problemei
Găsește numărul care apare o singură dată într-un array unde toate celelalte numere apar de două ori.

**Exemplu:**
- Input: `nums = [2,2,1]`
- Output: `1` (apare o singură dată)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire student cu nume unic într-o clasă**

Ai o clasă unde fiecare nume apare de două ori (gemene), exceptând un nume care apare o singură dată. Vrei să găsești acel nume unic.

**Cum ai rezolva problema reală:**
1. Metoda 1 - Set: adaugi numerele în set, dacă există deja, le ștergi. Rămâne doar numărul unic
2. Metoda 2 - XOR: XOR toate numerele, rezultatul este numărul unic (mai eficient)

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Set**:
   - Pentru fiecare număr, dacă este în set, șterge-l
   - Altfel, adaugă-l
   - Rămâne un singur element în set
2. **Metoda 2 - XOR**:
   - XOR toate numerele, rezultatul este numărul unic

**Complexitate:** O(n) timp cu ambele metode, O(n) spațiu cu Set, O(1) cu XOR
