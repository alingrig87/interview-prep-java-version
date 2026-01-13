# Day 83 - Binary Tree: Înălțime și Adâncime

## 📚 Teorie

### Înălțime și Adâncime

**Înălțimea** unui nod este distanța de la nod la cea mai îndepărtată frunză.
**Adâncimea** unui nod este distanța de la root la nod.

### Analogie din Viața Reală

Imaginează-ți un **copac real**:
- **Adâncime**: Cât de adânc este rădăcina în pământ
- **Înălțime**: Cât de înalt este copacul
- Rezultatul: măsurători precise ale structurii

### Înălțime Recursivă

```java
public static int inaltime_arbore(TreeNode root) {
    if (root == null) {
        return -1;  // Sau 0, depinde de definiție
    }
    
    int inaltime_stanga = inaltime_arbore(root.left);
    int inaltime_dreapta = inaltime_arbore(root.right);
    
    return 1 + (inaltime_stanga > inaltime_dreapta ? 
                inaltime_stanga : inaltime_dreapta);
}
```

### Adâncime Recursivă

```java
public static void adancime_noduri(TreeNode root, int adancime, int* max_adancime) {
    if (root == null) {
        return;
    }
    
    if (adancime > *max_adancime) {
        *max_adancime = adancime;
    }
    
    adancime_noduri(root.left, adancime + 1, max_adancime);
    adancime_noduri(root.right, adancime + 1, max_adancime);
}
```

### Înălțime Iterativă (BFS)

```java
public static int inaltime_BFS(TreeNode root) {
    if (root == null) return 0;
    
    TreeNode queue[1000];
    int front = 0, rear = -1;
    int inaltime = 0;
    
    rear++;
    queue[rear] = root;
    
    while (front <= rear) {
        int size = rear - front + 1;
        inaltime++;
        
        for (int i = 0; i < size; i++) {
            TreeNode current = queue[front];
            front++;
            
            if (current.left != null) {
                rear++;
                queue[rear] = current.left;
            }
            
            if (current.right != null) {
                rear++;
                queue[rear] = current.right;
            }
        }
    }
    
    return inaltime;
}
```

### Complexitate

- **Timp**: O(n) - parcurge toate nodurile
- **Spațiu Recursiv**: O(h)
- **Spațiu BFS**: O(w)

### Exemple din Viața Reală

1. **Înălțime**: Măsoară structura
2. **Adâncime**: Măsoară distanța de la root
3. **Analiză**: Evaluează structura tree-ului

## 🎯 Concepte Cheie

1. **Înălțime**: Distanța la cea mai îndepărtată frunză
2. **Adâncime**: Distanța de la root
3. **Recursivitate**: Natural pentru calcul
4. **O(n) timp**: Parcurge toate nodurile

## 📝 Exemple Practice

```java
// Găsește adâncimea unui nod specific
public static int adancime_nod(TreeNode root, int target, int adancime) {
    if (root == null) {
        return -1;
    }
    
    if (root.data == target) {
        return adancime;
    }
    
    int left = adancime_nod(root.left, target, adancime + 1);
    if (left != -1) {
        return left;
    }
    
    return adancime_nod(root.right, target, adancime + 1);
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - DFS vs BFS (Day 82)
- Concepte următoare: Binary Tree - Căutare Element (Day 84)

## 💻 Probleme LeetCode

- [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/)
- [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/)
