# Day 159 - DP: 1D DP Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu 1D DP

Acum că ai învățat toate pattern-urile fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple pattern-uri
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Edit Distance (Simplificat)

Găsește distanța minimă de editare între două string-uri (simplificat pentru 1D).

```java
public static int min_edit_distance_1d(char* s1, char* s2) {
    int n1 = strlen(s1);
    int n2 = strlen(s2);
    
    int* dp = (int*)new Node() * sizeof(int));
    
    // Inițializează: transformă string gol în s2
    for (int i = 0; i <= n2; i++) {
        dp[i] = i;
    }
    
    for (int i = 1; i <= n1; i++) {
        int prev = dp[0];
        dp[0] = i;
        
        for (int j = 1; j <= n2; j++) {
            int temp = dp[j];
            if (s1[i - 1] == s2[j - 1]) {
                dp[j] = prev;
            } else {
                dp[j] = 1 + ((prev < dp[j]) ? 
                            ((prev < dp[j - 1]) ? prev : dp[j - 1]) :
                            ((dp[j] < dp[j - 1]) ? dp[j] : dp[j - 1]));
            }
            prev = temp;
        }
    }
    
    int result = dp[n2];
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Burst Balloons (Varianta 1D)

Găsește suma maximă obținută prin "explodarea" baloanelor.

```java
public static int max_coins_1d(int* nums, int n) {
    int* extended = (int*)new Node() * sizeof(int));
    extended[0] = 1;
    extended[n + 1] = 1;
    for (int i = 0; i < n; i++) {
        extended[i + 1] = nums[i];
    }
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i < n + 2; i++) {
        dp[i] = (int*)calloc((n + 2), sizeof(int));
    }
    
    for (int len = 1; len <= n; len++) {
        for (int left = 1; left <= n - len + 1; left++) {
            int right = left + len - 1;
            for (int k = left; k <= right; k++) {
                int coins = extended[left - 1] * extended[k] * extended[right + 1] +
                           dp[left][k - 1] + dp[k + 1][right];
                if (coins > dp[left][right]) {
                    dp[left][right] = coins;
                }
            }
        }
    }
    
    int result = dp[1][n];
    // Cleanup
    return result;
}
```

### 3. Russian Doll Envelopes (1D Variant)

Găsește numărul maxim de "păpuși" care se pot încadra una în alta.

```java
public static int max_envelopes_1d(int* widths, int* heights, int n) {
    // Sortare și LIS similar
    // Implementare simplificată
    return length_of_LIS(heights, n);
}
```

### Complexitate

- **Edit Distance**: O(n * m) timp, O(min(n, m)) spațiu
- **Burst Balloons**: O(n³) timp, O(n²) spațiu
- **Russian Doll**: O(n log n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Edit distance**: Comparare string-uri
2. **Burst balloons**: Optimizare secvențe
3. **Russian doll**: Optimizare încadrare

## 🎯 Concepte Cheie

1. **Combinare pattern-uri**: Folosește multiple tehnici
2. **Optimizare spațiu**: Reduce spațiul când e posibil
3. **Cazuri speciale**: Gestionează edge cases
4. **Eficient**: O(n²) sau O(n³)

## 📝 Exemple Practice

```java
// Palindrome Partitioning (număr minim de tăieturi)
public static int min_cut_palindrome(char* s) {
    int n = strlen(s);
    int* dp = (int*)new Node());
    
    for (int i = 0; i < n; i++) {
        dp[i] = i;  // Cel mai rău caz: fiecare caracter separat
    }
    
    for (int i = 0; i < n; i++) {
        // Palindrom centrat pe i (lungime impară)
        for (int j = 0; i - j >= 0 && i + j < n && s[i - j] == s[i + j]; j++) {
            if (i - j == 0) {
                dp[i + j] = 0;
            } else {
                dp[i + j] = (dp[i + j] < dp[i - j - 1] + 1) ? 
                           dp[i + j] : dp[i - j - 1] + 1;
            }
        }
        
        // Palindrom centrat între i și i+1 (lungime pară)
        for (int j = 0; i - j >= 0 && i + j + 1 < n && 
             s[i - j] == s[i + j + 1]; j++) {
            if (i - j == 0) {
                dp[i + j + 1] = 0;
            } else {
                dp[i + j + 1] = (dp[i + j + 1] < dp[i - j - 1] + 1) ? 
                               dp[i + j + 1] : dp[i - j - 1] + 1;
            }
        }
    }
    
    int result = dp[n - 1];
    // Garbage collector eliberează automat;
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 1D DP Probleme Practice (Day 158)
- Concepte următoare: Recapitulare DP 1D (Day 160)

## 💻 Probleme LeetCode

- [Edit Distance](https://leetcode.com/problems/edit-distance/)
- [Burst Balloons](https://leetcode.com/problems/burst-balloons/)
