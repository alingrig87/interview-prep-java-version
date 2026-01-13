# Day 86 - Binary Tree: Validare BST

## 📚 Teorie

### Validare Binary Search Tree

Verifică dacă un binary tree este un BST valid (toate nodurile din stânga < root < toate nodurile din dreapta).

### Analogie din Viața Reală

Imaginează-ți că **verifici dacă o bibliotecă este bine organizată**:
- Cărțile din stânga sunt mai mici (alfabetic)
- Cartea din mijloc este la locul corect
- Cărțile din dreapta sunt mai mari
- Rezultatul: bibliotecă bine organizată sau nu

### Algoritm cu Range

```java
public static int este_BST_range(TreeNode root, long min, long max) {
    if (root == null) {
        return 1;  // null este BST valid
    }
    
    // Verifică dacă valoarea este în range
    if (root.data <= min || root.data >= max) {
        return 0;  // Încalcă proprietatea BST
    }
    
    // Verifică recursiv subarborii
    return este_BST_range(root.left, min, root.data) &&
           este_BST_range(root.right, root.data, max);
}

public static int validare_BST(TreeNode root) {
    return este_BST_range(root, LONG_MIN, LONG_MAX);
}
```

### Algoritm cu Inorder

```java
public static int validare_BST_inorder(TreeNode root, int* prev) {
    if (root == null) {
        return 1;
    }
    
    // Verifică subarborele stâng
    if (!validare_BST_inorder(root.left, prev)) {
        return 0;
    }
    
    // Verifică dacă elementul curent este mai mare decât anteriorul
    if (*prev != INT_MIN && root.data <= *prev) {
        return 0;  // Nu este sortat
    }
    
    *prev = root.data;
    
    // Verifică subarborele drept
    return validare_BST_inorder(root.right, prev);
}

public static int validare_BST_inorder_wrapper(TreeNode root) {
    int prev = INT_MIN;
    return validare_BST_inorder(root, &prev);
}
```

### Complexitate

- **Timp**: O(n) - parcurge toate nodurile
- **Spațiu**: O(h) - stivă de recursivitate

### Exemple din Viața Reală

1. **Validare sortare**: Verifică dacă structura este sortată
2. **Validare BST**: Verifică proprietățile BST
3. **Debugging**: Găsește erori în structură

## 🎯 Concepte Cheie

1. **Range checking**: Verifică dacă valoarea este în range valid
2. **Inorder sortat**: BST are inorder sortat
3. **Recursivitate**: Verifică subarborii
4. **O(n) timp**: Parcurge toate nodurile

## 📝 Exemple Practice

```java
// Găsește toate nodurile care încalcă proprietatea BST
public static void noduri_invalide_BST(TreeNode root, long min, long max, 
                         int[] rezultat, int* count) {
    if (root == null) {
        return;
    }
    
    if (root.data <= min || root.data >= max) {
        rezultat[(*count)++] = root.data;
    }
    
    noduri_invalide_BST(root.left, min, root.data, rezultat, count);
    noduri_invalide_BST(root.right, root.data, max, rezultat, count);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Probleme de Bază (Day 85)
- Concepte următoare: Binary Tree - Symmetric Tree (Day 87)

## 💻 Probleme LeetCode

- [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/)
- [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/)
