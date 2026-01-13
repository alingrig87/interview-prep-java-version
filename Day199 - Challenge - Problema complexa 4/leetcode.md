# Probleme LeetCode - Day 199: Challenge - Problema Complexă 4

## 🎯 Problema Recomandată: Merge k Sorted Lists (LeetCode 23)

### 📖 Descrierea Problemei
Fuzionează k liste sortate într-una singură sortată (combină Linked Lists, Heap, și Divide and Conquer).

**Exemplu:**
- Input: `lists = [[1,4,5],[1,3,4],[2,6]]`
- Output: `[1,1,2,3,4,4,5,6]`

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare k liste de clienți sortate**

Ai k liste de clienți sortate alfabetic și vrei să le combini într-o singură listă sortată.

**Cum ai rezolva problema reală:**
1. Combină Linked Lists (structură), Heap (sortare), și Divide and Conquer (optimizare):
   - **Metoda 1 - Heap**: Folosești Min Heap pentru a menține primul element nevizitat din fiecare listă
   - **Metoda 2 - Divide and Conquer**: Fuzionează listele în perechi recursiv

**Exemplu concret:**
- Liste: Lista1 = [1, 4, 5], Lista2 = [1, 3, 4], Lista3 = [2, 6]
- Heap: [1 (lista1), 1 (lista2), 2 (lista3)]
- Elimină 1 (lista1), adaugă 4 → [1 (lista2), 2 (lista3), 4 (lista1)]
- Continuă...

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Heap**:
   - Min Heap păstrează (valoare, index_listă, index_element)
   - Adaugă primul element din fiecare listă
   - Cât timp heap-ul nu este gol:
     - Elimină minimul și adaugă-l la rezultat
     - Adaugă următorul element din lista corespunzătoare (dacă există)

2. **Metoda 2 - Divide and Conquer**:
   - Fuzionează listele în perechi recursiv
   - `mergeKLists(lists) = merge(mergeKLists(left), mergeKLists(right))`

**Complexitate:** O(n log k) timp cu Heap, O(n log k) timp cu Divide and Conquer, O(k) spațiu

---

## 🎯 Problema Suplimentară: Reverse Nodes in k-Group (LeetCode 25)

### 📖 Descrierea Problemei
Inversează nodurile în grupuri de k într-o listă simplu înlănțuită.

**Exemplu:**
- Input: `head = [1,2,3,4,5]`, `k = 2`
- Output: `[2,1,4,3,5]` (nodurile sunt inversate în grupuri de 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Inversare persoane în grupuri**

Similar cu Reverse Linked List, dar inversezi în grupuri de k.

**Cum ai rezolva problema reală:**
1. Combină Linked Lists cu Recursion:
   - Inversează primele k noduri
   - Apelează recursiv pentru restul listei

### 💡 Hinturi pentru Cod

1. **Folosește Recursion**:
   - Funcție helper inversează k noduri
   - Apelează recursiv pentru restul listei

**Complexitate:** O(n) timp, O(n/k) spațiu
