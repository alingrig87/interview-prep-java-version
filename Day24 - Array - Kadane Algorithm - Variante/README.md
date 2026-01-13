# Day 24 - Arrays: Kadane Algorithm - Variante

## 📚 Teorie

### Variante ale Algoritmului lui Kadane

Algoritmul lui Kadane poate fi adaptat pentru a rezolva diverse probleme similare prin modificări subtile.

### Analogie din Viața Reală

Imaginează-ți că ești un **manager de proiect**:
- **Sumă maximă**: Găsește perioada cu cel mai mare profit
- **Sumă minimă**: Găsește perioada cu cea mai mică pierdere
- **Produs maxim**: Găsește perioada cu cel mai mare multiplicator
- **K subarray-uri**: Găsește k perioade cu profit maxim
- Rezultatul: optimizare pentru diverse scenarii

### 1. Maximum Product Subarray

Găsește subarray-ul cu produsul maxim.

```java
public static int max_product_subarray(int[] arr, int n) {
    if (n == 0) return 0;
    
    int max_prod = arr[0];
    int min_prod = arr[0];
    int rezultat = arr[0];
    
    for (int i = 1; i < n; i++) {
        // Dacă elementul este negativ, schimbă max și min
        if (arr[i] < 0) {
            int temp = max_prod;
            max_prod = min_prod;
            min_prod = temp;
        }
        
        // Actualizează max și min
        max_prod = max(arr[i], max_prod * arr[i]);
        min_prod = min(arr[i], min_prod * arr[i]);
        
        // Actualizează rezultatul
        if (max_prod > rezultat) {
            rezultat = max_prod;
        }
    }
    
    return rezultat;
}
```

**De ce funcționează?**: Produsul a două numere negative este pozitiv, deci trebuie să ținem atât maximul cât și minimul.

### 2. Maximum Sum of K Non-overlapping Subarrays

Găsește k subarray-uri non-overlapping cu suma maximă.

```java
public static int max_sum_k_subarrays(int[] arr, int n, int k) {
    // dp[i][j] = suma maximă pentru j subarray-uri folosind primele i elemente
    int dp[n + 1][k + 1];
    
    // Inițializare
    for (int i = 0; i <= n; i++) {
        for (int j = 0; j <= k; j++) {
            dp[i][j] = (j == 0) ? 0 : INT_MIN;
        }
    }
    
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= k; j++) {
            // Opțiunea 1: Nu includem arr[i-1]
            dp[i][j] = dp[i - 1][j];
            
            // Opțiunea 2: Includem arr[i-1] în subarray-ul curent
            int suma_curenta = 0;
            for (int l = i; l >= 1; l--) {
                suma_curenta += arr[l - 1];
                if (dp[l - 1][j - 1] != INT_MIN) {
                    dp[i][j] = max(dp[i][j], dp[l - 1][j - 1] + suma_curenta);
                }
            }
        }
    }
    
    return dp[n][k];
}
```

### 3. Maximum Sum with At Most K Elements

Găsește suma maximă folosind cel mult k elemente consecutive.

```java
public static int max_sum_at_most_k(int[] arr, int n, int k) {
    int suma_maxima = INT_MIN;
    
    for (int i = 0; i < n; i++) {
        int suma_curenta = 0;
        for (int j = i; j < n && (j - i + 1) <= k; j++) {
            suma_curenta += arr[j];
            if (suma_curenta > suma_maxima) {
                suma_maxima = suma_curenta;
            }
        }
    }
    
    return suma_maxima;
}
```

### 4. Maximum Sum Subarray with Size Between L and R

Găsește subarray-ul cu suma maximă având dimensiunea între L și R.

```java
public static int max_sum_subarray_size_L_R(int[] arr, int n, int L, int R) {
    int prefix[n + 1];
    prefix[0] = 0;
    
    for (int i = 1; i <= n; i++) {
        prefix[i] = prefix[i - 1] + arr[i - 1];
    }
    
    // Folosește deque pentru a menține min prefix sum
    int deque[n + 1];
    int front = 0, back = -1;
    int suma_maxima = INT_MIN;
    
    for (int i = L; i <= n; i++) {
        // Elimină elemente care ies din fereastră
        while (back >= front && deque[front] < i - R) {
            front++;
        }
        
        // Elimină elemente cu prefix sum mai mare
        while (back >= front && prefix[deque[back]] >= prefix[i - L]) {
            back--;
        }
        
        deque[++back] = i - L;
        
        // Calculează suma maximă
        int suma_curenta = prefix[i] - prefix[deque[front]];
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
    }
    
    return suma_maxima;
}
```

### Exemple din Viața Reală

1. **Produs maxim**: Găsește perioada cu cel mai mare multiplicator de profit
2. **K perioade**: Găsește k perioade non-overlapping cu profit maxim
3. **Dimensiune limitată**: Găsește perioada optimă cu durată între L și R zile
4. **Elemente limitate**: Găsește suma maximă folosind cel mult k zile

## 🎯 Concepte Cheie

1. **Adaptare**: Modifică algoritmul de bază pentru probleme similare
2. **DP pentru K subarray-uri**: Folosește programare dinamică
3. **Deque pentru optimizare**: Menține min/max eficient
4. **Constrângeri**: Adaugă limitări (dimensiune, număr de elemente)

## 📝 Exemple Practice

```java
// Maximum Sum Subarray cu dimensiune exactă k
public static int max_sum_subarray_size_k(int[] arr, int n, int k) {
    if (k > n) return INT_MIN;
    
    int suma_curenta = 0;
    for (int i = 0; i < k; i++) {
        suma_curenta += arr[i];
    }
    
    int suma_maxima = suma_curenta;
    
    for (int i = k; i < n; i++) {
        suma_curenta = suma_curenta - arr[i - k] + arr[i];
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
    }
    
    return suma_maxima;
}
```

## 🔗 Legături

- Concepte anterioare: Kadane Algorithm - Sumă Maximă (Day 23)
- Concepte următoare: Array - Probleme Mixte (Day 25)

## 💻 Probleme LeetCode

- [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/)
- [Maximum Sum of 3 Non-Overlapping Subarrays](https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/)
- [Maximum Average Subarray II](https://leetcode.com/problems/maximum-average-subarray-ii/)
