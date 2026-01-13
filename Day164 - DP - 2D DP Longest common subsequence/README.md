# Day 164 - DP: 2D DP Longest Common Subsequence

## 📚 Teorie

### Longest Common Subsequence (LCS)

Găsește lungimea celei mai lungi subsecvențe comune între două string-uri.

### Analogie din Viața Reală

Imaginează-ți că **compari două texte**:
- Găsești ce au în comun
- Nu trebuie să fie consecutive
- Rezultatul: subsecvență comună maximă

### Problema

**LCS**: Găsește lungimea celei mai lungi subsecvențe comune între text1 și text2.

### Soluție 2D DP

```java
public static int longest_common_subsequence(char* text1, char* text2) {
    int m = strlen(text1);
    int n = strlen(text2);
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (text1[i - 1] == text2[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
            } else {
                dp[i][j] = (dp[i - 1][j] > dp[i][j - 1]) ? 
                           dp[i - 1][j] : dp[i][j - 1];
            }
        }
    }
    
    int result = dp[m][n];
    // Cleanup
    return result;
}
```

### Găsire LCS-ului Efectiv

```java
char* find_lcs(char* text1, char* text2) {
    int m = strlen(text1);
    int n = strlen(text2);
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    // Calculează LCS
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (text1[i - 1] == text2[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
            } else {
                dp[i][j] = (dp[i - 1][j] > dp[i][j - 1]) ? 
                           dp[i - 1][j] : dp[i][j - 1];
            }
        }
    }
    
    // Reconstruiește LCS-ul
    int len = dp[m][n];
    char* lcs = (char*)new Node() * sizeof(char));
    lcs[len] = '\0';
    
    int i = m, j = n, index = len - 1;
    while (i > 0 && j > 0) {
        if (text1[i - 1] == text2[j - 1]) {
            lcs[index--] = text1[i - 1];
            i--;
            j--;
        } else if (dp[i - 1][j] > dp[i][j - 1]) {
            i--;
        } else {
            j--;
        }
    }
    
    // Cleanup
    return lcs;
}
```

### Soluție Optimizată (1D)

```java
public static int longest_common_subsequence_optimizat(char* text1, char* text2) {
    int m = strlen(text1);
    int n = strlen(text2);
    
    int* prev = (int*)calloc((n + 1), sizeof(int));
    int* curr = (int*)calloc((n + 1), sizeof(int));
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (text1[i - 1] == text2[j - 1]) {
                curr[j] = prev[j - 1] + 1;
            } else {
                curr[j] = (prev[j] > curr[j - 1]) ? prev[j] : curr[j - 1];
            }
        }
        // Swap
        int* temp = prev;
        prev = curr;
        curr = temp;
        // Reset curr
        for (int j = 0; j <= n; j++) {
            curr[j] = 0;
        }
    }
    
    int result = prev[n];
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return result;
}
```

### Pattern DP

- **dp[i][j]**: Lungimea LCS între text1[0..i-1] și text2[0..j-1]
- **Dacă text1[i-1] == text2[j-1]**: dp[i][j] = dp[i-1][j-1] + 1
- **Altfel**: dp[i][j] = max(dp[i-1][j], dp[i][j-1])

### Complexitate

- **2D DP**: O(m * n) timp, O(m * n) spațiu
- **Optimizat**: O(m * n) timp, O(min(m, n)) spațiu

### Exemple din Viața Reală

1. **LCS**: Găsește subsecvență comună
2. **DNA matching**: Potrivire secvențe
3. **Version control**: Diff algorithms

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i][j] = max(dp[i-1][j], dp[i][j-1], dp[i-1][j-1] + 1)
2. **Subsequence**: Nu trebuie să fie consecutive
3. **O(m * n)**: Eficient
4. **Reconstruction**: Poate reconstrui LCS-ul

## 📝 Exemple Practice

```java
// Longest Common Substring (consecutive)
public static int longest_common_substring(char* text1, char* text2) {
    int m = strlen(text1);
    int n = strlen(text2);
    int max_len = 0;
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (text1[i - 1] == text2[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1] + 1;
                if (dp[i][j] > max_len) {
                    max_len = dp[i][j];
                }
            }
        }
    }
    
    // Cleanup
    return max_len;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 2D DP Edit Distance (Day 163)
- Concepte următoare: DP - 2D DP Probleme Complexe (Day 165)

## 💻 Probleme LeetCode

- [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/)
