import java.util.ArrayList;
import java.util.Arrays;

# Day 187 - Probleme Mixte: Trees și Recursion

## 📚 Teorie

### Probleme Mixte cu Trees și Recursion

Rezolvă probleme care combină concepte din trees și recursiune.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme complexe**:
- Combină multiple tehnici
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
    
    int path_through_root = root.val + left_sum + right_sum;
    int path_from_root = root.val + ((left_sum > right_sum) ? left_sum : right_sum);
    if (path_from_root < 0) path_from_root = 0;
    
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

### 2. Serialize and Deserialize Binary Tree

Serializează și deserializează un binary tree.

```java
public static void serialize_helper(TreeNode root, char* result, int* index) {
    if (root == null) {
        result[(*index)++] = 'N';
        result[(*index)++] = ',';
        return;
    }
    
    char buffer[20];
    sprintf(buffer, "%d", root.val);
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
        *index += 2;
        return null;
    }
    
    int num = 0;
    while (data[*index] != ',') {
        num = num * 10 + (data[*index] - '0');
        (*index)++;
    }
    (*index)++;
    
    TreeNode root = (TreeNode)new Node());
    root.val = num;
    root.left = deserialize_helper(data, index);
    root.right = deserialize_helper(data, index);
    
    return root;
}
```

### 3. Flatten Binary Tree to Linked List

Aplatizează un binary tree într-o listă linked.

```java
public static void flatten(TreeNode root) {
    if (root == null) {
        return;
    }
    
    flatten(root.left);
    flatten(root.right);
    
    TreeNode left = root.left;
    TreeNode right = root.right;
    
    root.left = null;
    root.right = left;
    
    TreeNode current = root;
    while (current.right != null) {
        current = current.right;
    }
    current.right = right;
}
```

### 4. Construct Binary Tree from Preorder and Inorder

Construiește tree-ul din parcurgerile preorder și inorder.

```java
TreeNode build_tree(int* preorder, int preStart, int preEnd,
                            int* inorder, int inStart, int inEnd) {
    if (preStart > preEnd || inStart > inEnd) {
        return null;
    }
    
    int root_val = preorder[preStart];
    TreeNode root = (TreeNode)new Node());
    root.val = root_val;
    
    int inIndex = inStart;
    for (int i = inStart; i <= inEnd; i++) {
        if (inorder[i] == root_val) {
            inIndex = i;
            break;
        }
    }
    
    int left_size = inIndex - inStart;
    root.left = build_tree(preorder, preStart + 1, preStart + left_size,
                           inorder, inStart, inIndex - 1);
    root.right = build_tree(preorder, preStart + left_size + 1, preEnd,
                            inorder, inIndex + 1, inEnd);
    
    return root;
}
```

### Complexitate

- **Max Path Sum**: O(n) timp, O(h) spațiu
- **Serialize/Deserialize**: O(n) timp, O(n) spațiu
- **Flatten**: O(n) timp, O(h) spațiu
- **Build Tree**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Max path sum**: Găsește path optim
2. **Serialize**: Salvează structură
3. **Flatten**: Aplatizează structură
4. **Build tree**: Construiește structură

## 🎯 Concepte Cheie

1. **Recursiune**: Natural pentru trees
2. **Tree manipulation**: Manipulare trees
3. **O(n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Lowest Common Ancestor
TreeNode lowest_common_ancestor(TreeNode root,
                                        TreeNode p,
                                        TreeNode q) {
    if (root == null || root == p || root == q) {
        return root;
    }
    
    TreeNode left = lowest_common_ancestor(root.left, p, q);
    TreeNode right = lowest_common_ancestor(root.right, p, q);
    
    if (left != null && right != null) {
        return root;
    }
    
    return (left != null) ? left : right;
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Mixte - Arrays și DP (Day 186)
- Concepte următoare: Probleme Mixte - Graphs și BFS DFS (Day 188)

## 💻 Probleme LeetCode

- [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/)
- [Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/)
