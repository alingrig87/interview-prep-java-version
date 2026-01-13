# Day 94 - BST: Ștergere

## 📚 Teorie

### Ștergere din BST

Șterge un element din BST păstrând proprietățile BST.

### Analogie din Viața Reală

Imaginează-ți că **ștergi un cuvânt din dicționar**:
- Găsești cuvântul
- Îl ștergi
- Păstrezi ordinea
- Rezultatul: dicționar actualizat și sortat

### Cazuri de Ștergere

1. **Frunză**: Șterge direct
2. **Un copil**: Înlocuiește cu copilul
3. **Doi copii**: Înlocuiește cu inorder successor

### Algoritm

```java
BSTNode stergere_BST(BSTNode root, int target) {
    if (root == null) {
        return null;
    }
    
    if (target < root.data) {
        root.left = stergere_BST(root.left, target);
    } else if (target > root.data) {
        root.right = stergere_BST(root.right, target);
    } else {
        // Găsit nodul de șters
        
        // Caz 1: Frunză sau un copil
        if (root.left == null) {
            BSTNode temp = root.right;
            // Garbage collector eliberează automat;
            return temp;
        } else if (root.right == null) {
            BSTNode temp = root.left;
            // Garbage collector eliberează automat;
            return temp;
        }
        
        // Caz 2: Doi copii - găsește inorder successor
        BSTNode successor = root.right;
        while (successor.left != null) {
            successor = successor.left;
        }
        
        // Înlocuiește data
        root.data = successor.data;
        
        // Șterge successor-ul
        root.right = stergere_BST(root.right, successor.data);
    }
    
    return root;
}
```

### Complexitate

- **Timp**: O(h)
  - Best case: O(log n)
  - Worst case: O(n)
- **Spațiu**: O(h)

### Exemple din Viața Reală

1. **Ștergere cuvânt**: Ștergi din dicționar
2. **Ștergere contact**: Ștergi din agendă
3. **Ștergere element**: Ștergi din structură

## 🎯 Concepte Cheie

1. **Trei cazuri**: Frunză, un copil, doi copii
2. **Inorder successor**: Pentru cazul cu doi copii
3. **Păstrează proprietatea**: BST rămâne valid
4. **O(h) timp**: Depinde de înălțime

## 📝 Exemple Practice

```java
// Găsește inorder successor
BSTNode inorder_successor(BSTNode root) {
    if (root == null || root.right == null) {
        return null;
    }
    
    BSTNode current = root.right;
    while (current.left != null) {
        current = current.left;
    }
    
    return current;
}
```

## 🔗 Legături

- Concepte anterioare: BST - Căutare (Day 93)
- Concepte următoare: BST - Min și Max (Day 95)

## 💻 Probleme LeetCode

- [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/)

