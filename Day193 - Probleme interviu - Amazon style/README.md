# Day 193 - Probleme Interviu: Amazon Style

## 📚 Teorie

### Probleme în Stilul Amazon

Rezolvă probleme care reflectă stilul și dificultatea interviurilor de la Amazon.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu Amazon**:
- Primești probleme despre arrays și strings
- Trebuie să gândești algoritmic
- Optimizezi soluțiile
- Rezultatul: succes la interviu

### 1. Rotate Array

Rotește un array la dreapta cu k poziții.

```java
public static void reverse_array(int* nums, int start, int end) {
    while (start < end) {
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
        start++;
        end--;
    }
}

public static void rotate_array(int* nums, int n, int k) {
    k = k % n;
    reverse_array(nums, 0, n - 1);
    reverse_array(nums, 0, k - 1);
    reverse_array(nums, k, n - 1);
}
```

### 2. Product of Array Except Self

Găsește produsul tuturor elementelor exceptând elementul curent.

```java
int* product_except_self(int* nums, int n, int* returnSize) {
    int* result = (int*)new Node());
    *returnSize = n;
    
    // Produs de la stânga
    result[0] = 1;
    for (int i = 1; i < n; i++) {
        result[i] = result[i - 1] * nums[i - 1];
    }
    
    // Produs de la dreapta
    int right_product = 1;
    for (int i = n - 1; i >= 0; i--) {
        result[i] *= right_product;
        right_product *= nums[i];
    }
    
    return result;
}
```

### 3. First Missing Positive

Găsește primul număr pozitiv lipsă.

```java
public static int first_missing_positive(int* nums, int n) {
    // Folosește array-ul ca hash map
    for (int i = 0; i < n; i++) {
        while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
            int temp = nums[nums[i] - 1];
            nums[nums[i] - 1] = nums[i];
            nums[i] = temp;
        }
    }
    
    for (int i = 0; i < n; i++) {
        if (nums[i] != i + 1) {
            return i + 1;
        }
    }
    
    return n + 1;
}
```

### 4. Longest Palindromic Substring

Găsește cea mai lungă subsecvență palindromică.

```java
public static void expand_around_center(char* s, int left, int right, int* start, int* max_len) {
    int len = strlen(s);
    while (left >= 0 && right < len && s[left] == s[right]) {
        left--;
        right++;
    }
    
    int current_len = right - left - 1;
    if (current_len > *max_len) {
        *max_len = current_len;
        *start = left + 1;
    }
}

char* longest_palindrome(char* s) {
    int len = strlen(s);
    if (len <= 1) {
        return s;
    }
    
    int start = 0, max_len = 1;
    
    for (int i = 0; i < len; i++) {
        expand_around_center(s, i, i, &start, &max_len);      // Lungime impară
        expand_around_center(s, i, i + 1, &start, &max_len);  // Lungime pară
    }
    
    char* result = (char*)new Node() * sizeof(char));
    strncpy(result, s + start, max_len);
    result[max_len] = '\0';
    return result;
}
```

### Complexitate

- **Rotate Array**: O(n) timp, O(1) spațiu
- **Product Except Self**: O(n) timp, O(1) spațiu extra
- **First Missing Positive**: O(n) timp, O(1) spațiu
- **Longest Palindrome**: O(n²) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Rotate array**: Rotație date
2. **Product except self**: Calcule produse
3. **First missing positive**: Găsește număr lipsă
4. **Longest palindrome**: Găsește palindrom

## 🎯 Concepte Cheie

1. **Probleme Amazon**: Stil și dificultate
2. **Optimizare**: Găsește soluții eficiente
3. **O(n) sau O(n²)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Three Sum
int** three_sum(int* nums, int n, int* returnSize, int** returnColumnSizes) {
    qsort(nums, n, sizeof(int), compare_int);
    
    int** result = (int**)new Node());
    *returnColumnSizes = (int*)new Node());
    *returnSize = 0;
    
    for (int i = 0; i < n - 2; i++) {
        if (i > 0 && nums[i] == nums[i - 1]) {
            continue;  // Skip duplicate
        }
        
        int left = i + 1, right = n - 1;
        while (left < right) {
            int sum = nums[i] + nums[left] + nums[right];
            if (sum == 0) {
                result[*returnSize] = (int*)new Node());
                result[*returnSize][0] = nums[i];
                result[*returnSize][1] = nums[left];
                result[*returnSize][2] = nums[right];
                (*returnColumnSizes)[*returnSize] = 3;
                (*returnSize)++;
                
                while (left < right && nums[left] == nums[left + 1]) left++;
                while (left < right && nums[right] == nums[right - 1]) right--;
                left++;
                right--;
            } else if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }
    }
    
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Interviu - Facebook Style (Day 192)
- Concepte următoare: Probleme Interviu - Microsoft Style (Day 194)

## 💻 Probleme LeetCode

- [Rotate Array](https://leetcode.com/problems/rotate-array/)
- [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)
