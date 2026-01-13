# Probleme LeetCode - Day 08: Sortare Quick Sort

## 🎯 Problema Recomandată: Kth Largest Element in an Array (LeetCode 215)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mare element dintr-un array nesortat.

**Exemplu:**
- Input: `nums = [3,2,1,5,6,4]`, `k = 2`
- Output: `5` (al doilea cel mai mare element)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire locul în clasament**

Ai o listă de scoruri la un concurs și vrei să găsești scorul celui de-al k-lea cel mai bun concurent (de exemplu, locul 2 = argint).

**Cum ai rezolva problema reală:**
1. Folosești logica Quick Sort: alege un pivot (de exemplu, ultimul element)
2. Partitionează lista: elemente mai mari decât pivot la stânga, mai mici la dreapta
3. Dacă pivot-ul este la poziția k-1, ai găsit răspunsul
4. Dacă pivot-ul este la o poziție mai mică, caută în partea stângă
5. Dacă pivot-ul este la o poziție mai mare, caută în partea dreaptă

**Exemplu concret:**
- Scoruri: [3, 2, 1, 5, 6, 4], k = 2 (al doilea cel mai mare)
- Pivot = 4: partitionare → [5, 6, 4, 3, 2, 1]
- Pivot-ul este la poziția 2, dar căutăm poziția 1 → continuă în partea stângă

### 💡 Hinturi pentru Cod

1. **Folosește Quick Select** (varianta Quick Sort):
   - Funcție `partition` care reorganizează array-ul în jurul unui pivot
   - Funcție `quickSelect` care:
     - Alege un pivot și partitionează
     - Dacă pivot-ul este la poziția `n-k`, returnează-l (al k-lea cel mai mare)
     - Altfel, continuă recursiv în partea corectă
2. **Partition logic**:
   - Alege ultimul element ca pivot
   - Mută toate elementele mai mari decât pivot la stânga
   - Pune pivot-ul în poziția corectă

**Complexitate:** O(n) timp în medie, O(n²) în cel mai rău caz

---

## 🎯 Problema Suplimentară: Sort Colors (LeetCode 75) - cu Quick Sort

### 📖 Descrierea Problemei
Sortează un array cu 0, 1, 2 folosind Quick Sort (sau Dutch National Flag).

**Exemplu:**
- Input: `nums = [2,0,2,1,1,0]`
- Output: `[0,0,1,1,2,2]`

### 🌍 Paralele cu Viața Reală

**Analogia: Sortare bile de culori cu Quick Sort**

Ai bile de trei culori și vrei să le sortezi rapid folosind strategia Quick Sort: alege un pivot și mută toate bilele mai mici la stânga, cele mai mari la dreapta.

**Cum ai rezolva problema reală:**
1. Alege un pivot (de exemplu, o bilă de culoare 1)
2. Mută toate bilele roșii (0) la stânga pivot-ului
3. Mută toate bilele albastre (2) la dreapta pivot-ului
4. Bilele albe (1) rămân în mijloc
5. Rezultat: [roșu, roșu, alb, alb, albastru, albastru]

### 💡 Hinturi pentru Cod

1. **Implementează Quick Sort**:
   - Funcție `partition` care separă elementele în jurul pivot-ului
   - Funcție `quickSort` care sortează recursiv
2. **Sau folosește Dutch National Flag** (mai eficient pentru 3 culori):
   - Trei pointeri: `low` (pentru 0), `mid` (pentru 1), `high` (pentru 2)
   - Parcurge și mută elementele în zonele corecte

**Complexitate:** O(n log n) timp cu Quick Sort, O(n) cu Dutch National Flag
