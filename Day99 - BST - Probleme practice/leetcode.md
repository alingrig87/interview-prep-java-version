# Probleme LeetCode - Day 99: BST - Probleme Practice

## 🎯 Problema Recomandată: Closest Binary Search Tree Value (LeetCode 270)

### 📖 Descrierea Problemei
Găsește valoarea cea mai apropiată de o valoare țintă într-un BST.

**Exemplu:**
- Input: `root = [4,2,5,1,3]`, `target = 3.714286`
- Output: `4` (valoarea cea mai apropiată de 3.714286)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produs cu preț cel mai apropiat de un buget**

Ai o bibliotecă sortată (BST) și vrei să găsești produsul cu prețul cel mai apropiat de un buget dat.

**Cum ai rezolva problema reală:**
1. Compară target-ul cu rădăcina
2. Dacă target < rădăcină, valoarea cea mai apropiată este fie rădăcina, fie ceva din stânga
3. Dacă target > rădăcină, valoarea cea mai apropiată este fie rădăcina, fie ceva din dreapta
4. Continuă recursiv și actualizează valoarea cea mai apropiată

**Exemplu concret:**
- BST: 4
       / \
      2   5
     / \
    1   3
- Target: 3.7
- Compară: 3.7 > 4? Nu → 3.7 < 4 → continuă în stânga
- Compară: 3.7 > 2? Da → continuă în dreapta
- Compară: 3.7 > 3? Da → continuă în dreapta (NULL)
- Cea mai apropiată: min(|4-3.7|, |3-3.7|) = min(0.3, 0.7) = 0.3 → 4

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Actualizare Minimă**:
   - Pentru fiecare nod, calculează diferența absolută cu target
   - Actualizează valoarea cea mai apropiată dacă diferența este mai mică
   - Continuă în subarborele relevant (stânga sau dreapta)

**Complexitate:** O(h) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Two Sum IV - Input is a BST (LeetCode 653)

### 📖 Descrierea Problemei
Verifică dacă există două noduri într-un BST a căror sumă este egală cu target.

**Exemplu:**
- Input: `root = [5,3,6,2,4,null,7]`, `k = 9`
- Output: `true` (5 + 4 = 9 sau 3 + 6 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire două produse cu preț total fix**

Ai o bibliotecă sortată (BST) și vrei să verifici dacă există două produse care împreună costă exact o sumă țintă.

**Cum ai rezolva problema reală:**
1. Metoda 1: Parcurge BST în inorder și folosește Two Pointers
2. Metoda 2: Parcurge BST și folosește Hash Set pentru a verifica complementul

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Inorder + Two Pointers**:
   - Parcurge BST în inorder (array sortat)
   - Folosește Two Pointers pentru a găsi perechea
2. **Metoda 2 - Hash Set**:
   - Parcurge BST și pentru fiecare nod, verifică dacă `target - val` este în set
   - Dacă da, returnează true
   - Altfel, adaugă valoarea în set

**Complexitate:** O(n) timp, O(n) spațiu

