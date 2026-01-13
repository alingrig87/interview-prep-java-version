# Day 90 - Binary Tree: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Binary Trees

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **inginer** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Binary Tree Maximum Path Sum

Găsește suma maximă a unui path (nu trebuie să treacă prin root).

```java
public static int max_path_sum_helper(TreeNode root, int* max_sum) {
    if (root == null) {
        return 0;
    }
    
    int left_sum = max_path_sum_helper(root.left, max_sum);
    int right_sum = max_path_sum_helper(root.right, max_sum);
    
    // Suma path-ului prin root
    int path_through_root = root.data + left_sum + right_sum;
    
    // Suma path-ului care începe de la root
    int path_from_root = root.data + (left_sum > right_sum ? left_sum : right_sum);
    if (path_from_root < 0) path_from_root = 0;  // Nu include path-uri negative
    
    // Actualizează max_sum
    if (path_through_root > *max_sum) {
        *max_sum = path_through_root;
    }
    
    return path_from_root;
}

public static int max_path_sum(TreeNode root) {
    int max_sum = INT_MIN;
    max_path_sum_helper(root, &max_sum);
    return max_sum;
}
```

### 2. Construct Binary Tree from Preorder and Inorder

Construiește tree-ul din parcurgerile preorder și inorder.

```java
TreeNode build_tree(int* preorder, int preStart, int preEnd,
                            int* inorder, int inStart, int inEnd,
                            int* preIndex) {
    if (preStart > preEnd || inStart > inEnd) {
        return null;
    }
    
    int root_val = preorder[*preIndex];
    (*preIndex)++;
    
    TreeNode root = creare_nod(root_val);
    
    // Găsește root-ul în inorder
    int inIndex = inStart;
    for (int i = inStart; i <= inEnd; i++) {
        if (inorder[i] == root_val) {
            inIndex = i;
            break;
        }
    }
    
    // Construiește subarborii
    int left_size = inIndex - inStart;
    root.left = build_tree(preorder, preStart, preStart + left_size - 1,
                           inorder, inStart, inIndex - 1, preIndex);
    root.right = build_tree(preorder, preStart + left_size, preEnd,
                            inorder, inIndex + 1, inEnd, preIndex);
    
    return root;
}
```

### 3. Serialize and Deserialize Binary Tree

Serializează și deserializează un binary tree.

```java
public static void serialize_helper(TreeNode root, char* result, int* index) {
    if (root == null) {
        result[(*index)++] = 'N';
        result[(*index)++] = ',';
        return;
    }
    
    // Converteste data în string
    char buffer[20];
    sprintf(buffer, "%d", root.data);
    for (int i = 0; buffer[i] != '\0'; i++) {
        result[(*index)++] = buffer[i];
    }
    result[(*index)++] = ',';
    
    serialize_helper(root.left, result, index);
    serialize_helper(root.right, result, index);
}

char* serialize(TreeNode root) {
    char* result = (char*)new Node());
    int index = 0;
    serialize_helper(root, result, &index);
    result[index] = '\0';
    return result;
}

TreeNode deserialize_helper(char* data, int* index) {
    if (data[*index] == 'N') {
        *index += 2;  // Skip 'N,'
        return null;
    }
    
    // Citește numărul
    int num = 0;
    while (data[*index] != ',') {
        num = num * 10 + (data[*index] - '0');
        (*index)++;
    }
    (*index)++;  // Skip ','
    
    TreeNode root = creare_nod(num);
    root.left = deserialize_helper(data, index);
    root.right = deserialize_helper(data, index);
    
    return root;
}
```

### Complexitate

- **Max Path Sum**: O(n) timp, O(h) spațiu
- **Build Tree**: O(n) timp, O(n) spațiu
- **Serialize/Deserialize**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Max path sum**: Găsește cea mai bună cale
2. **Build tree**: Reconstruiește structura
3. **Serialize**: Salvează structura
4. **Deserialize**: Restaurează structura

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Optimizare**: Găsește soluții eficiente
3. **Cazuri speciale**: Gestionează edge cases
4. **O(n) timp**: Eficient

## 📝 Exemple Practice

```java
// Găsește toate path-urile cu sumă țintă
public static void path_suma_țintă(TreeNode root, int target, 
                     int[] path, int path_len, int[] rezultat[100], int* count) {
    if (root == null) {
        return;
    }
    
    path[path_len] = root.data;
    path_len++;
    
    int suma = 0;
    for (int i = path_len - 1; i >= 0; i--) {
        suma += path[i];
        if (suma == target) {
            // Copiază path-ul în rezultat
            for (int j = i; j < path_len; j++) {
                rezultat[*count][j - i] = path[j];
            }
            (*count)++;
        }
    }
    
    path_suma_țintă(root.left, target, path, path_len, rezultat, count);
    path_suma_țintă(root.right, target, path, path_len, rezultat, count);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Diametru (Day 89)
- Concepte următoare: BST - Introducere și Proprietăți (Day 91)

## 💻 Probleme LeetCode

- [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/)
- [Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
- [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/)
