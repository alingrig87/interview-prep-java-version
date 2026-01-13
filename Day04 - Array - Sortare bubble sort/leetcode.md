# Probleme LeetCode - Day 04: Sortare Bubble Sort

## 🎯 Problema Recomandată: Sort Array By Parity (LeetCode 905)

### 📖 Descrierea Problemei
Sortează un array astfel încât toate numerele pare să fie înaintea tuturor numerelor impare. Ordinea numerelor pare și impare nu contează.

**Exemplu:**
- Input: `nums = [3,1,2,4]`
- Output: `[2,4,3,1]` sau `[4,2,1,3]` (orice permutare validă)

### 🌍 Paralele cu Viața Reală

**Analogia: Separare studenți pe gen în clasă**

Ai o clasă cu băieți și fete și vrei să-i așezi astfel încât toate fetele să fie în față și toți băieții în spate. Nu contează ordinea între fete sau între băieți.

**Cum ai rezolva problema reală:**
1. Ai o listă de studenți (array)
2. Parcurgi lista și identifici fetele (numere pare) și băieții (numere impare)
3. Folosești o abordare similară cu Bubble Sort: compară elemente adiacente
4. Dacă un număr impar vine înaintea unui număr par, le schimbi
5. Continuă procesul până când toate numerele pare sunt în față

**Exemplu concret:**
- Lista inițială: [băiat, băiat, fată, fată]
- Compară primele două: băiat-băiat → OK
- Compară următoarele: băiat-fată → schimbă → [băiat, fată, băiat, fată]
- Continuă procesul până obții: [fată, fată, băiat, băiat]

### 💡 Hinturi pentru Cod

1. **Folosește Bubble Sort modificat**:
   - Parcurge array-ul cu două loop-uri imbricate
   - Compară elemente adiacente `nums[j]` și `nums[j+1]`
   - Dacă `nums[j]` este impar și `nums[j+1]` este par, schimbă-le
2. **Sau folosește Two Pointers**:
   - Un pointer la început (pentru pare)
   - Un pointer la sfârșit (pentru impare)
   - Schimbă când găsești impar în față și par în spate

**Complexitate:** O(n²) timp cu Bubble Sort, O(n) cu Two Pointers

---

## 🎯 Problema Suplimentară: Squares of a Sorted Array (LeetCode 977)

### 📖 Descrierea Problemei
Având un array sortat de numere (poate conține negative), returnează array-ul pătratelor sortate.

**Exemplu:**
- Input: `nums = [-4,-1,0,3,10]`
- Output: `[0,1,9,16,100]` (pătratele sortate)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul distanțe de la un punct central**

Imaginează-ți că ai un oraș cu clădiri la distanțe diferite de centru (unele în stânga, negative, unele în dreapta, pozitive). Vrei să calculezi pătratul distanțelor (pentru a elimina semnul) și să le sortezi.

**Cum ai rezolva problema reală:**
1. Calculează pătratul fiecărui număr (elimină semnul)
2. Sortează rezultatele folosind Bubble Sort sau alt algoritm
3. Returnează array-ul sortat

### 💡 Hinturi pentru Cod

1. **Calculează pătratele** tuturor elementelor într-un array nou
2. **Sortează array-ul** folosind Bubble Sort
3. **Returnează array-ul sortat**

**Complexitate:** O(n²) timp cu Bubble Sort (mai târziu vei învăța algoritmi mai eficienți)
