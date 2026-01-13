# Probleme LeetCode - Day 06: Sortare Insertion Sort

## 🎯 Problema Recomandată: Insert into a Sorted Array (LeetCode 35 - varianta)

### 📖 Descrierea Problemei
Inserează un element într-un array sortat și menține ordinea sortată.

**Exemplu:**
- Input: `nums = [1,3,5,6]`, `target = 2`
- Output: `[1,2,3,5,6]` (poziția de inserare este 1)

### 🌍 Paralele cu Viața Reală

**Analogia: Inserare carte în bibliotecă sortată**

Ai o bibliotecă cu cărți sortate alfabetic pe raft. Vrei să adaugi o carte nouă în poziția corectă pentru a menține ordinea.

**Cum ai rezolva problema reală:**
1. Ai cărțile sortate pe raft: [A, C, E, G]
2. Vrei să adaugi cartea B
3. Parcurgi de la sfârșit: G → E → C → A
4. Când găsești o carte care vine înaintea cărții tale (A < B), știi că B trebuie după A
5. Muți toate cărțile de la poziția găsită la dreapta și inserezi cartea B

**Exemplu concret:**
- Raft inițial: [A, C, E, G]
- Adaugi B: [A, B, C, E, G]
- B este inserat între A și C

### 💡 Hinturi pentru Cod

1. **Folosește Insertion Sort logic**:
   - Parcurge array-ul de la sfârșit la început
   - Mută elementele mai mari decât `target` cu o poziție la dreapta
   - Când găsești poziția corectă, inserează `target`
2. **Sau găsește doar poziția** (fără inserare efectivă):
   - Parcurge și găsește primul index unde `nums[i] >= target`

**Complexitate:** O(n) timp pentru găsirea poziției, O(n) pentru inserare

---

## 🎯 Problema Suplimentară: Sort Array By Parity II (LeetCode 922)

### 📖 Descrierea Problemei
Sortează un array astfel încât numerele pare să fie la indici pari și numerele impare la indici impari.

**Exemplu:**
- Input: `nums = [4,2,5,7]`
- Output: `[4,5,2,7]` sau `[2,5,4,7]` (orice soluție validă)

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare studenți pe gen și locuri**

Ai o clasă cu locuri numerotate (pare și impare). Vrei să așezi fetele pe locurile pare și băieții pe locurile impare.

**Cum ai rezolva problema reală:**
1. Identifici fetele (numere pare) și băieții (numere impare)
2. Folosești Insertion Sort pentru a plasa fiecare persoană în locul corect
3. Pentru fiecare poziție pară, cauți o fată disponibilă
4. Pentru fiecare poziție impară, cauți un băiat disponibil

### 💡 Hinturi pentru Cod

1. **Folosește Insertion Sort**:
   - Pentru fiecare poziție pară, dacă nu e număr par, cauți un număr par și îl inserezi
   - Similar pentru poziții impare
2. **Sau folosește Two Pointers**:
   - Un pointer pentru poziții pare, unul pentru impare
   - Schimbă elementele când sunt în poziții greșite

**Complexitate:** O(n²) timp cu Insertion Sort, O(n) cu Two Pointers
