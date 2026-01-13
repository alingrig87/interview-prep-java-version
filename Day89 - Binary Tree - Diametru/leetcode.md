# Probleme LeetCode - Day 89: Binary Tree - Diametru

## 🎯 Problema Recomandată: Diameter of Binary Tree (LeetCode 543)

### 📖 Descrierea Problemei
Găsește diametrul unui arbore binar (cea mai lungă cale între oricare două noduri).

**Exemplu:**
- Input: `root = [1,2,3,4,5]`
- Output: `3` (diametrul este 3, calea 4-2-1-3 sau 5-2-1-3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai lungă cale într-un copac**

Ai un copac și vrei să găsești cea mai lungă cale între oricare două frunze (sau noduri).

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod, diametrul care trece prin acel nod = înălțimea subarborelui stâng + înălțimea subarborelui drept
2. Diametrul maxim este maximul dintre toate aceste diametre
3. Folosești recursie pentru a calcula înălțimile și a actualiza diametrul maxim

**Exemplu concret:**
- Arbore: 1
         / \
        2   3
       / \
      4   5
- Diametrul prin nodul 1: înălțime(2) + înălțime(3) = 2 + 1 = 3
- Diametrul prin nodul 2: înălțime(4) + înălțime(5) = 1 + 1 = 2
- Diametrul maxim: 3

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Calcul Înălțime**:
   - Funcție helper care returnează înălțimea și actualizează diametrul maxim
   - Pentru fiecare nod, diametrul = înălțime stânga + înălțime dreapta
   - Actualizează diametrul maxim global

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Binary Tree Maximum Path Sum (LeetCode 124)

### 📖 Descrierea Problemei
Găsește suma maximă a unei căi într-un arbore binar.

**Exemplu:**
- Input: `root = [-10,9,20,null,null,15,7]`
- Output: `42` (calea 15-20-7 are suma maximă)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale cu profit maxim într-un copac de decizii**

Ai un copac de decizii cu profituri/pierderi și vrei să găsești calea cu profitul maxim.

**Cum ai rezolva problema reală:**
1. Similar cu diametrul, dar calculezi suma în loc de lungime
2. Pentru fiecare nod, suma maximă care trece prin el = valoarea nodului + suma maximă din stânga + suma maximă din dreapta
3. Atenție: sumele negative nu trebuie incluse

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Funcție helper care returnează suma maximă care se termină la nodul curent
   - Pentru fiecare nod, calculează suma maximă care trece prin el
   - Actualizează suma maximă globală

**Complexitate:** O(n) timp, O(h) spațiu
