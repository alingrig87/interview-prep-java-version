# Day 89 - Binary Tree: Diametru

## 📚 Teorie

### Diametrul unui Binary Tree

**Diametrul** este cel mai lung drum între oricare două noduri din tree (nu trebuie să treacă prin root).

### Analogie din Viața Reală

Imaginează-ți că **măsori distanța cea mai mare** într-un labirint:
- Găsești cele mai îndepărtate două puncte
- Măsori distanța dintre ele
- Rezultatul: cea mai mare distanță posibilă

### Algoritm Optimizat

```java
public static int diametru_helper(TreeNode root, int* max_diametru) {
    if (root == null) {
        return 0;
    }
    
    int inaltime_stanga = diametru_helper(root.left, max_diametru);
    int inaltime_dreapta = diametru_helper(root.right, max_diametru);
    
    // Diametrul prin root = înălțime stânga + înălțime dreapta
    int diametru_curent = inaltime_stanga + inaltime_dreapta;
    
    if (diametru_curent > *max_diametru) {
        *max_diametru = diametru_curent;
    }
    
    // Returnează înălțimea pentru părinte
    return 1 + (inaltime_stanga > inaltime_dreapta ? 
                inaltime_stanga : inaltime_dreapta);
}

public static int diametru_arbore(TreeNode root) {
    int max_diametru = 0;
    diametru_helper(root, &max_diametru);
    return max_diametru;
}
```

### Complexitate

- **Timp**: O(n) - parcurge toate nodurile o dată
- **Spațiu**: O(h) - stivă de recursivitate

### Exemple din Viața Reală

1. **Distanță maximă**: Găsește cea mai mare distanță
2. **Analiză structură**: Evaluează dimensiunea structurii
3. **Optimizare**: Găsește bottleneck-uri

## 🎯 Concepte Cheie

1. **Diametru**: Cel mai lung drum
2. **Optimizare**: Calculează înălțimea și diametrul simultan
3. **O(n) timp**: Eficient
4. **Recursivitate**: Natural pentru tree-uri

## 📝 Exemple Practice

```java
// Găsește nodurile care formează diametrul
public static void noduri_diametru(TreeNode root, int* max_diametru, 
                     TreeNode* nod1, TreeNode* nod2) {
    // Implementare complexă care ține evidența nodurilor
}
```

## 🔗 Legături

- Concepte anterioare: Binary Tree - Balanced Tree (Day 88)
- Concepte următoare: Binary Tree - Probleme Complexe (Day 90)

## 💻 Probleme LeetCode

- [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/)
