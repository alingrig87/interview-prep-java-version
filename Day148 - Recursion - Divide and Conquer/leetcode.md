# Probleme LeetCode - Day 148: Recursion - Divide and Conquer

## 🎯 Problema Recomandată: Merge Sort (varianta recursivă)

### 📖 Descrierea Problemei
Sortează un array folosind Merge Sort (divide and conquer recursiv).

**Exemplu:**
- Input: `nums = [5,2,3,1]`
- Output: `[1,2,3,5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dosare folosind divide et impera**

Ai o grămadă de dosare neorganizate și vrei să le sortezi folosind strategia "divide et impera": împarți dosarele în grupuri mai mici, le sortezi separat, apoi le combini.

**Cum ai rezolva problema reală:**
1. **Divide**: Împarți array-ul în două jumătăți egale
2. **Conquer**: Sortează recursiv fiecare jumătate
3. **Combine**: Fuzionează cele două jumătăți sortate într-una singură sortată
4. Continuă recursiv până când fiecare jumătate are un singur element (deja sortată)

**Exemplu concret:**
- Array: [5, 2, 3, 1]
- Divide: [5, 2] și [3, 1]
- Conquer: [2, 5] și [1, 3]
- Combine: [1, 2, 3, 5]

### 💡 Hinturi pentru Cod

1. **Folosește Divide and Conquer**:
   - Funcție `mergeSort(arr, left, right)`:
     - Base case: dacă `left >= right`, returnează (array-ul are un singur element)
     - `mid = (left + right) / 2`
     - Apelează recursiv `mergeSort(arr, left, mid)` și `mergeSort(arr, mid+1, right)`
     - Fuzionează cele două părți sortate folosind funcția `merge`

**Complexitate:** O(n log n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Quick Sort (varianta recursivă)

### 📖 Descrierea Problemei
Sortează un array folosind Quick Sort (divide and conquer recursiv).

**Exemplu:**
- Input: `nums = [5,2,3,1]`
- Output: `[1,2,3,5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dosare folosind pivot**

Similar cu Merge Sort, dar folosești un pivot pentru a împărți dosarele.

**Cum ai rezolva problema reală:**
1. **Divide**: Alege un pivot și partitionează array-ul (elemente < pivot la stânga, > pivot la dreapta)
2. **Conquer**: Sortează recursiv partea stângă și dreaptă
3. Pivot-ul este deja în poziția corectă

### 💡 Hinturi pentru Cod

1. **Folosește Divide and Conquer**:
   - Funcție `quickSort(arr, left, right)`:
     - Base case: dacă `left >= right`, returnează
     - Alege pivot și partitionează
     - Apelează recursiv pentru partea stângă și dreaptă

**Complexitate:** O(n log n) timp în medie, O(n²) în cel mai rău caz, O(log n) spațiu
