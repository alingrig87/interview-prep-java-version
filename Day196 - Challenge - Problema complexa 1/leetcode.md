# Probleme LeetCode - Day 196: Challenge - Problema Complexă 1

## 🎯 Problema Recomandată: Serialize and Deserialize Binary Tree (LeetCode 297)

### 📖 Descrierea Problemei
Serializează și deserializează un arbore binar (combină Trees, Strings, și Recursion).

**Exemplu:**
- Input: `root = [1,2,3,null,null,4,5]`
- Serialize: `"1,2,null,null,3,4,null,null,5,null,null"`
- Deserialize: `[1,2,3,null,null,4,5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Salvare și încărcare structură ierarhică**

Ai o structură ierarhică (copac) și vrei să o salvezi într-un format text și apoi să o restaurezi.

**Cum ai rezolva problema reală:**
1. Combină Trees (structură), Strings (serializare), și Recursion (parcurgere):
   - Serializare: parcurge arborele (de exemplu, preorder) și notează valorile și NULL-urile într-un string
   - Deserializare: citește string-ul și reconstruiește arborele în aceeași ordine

**Exemplu concret:**
- Arbore: 1
         / \
        2   3
           / \
          4   5
- Preorder: 1, 2, NULL, NULL, 3, 4, NULL, NULL, 5, NULL, NULL
- Serializat: "1,2,null,null,3,4,null,null,5,null,null"

### 💡 Hinturi pentru Cod

1. **Combină Trees, Strings, și Recursion**:
   - Serializare: funcție recursivă care parcurge arborele în preorder, notează valorile și "null" pentru NULL
   - Deserializare: funcție recursivă care citește valorile în preorder și reconstruiește arborele

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Binary Tree Maximum Path Sum (LeetCode 124)

### 📖 Descrierea Problemei
Găsește suma maximă a unei căi într-un arbore binar (combină Trees și Recursion).

**Exemplu:**
- Input: `root = [-10,9,20,null,null,15,7]`
- Output: `42`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale cu profit maxim**

Combină Trees (structură) cu Recursion (explorare) pentru optimizare.

**Cum ai rezolva problema reală:**
1. Funcție helper recursivă care returnează suma maximă care se termină la nodul curent
2. Actualizează suma maximă globală (calea care trece prin nodul curent)

### 💡 Hinturi pentru Cod

1. **Combină Trees și Recursion**:
   - Funcție helper returnează suma maximă care se termină la nod
   - Actualizează suma maximă globală

**Complexitate:** O(n) timp, O(h) spațiu
