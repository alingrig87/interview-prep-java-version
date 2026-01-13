# Day 91 - BST: Introducere și Proprietăți

## 📚 Teorie

### Binary Search Tree (BST)

Un **BST** este un binary tree cu proprietatea că pentru fiecare nod:
- Toate nodurile din subarborele stâng < nod
- Toate nodurile din subarborele drept > nod

### Analogie din Viața Reală

Imaginează-ți un **dicționar**:
- Cuvintele sunt sortate alfabetic
- Căutarea este rapidă
- Structura este organizată
- Rezultatul: căutare eficientă O(log n)

### Proprietăți

1. **Sortare**: Inorder traversal dă elementele sortate
2. **Căutare eficientă**: O(log n) în cel mai bun caz
3. **Unic**: Nu permite duplicate (sau permite, depinde de implementare)
4. **Ierarhie**: Structură ierarhică sortată

### Structură

```java
class BSTNode {
    int data;
    BSTNode left;
    BSTNode right;
};
```

### Proprietăți Cheie

- **Left subtree**: Toate nodurile < root
- **Right subtree**: Toate nodurile > root
- **Recursiv**: Proprietatea se aplică recursiv
- **Sortat**: Inorder dă elementele sortate

### Avantaje

- ✅ Căutare O(log n) în cel mai bun caz
- ✅ Inserare O(log n) în cel mai bun caz
- ✅ Ștergere O(log n) în cel mai bun caz
- ✅ Inorder sortat automat

### Dezavantaje

- ❌ Poate deveni dezechilibrat (O(n) worst case)
- ❌ Nu permite duplicate (sau permite, depinde)
- ❌ Necesită rebalancing pentru optimizare

### Exemple din Viața Reală

1. **Dicționar**: Cuvinte sortate
2. **Agendă**: Contacte sortate
3. **Index baze de date**: Căutare rapidă
4. **Sistem de fișiere**: Organizare ierarhică

## 🎯 Concepte Cheie

1. **Sortare**: Structură sortată
2. **Căutare eficientă**: O(log n) best case
3. **Proprietate recursivă**: Se aplică la toate nodurile
4. **Inorder sortat**: Parcurgere inorder dă sortare

## 📝 Exemple Practice

```java
// Verifică dacă este BST valid
public static int este_BST(BSTNode root, int min, int max) {
    if (root == null) {
        return 1;
    }
    
    if (root.data <= min || root.data >= max) {
        return 0;
    }
    
    return este_BST(root.left, min, root.data) &&
           este_BST(root.right, root.data, max);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Probleme Complexe (Day 90)
- Concepte următoare: BST - Inserare (Day 92)

## 💻 Probleme LeetCode

- [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/)
