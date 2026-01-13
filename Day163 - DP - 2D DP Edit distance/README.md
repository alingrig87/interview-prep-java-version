# Day 163 - DP: 2D DP Edit Distance

## 📚 Teorie

### Edit Distance (Levenshtein Distance)

Găsește numărul minim de operații (insert, delete, replace) pentru a transforma un string în altul.

### Analogie din Viața Reală

Imaginează-ți că **corectezi o greșeală de scriere**:
- Ai un cuvânt greșit
- Vrei să-l transformi în cuvântul corect
- Minimizezi numărul de schimbări
- Rezultatul: distanță minimă de editare

### Problema

**Edit Distance**: Găsește numărul minim de operații pentru a transforma word1 în word2.

### Soluție 2D DP

```java
public static int min_distance(char* word1, char* word2) {
    int m = strlen(word1);
    int n = strlen(word2);
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)new Node() * sizeof(int));
    }
    
    // Base cases
    for (int i = 0; i <= m; i++) {
        dp[i][0] = i;  // Șterge toate caracterele din word1
    }
    for (int j = 0; j <= n; j++) {
        dp[0][j] = j;  // Inserează toate caracterele în word2
    }
    
    // Fill restul
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (word1[i - 1] == word2[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1];  // Caracterele sunt egale
            } else {
                int insert = dp[i][j - 1] + 1;
                int delete = dp[i - 1][j] + 1;
                int replace = dp[i - 1][j - 1] + 1;
                dp[i][j] = ((insert < delete) ? 
                           ((insert < replace) ? insert : replace) :
                           ((delete < replace) ? delete : replace));
            }
        }
    }
    
    int result = dp[m][n];
    // Cleanup
    return result;
}
```

### Soluție Optimizată (1D)

```java
public static int min_distance_optimizat(char* word1, char* word2) {
    int m = strlen(word1);
    int n = strlen(word2);
    
    int* prev = (int*)new Node() * sizeof(int));
    int* curr = (int*)new Node() * sizeof(int));
    
    // Inițializează prima linie
    for (int j = 0; j <= n; j++) {
        prev[j] = j;
    }
    
    for (int i = 1; i <= m; i++) {
        curr[0] = i;
        for (int j = 1; j <= n; j++) {
            if (word1[i - 1] == word2[j - 1]) {
                curr[j] = prev[j - 1];
            } else {
                curr[j] = 1 + ((prev[j] < curr[j - 1]) ?
                              ((prev[j] < prev[j - 1]) ? prev[j] : prev[j - 1]) :
                              ((curr[j - 1] < prev[j - 1]) ? curr[j - 1] : prev[j - 1]));
            }
        }
        // Swap prev și curr
        int* temp = prev;
        prev = curr;
        curr = temp;
    }
    
    int result = prev[n];
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return result;
}
```

### Pattern DP

- **dp[i][j]**: Distanța minimă între word1[0..i-1] și word2[0..j-1]
- **Dacă word1[i-1] == word2[j-1]**: dp[i][j] = dp[i-1][j-1]
- **Altfel**: dp[i][j] = 1 + min(insert, delete, replace)

### Operații

1. **Insert**: Adaugă un caracter
2. **Delete**: Șterge un caracter
3. **Replace**: Înlocuiește un caracter

### Complexitate

- **2D DP**: O(m * n) timp, O(m * n) spațiu
- **Optimizat**: O(m * n) timp, O(min(m, n)) spațiu

### Exemple din Viața Reală

1. **Spell checker**: Corectare greșeli
2. **DNA matching**: Potrivire secvențe
3. **Diff algorithms**: Comparare fișiere

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i][j] = min(insert, delete, replace)
2. **Three operations**: Insert, delete, replace
3. **O(m * n)**: Eficient
4. **Optimizare**: Poate fi redus la 1D

## 📝 Exemple Practice

```java
// One Edit Distance (exact o operație)
public static int is_one_edit_distance(char* s, char* t) {
    int m = strlen(s);
    int n = strlen(t);
    
    if (abs(m - n) > 1) {
        return 0;
    }
    
    int edits = 0;
    int i = 0, j = 0;
    
    while (i < m && j < n) {
        if (s[i] != t[j]) {
            edits++;
            if (edits > 1) {
                return 0;
            }
            if (m > n) {
                i++;
            } else if (m < n) {
                j++;
            } else {
                i++;
                j++;
            }
        } else {
            i++;
            j++;
        }
    }
    
    if (i < m || j < n) {
        edits++;
    }
    
    return edits == 1;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 2D DP Unique Paths (Day 162)
- Concepte următoare: DP - 2D DP Longest Common Subsequence (Day 164)

## 💻 Probleme LeetCode

- [Edit Distance](https://leetcode.com/problems/edit-distance/)
- [One Edit Distance](https://leetcode.com/problems/one-edit-distance/)
