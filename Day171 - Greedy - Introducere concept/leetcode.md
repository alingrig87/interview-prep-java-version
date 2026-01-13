# Probleme LeetCode - Day 171: Greedy - Introducere Concept

## 🎯 Problema Recomandată: Assign Cookies (LeetCode 455)

### 📖 Descrierea Problemei
Distribuie cookie-uri copiilor astfel încât să maximizezi numărul de copii mulțumiți (greedy).

**Exemplu:**
- Input: `g = [1,2,3]`, `s = [1,1]`
- Output: `1` (poți mulțumi doar 1 copil)

### 🌍 Paralele cu Viața Reală

**Analogia: Distribuire cookie-uri copiilor**

Ai copii cu niveluri de mulțumire și cookie-uri cu dimensiuni. Vrei să maximizezi numărul de copii mulțumiți.

**Cum ai rezolva problema reală:**
1. Strategie greedy: sortează copiii și cookie-urile
2. Pentru fiecare copil, încearcă să-i dai cel mai mic cookie care îl mulțumește
3. Dacă cookie-ul este suficient de mare, îl dai copilului și treci la următorul
4. Dacă nu, treci la următorul cookie mai mare

**Exemplu concret:**
- Copii: [1, 2, 3] (niveluri de mulțumire)
- Cookie-uri: [1, 1] (dimensiuni)
- Sortează: g = [1, 2, 3], s = [1, 1]
- Copil 1 (nevoie 1): cookie 1 (dimensiune 1) → mulțumit ✓
- Copil 2 (nevoie 2): cookie 1 (dimensiune 1) → nu mulțumește ✗
- Rezultat: 1 copil mulțumit

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - Sortează `g` și `s`
   - Pentru fiecare copil, găsește cel mai mic cookie care îl mulțumește
   - Dacă găsești, incrementează contorul și treci la următorul cookie

**Complexitate:** O(n log n + m log m) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Lemonade Change (LeetCode 860)

### 📖 Descrierea Problemei
Verifică dacă poți da rest corect folosind doar bancnote de 5, 10, 20 (greedy).

**Exemplu:**
- Input: `bills = [5,5,5,10,20]`
- Output: `true` (poți da rest corect)

### 🌍 Paralele cu Viața Reală

**Analogia: Gestionare rest la o tarabă**

Ai doar bancnote de 5, 10, 20 și vrei să verifici dacă poți da rest corect pentru toate tranzacțiile.

**Cum ai rezolva problema reală:**
1. Strategie greedy: preferă să dai rest cu bancnote mai mari când este posibil
2. Păstrează numărul de bancnote de 5 și 10
3. Pentru fiecare tranzacție, verifici dacă poți da rest

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - Păstrează `count5` și `count10`
   - Pentru fiecare bill: dacă este 5, incrementează count5
   - Dacă este 10, verifică dacă ai 5, apoi decrementează count5 și incrementează count10
   - Dacă este 20, preferă să dai 10+5, altfel 5+5+5

**Complexitate:** O(n) timp, O(1) spațiu
