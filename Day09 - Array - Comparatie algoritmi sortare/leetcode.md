# Probleme LeetCode - Day 09: Comparație Algoritmi Sortare

## 🎯 Problema Recomandată: Maximum Product of Three Numbers (LeetCode 628)

### 📖 Descrierea Problemei
Găsește produsul maxim a trei numere dintr-un array.

**Exemplu:**
- Input: `nums = [1,2,3,4]`
- Output: `24` (2 * 3 * 4)

### 🌍 Paralele cu Viața Reală

**Analogia: Alegere trei produse pentru profit maxim**

Ai un magazin cu produse la prețuri diferite. Vrei să alegi trei produse care, vândute împreună, să-ți aducă profit maxim.

**Cum ai rezolva problema reală:**
1. **Opțiunea 1**: Sortezi prețurile (folosind orice algoritm de sortare)
   - Apoi calculezi produsul celor trei cele mai mari
   - Dar atenție: dacă ai numere negative, produsul a două negative și unul pozitiv poate fi mai mare!
2. **Opțiunea 2**: Găsești direct cele trei maxime și cele două minime (fără sortare completă)
   - Compară produsul: `max1 * max2 * max3` cu `min1 * min2 * max1`
   - Alege maximul dintre ele

**Exemplu concret:**
- Prețuri: [-10, -5, 1, 2, 3]
- Produsul celor trei maxime: 1 * 2 * 3 = 6
- Produsul a două minime și un maxim: (-10) * (-5) * 3 = 150
- Răspuns: 150 (mai mare!)

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Sortare completă**:
   - Sortează array-ul (folosește Quick Sort sau Merge Sort)
   - Compară `nums[n-1] * nums[n-2] * nums[n-3]` cu `nums[0] * nums[1] * nums[n-1]`
   - Returnează maximul
2. **Metoda 2 - Fără sortare completă**:
   - Găsește cele trei maxime și cele două minime într-o singură parcurgere
   - Compară produsele și returnează maximul

**Complexitate:** O(n log n) cu sortare, O(n) fără sortare completă

---

## 🎯 Problema Suplimentară: Array Partition (LeetCode 561)

### 📖 Descrierea Problemei
Împarte array-ul în n/2 perechi și maximizează suma minimelor din fiecare pereche.

**Exemplu:**
- Input: `nums = [1,4,3,2]`
- Output: `4` (perechile: (1,2) și (3,4), suma minimelor: 1 + 3 = 4)

### 🌍 Paralele cu Viața Reală

**Analogia: Formare echipe pentru competiție**

Ai un număr par de jucători cu skill-uri diferite și vrei să formezi echipe de câte doi. Vrei să maximizezi suma skill-urilor celui mai slab jucător din fiecare echipă.

**Cum ai rezolva problema reală:**
1. Sortează jucătorii după skill (folosind orice algoritm de sortare)
2. Formează perechi cu jucătorii adiacenți în lista sortată
3. Suma minimelor din fiecare pereche va fi maximă

**Exemplu concret:**
- Skill-uri: [1, 4, 3, 2]
- Sortat: [1, 2, 3, 4]
- Perechi: (1,2) și (3,4)
- Suma minimelor: 1 + 3 = 4

### 💡 Hinturi pentru Cod

1. **Sortează array-ul** (folosește algoritmul preferat: Quick Sort, Merge Sort, etc.)
2. **Formează perechi** cu elementele de la indici 0-1, 2-3, 4-5, etc.
3. **Adună minimul** din fiecare pereche
4. **Returnează suma**

**Complexitate:** O(n log n) timp (sortare), O(1) spațiu
