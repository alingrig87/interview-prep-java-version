# Probleme LeetCode - Day 07: Sortare Merge Sort

## 🎯 Problema Recomandată: Merge Sorted Array (LeetCode 88)

### 📖 Descrierea Problemei
Fuzionează două array-uri sortate într-unul singur, păstrând ordinea sortată. Primul array are suficient spațiu pentru ambele.

**Exemplu:**
- Input: `nums1 = [1,2,3,0,0,0]`, `m = 3`, `nums2 = [2,5,6]`, `n = 3`
- Output: `[1,2,2,3,5,6]`

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare două liste de clienți sortate**

Ai două liste de clienți sortate alfabetic și vrei să le combini într-o singură listă sortată. Prima listă are spațiu suficient pentru ambele.

**Cum ai rezolva problema reală:**
1. Ai două liste sortate: Lista1 = [Ana, Bogdan, Cristian] și Lista2 = [Bogdan, Elena, Florin]
2. Folosești logica Merge Sort: compară primele elemente din fiecare listă
3. Alege elementul mai mic și îl adaugi în lista finală
4. Continuă până când ambele liste sunt epuizate
5. Rezultat: [Ana, Bogdan, Bogdan, Cristian, Elena, Florin]

**Exemplu concret:**
- Compară "Ana" (Lista1) cu "Bogdan" (Lista2) → adaugi "Ana"
- Compară "Bogdan" (Lista1) cu "Bogdan" (Lista2) → adaugi "Bogdan" din Lista1
- Continuă procesul

### 💡 Hinturi pentru Cod

1. **Folosește logica Merge din Merge Sort**:
   - Compară elementele de la sfârșitul array-urilor (pentru a evita suprascrierea)
   - Folosește trei pointeri: unul pentru `nums1`, unul pentru `nums2`, unul pentru poziția de scriere
   - Scrie de la sfârșit la început în `nums1`
2. **Algoritm**:
   - Compară `nums1[i]` cu `nums2[j]`
   - Pune elementul mai mare la poziția `k` (sfârșitul `nums1`)
   - Decrementează pointerii corespunzători

**Complexitate:** O(m+n) timp, O(1) spațiu (dacă scrii de la sfârșit)

---

## 🎯 Problema Suplimentară: Sort an Array (LeetCode 912)

### 📖 Descrierea Problemei
Sortează un array folosind Merge Sort (sau alt algoritm de sortare).

**Exemplu:**
- Input: `nums = [5,2,3,1]`
- Output: `[1,2,3,5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dosare în arhivă**

Ai o grămadă de dosare neorganizate și vrei să le sortezi cronologic. Folosești strategia "divide et impera": împarți dosarele în grupuri mai mici, le sortezi separat, apoi le combini.

**Cum ai rezolva problema reală:**
1. **Divide**: Împarți dosarele în două grupuri egale
2. **Conquer**: Sortează fiecare grup (recursiv sau manual)
3. **Merge**: Combină cele două grupuri sortate într-unul singur sortat
4. Continuă până când toate dosarele sunt sortate

### 💡 Hinturi pentru Cod

1. **Implementează Merge Sort**:
   - Funcție `mergeSort(arr, left, right)`
   - Dacă `left >= right`, returnează (array-ul are un singur element)
   - Calculează `mid = (left + right) / 2`
   - Apelează recursiv pentru `[left, mid]` și `[mid+1, right]`
   - Fuzionează cele două părți sortate folosind funcția `merge`

**Complexitate:** O(n log n) timp, O(n) spațiu
