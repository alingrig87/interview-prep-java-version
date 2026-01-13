# Day 76 - Binary Tree: Introducere Structură

## 📚 Teorie

### Ce este un Binary Tree?

Un **Binary Tree** este o structură de date arborescentă în care fiecare nod are maximum 2 copii (left și right).

### Analogie din Viața Reală

Imaginează-ți un **arbore genealogic**:
- Fiecare persoană are maximum 2 părinți
- Fiecare persoană poate avea copii
- Structura se ramifică în jos
- Rezultatul: ierarhie clară și organizată

### Structură Nod - Implementare de la Zero

```java
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
};
```

### Terminologie

- **Root**: Nodul de la vârf
- **Leaf**: Nod fără copii
- **Internal Node**: Nod cu cel puțin un copil
- **Parent**: Nodul părinte
- **Child**: Nodul copil
- **Sibling**: Noduri cu același părinte
- **Depth**: Distanța de la root
- **Height**: Distanța de la nod la cea mai îndepărtată frunză

### Tipuri de Binary Trees

1. **Full Binary Tree**: Fiecare nod are 0 sau 2 copii
2. **Complete Binary Tree**: Toate nivelele pline, exceptând poate ultimul
3. **Perfect Binary Tree**: Toate nivelele pline
4. **Balanced Binary Tree**: Diferența de înălțime între subarbori ≤ 1

### Proprietăți

- Maximum noduri la nivel k: 2^k
- Maximum noduri în tree de înălțime h: 2^(h+1) - 1
- Minimum înălțime pentru n noduri: ⌈log₂(n+1)⌉ - 1

### Exemple din Viața Reală

1. **Arbore genealogic**: Relații de familie
2. **Organigramă**: Ierarhie organizațională
3. **Expresii matematice**: Structura expresiilor
4. **Decizii**: Arbore de decizii

### Avantaje

- ✅ Structură ierarhică naturală
- ✅ Eficient pentru căutare (BST)
- ✅ Flexibil și adaptabil
- ✅ Baza pentru multe structuri avansate

### Dezavantaje

- ❌ Nu este sortat automat (decât dacă e BST)
- ❌ Poate deveni dezechilibrat
- ❌ Acces nu este direct (trebuie parcurgere)

## 🎯 Concepte Cheie

1. **Nod**: Unitatea de bază
2. **Left & Right**: Doi copii
3. **Recursivitate**: Structură recursivă naturală
4. **Ierarhie**: Organizare pe nivele

## 📝 Exemple Practice

```java
// Creează un nod nou
TreeNode creare_nod(int data) {
    TreeNode nod = (TreeNode)new Node());
    nod.data = data;
    nod.left = null;
    nod.right = null;
    return nod;
}
```

## 🔗 Legături

- Concepte anterioare: Set - Probleme Practice (Day 75)
- Concepte următoare: Binary Tree - Creare și Inserare (Day 77)

## 💻 Probleme LeetCode

- [Binary Tree Tag](https://leetcode.com/tag/binary-tree/)
- [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/)
