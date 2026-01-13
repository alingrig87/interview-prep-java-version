# Probleme LeetCode - Day 39: Linked List - Merge Two Sorted Lists

## 🎯 Problema Recomandată: Merge Two Sorted Lists (LeetCode 21)

### 📖 Descrierea Problemei
Fuzionează două liste simplu înlănțuite sortate într-una singură sortată.

**Exemplu:**
- Input: `list1 = [1,2,4]`, `list2 = [1,3,4]`
- Output: `[1,1,2,3,4,4]` (listă sortată fuzionată)

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare două liste de clienți sortate**

Ai două liste de clienți sortate alfabetic și vrei să le combini într-o singură listă sortată.

**Cum ai rezolva problema reală:**
1. Ai două liste sortate: Lista1 = [Ana, Bogdan, Cristian], Lista2 = [Ana, Elena, Florin]
2. Compară primele elemente din fiecare listă
3. Alege elementul mai mic (sau primul dacă sunt egale) și adaugă-l la lista finală
4. Continuă procesul până când ambele liste sunt epuizate
5. Rezultat: [Ana, Ana, Bogdan, Cristian, Elena, Florin]

**Exemplu concret:**
- Lista1: 1 → 2 → 4
- Lista2: 1 → 3 → 4
- Compară: 1 == 1 → adaugă 1 din Lista1
- Compară: 2 > 1 → adaugă 1 din Lista2
- Compară: 2 < 3 → adaugă 2 din Lista1
- Continuă...

### 💡 Hinturi pentru Cod

1. **Folosește un nod dummy** pentru a simplifica logica:
   - `dummy = new Node(0)`, `curr = dummy`
   - Cât timp `list1 != NULL && list2 != NULL`:
     - Dacă `list1->val <= list2->val`, `curr->next = list1`, `list1 = list1->next`
     - Altfel, `curr->next = list2`, `list2 = list2->next`
     - `curr = curr->next`
   - Conectează restul listei neepuizate
   - Returnează `dummy->next`

**Complexitate:** O(m+n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Merge k Sorted Lists (LeetCode 23) - varianta simplificată

### 📖 Descrierea Problemei
Fuzionează k liste simplu înlănțuite sortate într-una singură sortată.

**Exemplu:**
- Input: `lists = [[1,4,5],[1,3,4],[2,6]]`
- Output: `[1,1,2,3,4,4,5,6]`

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare multiple liste de clienți sortate**

Ai mai multe liste de clienți sortate și vrei să le combini într-una singură.

**Cum ai rezolva problema reală:**
1. Metoda 1: Fuzionează listele două câte două (folosește Merge Two Sorted Lists de mai multe ori)
2. Metoda 2: Compară primele elemente din toate listele și alege minimul (mai eficient cu Heap, vei învăța mai târziu)

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Fuzionează două câte două**:
   - Fuzionează prima listă cu a doua
   - Fuzionează rezultatul cu a treia
   - Continuă până când toate listele sunt fuzionate
2. **Metoda 2 - Divide and Conquer**:
   - Împarte listele în două grupuri
   - Fuzionează recursiv fiecare grup
   - Fuzionează cele două grupuri rezultate

**Complexitate:** O(kn) timp cu metoda 1, O(n log k) cu divide and conquer
