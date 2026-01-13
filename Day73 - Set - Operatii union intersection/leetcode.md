# Probleme LeetCode - Day 73: Set - Operații Union Intersection

## 🎯 Problema Recomandată: Intersection of Two Arrays II (LeetCode 350)

### 📖 Descrierea Problemei
Găsește intersecția a două array-uri, păstrând frecvențele (elementele comune cu frecvența minimă).

**Exemplu:**
- Input: `nums1 = [1,2,2,1]`, `nums2 = [2,2]`
- Output: `[2,2]` (elementul 2 apare de 2 ori în ambele)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produse comune în două inventare**

Ai două inventare și vrei să găsești produsele care sunt în ambele, păstrând cantitatea minimă din fiecare.

**Cum ai rezolva problema reală:**
1. Ai două inventare: [Produs1, Produs2, Produs2, Produs1] și [Produs2, Produs2]
2. Folosești hash map pentru a număra frecvențele în primul inventar
3. Pentru fiecare produs din al doilea inventar, dacă există în map și frecvența > 0, adaugi-l la rezultat și decrementezi frecvența

**Exemplu concret:**
- Inventar1: [1, 2, 2, 1] → frecvențe: {1: 2, 2: 2}
- Inventar2: [2, 2]
- Produs 2: există, frecvența 2 > 0 → adaugă, decrementează → {1: 2, 2: 1}
- Produs 2: există, frecvența 1 > 0 → adaugă, decrementează → {1: 2, 2: 0}
- Rezultat: [2, 2]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map pentru frecvențe**:
   - Numără frecvențele elementelor din primul array
   - Pentru fiecare element din al doilea array, dacă există în map și frecvența > 0, adaugă-l la rezultat și decrementează frecvența

**Complexitate:** O(n+m) timp, O(min(n,m)) spațiu

---

## 🎯 Problema Suplimentară: Union of Two Arrays (varianta simplificată)

### 📖 Descrierea Problemei
Găsește uniunea a două array-uri (toate elementele unice din ambele).

**Exemplu:**
- Input: `nums1 = [1,2,2,1]`, `nums2 = [2,2,3]`
- Output: `[1,2,3]` (toate elementele unice)

### 🌍 Paralele cu Viața Reală

**Analogia: Combinare două liste de contacte unice**

Ai două liste de contacte și vrei să le combini într-una singură, păstrând doar contactele unice.

**Cum ai rezolva problema reală:**
1. Folosești un set pentru a păstra toate elementele unice
2. Adaugi toate elementele din primul array în set
3. Adaugi toate elementele din al doilea array în set
4. Set-ul conține uniunea (toate elementele unice)

### 💡 Hinturi pentru Cod

1. **Folosește Set**:
   - Creează un set
   - Adaugă toate elementele din primul array
   - Adaugă toate elementele din al doilea array
   - Returnează elementele din set

**Complexitate:** O(n+m) timp, O(n+m) spațiu
