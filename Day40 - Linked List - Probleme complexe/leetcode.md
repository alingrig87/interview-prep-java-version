# Probleme LeetCode - Day 40: Linked List - Probleme Complexe

## 🎯 Problema Recomandată: Copy List with Random Pointer (LeetCode 138)

### 📖 Descrierea Problemei
Creează o copie profundă a unei liste simplu înlănțuite unde fiecare nod are un pointer `next` și un pointer `random`.

**Exemplu:**
- Input: `head = [[7,null],[13,0],[11,4],[10,2],[1,0]]`
- Output: o copie nouă a listei cu aceleași legături

### 🌍 Paralele cu Viața Reală

**Analogia: Copiere lanț de persoane cu legături speciale**

Ai un lanț de persoane unde fiecare persoană are:
- O legătură normală către următoarea persoană
- O legătură specială (random) către o altă persoană din lanț

Vrei să creezi o copie exactă a acestui lanț, păstrând toate legăturile.

**Cum ai rezolva problema reală:**
1. Ai lanțul original: Persoana1 → Persoana2 → Persoana3
   - Persoana1.random → Persoana3
   - Persoana2.random → Persoana1
2. Metoda 1 - Hash Map:
   - Creează noduri noi și le păstrezi într-un hash map (original → copie)
   - Parcurge din nou și setează legăturile random folosind hash map-ul
3. Metoda 2 - Intercalare:
   - Inserează noduri noi între nodurile originale
   - Setează legăturile random
   - Separe cele două liste

**Exemplu concret:**
- Original: 7 → 13 → 11 → 10 → 1
- Creează copii: 7' → 13' → 11' → 10' → 1'
- Setează random pointers folosind hash map

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Hash Map**:
   - Parcurge lista și creează noduri noi, păstrând maparea în hash map
   - Parcurge din nou și setează `next` și `random` folosind hash map
2. **Metoda 2 - Intercalare**:
   - Inserează noduri noi între nodurile originale
   - Setează `random` pentru nodurile noi
   - Separe cele două liste

**Complexitate:** O(n) timp, O(n) spațiu cu hash map, O(1) cu intercalare

---

## 🎯 Problema Suplimentară: Flatten a Multilevel Doubly Linked List (LeetCode 430)

### 📖 Descrierea Problemei
Aplatizează o listă dublu înlănțuită multinivel într-o listă simplă.

**Exemplu:**
- Input: `head = [1,2,3,4,5,6,null,null,null,7,8,9,10,null,null,11,12]`
- Output: `[1,2,3,7,8,11,12,9,10,4,5,6]`

### 🌍 Paralele cu Viața Reală

**Analogia: Aplatizare structură ierarhică**

Ai o structură ierarhică (de exemplu, un meniu cu submeniuri) și vrei să o aplatizezi într-o listă liniară.

**Cum ai rezolva problema reală:**
1. Parcurge lista și când găsești un nod cu `child`:
   - Salvează `next`-ul nodului curent
   - Conectează `child` la `next`
   - Aplatizează recursiv sublista `child`
   - Reconectează la `next` salvat

### 💡 Hinturi pentru Cod

1. **Folosește recursie sau iterație**:
   - Pentru fiecare nod, dacă are `child`:
     - Aplatizează sublista `child`
     - Conectează sublista aplatizată la `next`
   - Continuă cu următorul nod

**Complexitate:** O(n) timp, O(1) spațiu (iterativ) sau O(depth) spațiu (recursiv)
