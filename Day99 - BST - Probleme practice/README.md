# Day 99 - BST: Probleme Practice

## 📚 Teorie

### Probleme Practice cu BST

Rezolvă probleme practice folosind toate conceptele învățate despre BST.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici toate conceptele
- Optimizezi soluțiile
- Gestionezi cazuri speciale
- Rezultatul: înțelegere profundă

### 1. Lowest Common Ancestor (LCA)

Găsește cel mai apropiat strămoș comun a două noduri.

```java
BSTNode LCA_BST(BSTNode root, int p, int q) {
    if (root == null) {
        return null;
    }
    
    // Dacă ambele sunt mai mici, LCA este în stânga
    if (p < root.data && q < root.data) {
        return LCA_BST(root.left, p, q);
    }
    
    // Dacă ambele sunt mai mari, LCA este în dreapta
    if (p > root.data && q > root.data) {
        return LCA_BST(root.right, p, q);
    }
    
    // Altfel, root este LCA
    return root;
}
```

### 2. Closest Value

Găsește valoarea cea mai apropiată de țintă.

```java
public static int closest_value_BST(BSTNode root, double target) {
    int closest = root.data;
    BSTNode current = root;
    
    while (current != null) {
        if (abs(current.data - target) < abs(closest - target)) {
            closest = current.data;
        }
        
        if (target < current.data) {
            current = current.left;
        } else if (target > current.data) {
            current = current.right;
        } else {
            return current.data;  // Exact match
        }
    }
    
    return closest;
}
```

### 3. Convert Sorted Array to BST

Construiește BST echilibrat din array sortat.

```java
BSTNode sorted_array_to_BST(int[] arr, int start, int end) {
    if (start > end) {
        return null;
    }
    
    int mid = (start + end) / 2;
    BSTNode root = creare_nod(arr[mid]);
    
    root.left = sorted_array_to_BST(arr, start, mid - 1);
    root.right = sorted_array_to_BST(arr, mid + 1, end);
    
    return root;
}
```

### 4. Validate BST

Verifică dacă un tree este BST valid.

```java
public static int validare_BST_range(BSTNode root, long min, long max) {
    if (root == null) {
        return 1;
    }
    
    if (root.data <= min || root.data >= max) {
        return 0;
    }
    
    return validare_BST_range(root.left, min, root.data) &&
           validare_BST_range(root.right, root.data, max);
}
```

### Complexitate

- **LCA**: O(h)
- **Closest Value**: O(h)
- **Sorted Array to BST**: O(n)
- **Validate BST**: O(n)

### Exemple din Viața Reală

1. **LCA**: Găsește strămoșul comun
2. **Closest**: Găsește valoarea cea mai apropiată
3. **Build BST**: Construiește structură echilibrată
4. **Validate**: Verifică validitatea

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Optimizare**: Găsește soluții eficiente
3. **Cazuri speciale**: Gestionează edge cases
4. **O(h) sau O(n)**: Eficient

## 📝 Exemple Practice

```java
// Găsește toate elementele într-un interval și le sortează
public static void elemente_interval_BST(BSTNode root, int min, int max, 
                           int[] rezultat, int* count) {
    if (root == null) {
        return;
    }
    
    if (min < root.data) {
        elemente_interval_BST(root.left, min, max, rezultat, count);
    }
    
    if (root.data >= min && root.data <= max) {
        rezultat[(*count)++] = root.data;
    }
    
    if (max > root.data) {
        elemente_interval_BST(root.right, min, max, rezultat, count);
    }
}
```

## 🔗 Legături

- Concepte anterioare: BST - Kth Smallest/Largest (Day 98)
- Concepte următoare: BST - Probleme Complexe (Day 100)

## 💻 Probleme LeetCode

- [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/)
- [Closest Binary Search Tree Value](https://leetcode.com/problems/closest-binary-search-tree-value/)

