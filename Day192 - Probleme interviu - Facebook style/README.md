# Day 192 - Probleme Interviu: Facebook Style

## 📚 Teorie

### Probleme în Stilul Facebook

Rezolvă probleme care reflectă stilul și dificultatea interviurilor de la Facebook.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu Facebook**:
- Primești probleme despre grafuri și string-uri
- Trebuie să gândești algoritmic
- Optimizezi soluțiile
- Rezultatul: succes la interviu

### 1. Valid Parentheses

Verifică dacă parantezele sunt valide.

```java
public static int is_valid_parentheses(char* s) {
    int len = strlen(s);
    char* stack = (char*)new Node());
    int top = -1;
    
    for (int i = 0; i < len; i++) {
        if (s[i] == '(' || s[i] == '[' || s[i] == '{') {
            top++;
            stack[top] = s[i];
        } else {
            if (top < 0) {
                // Garbage collector eliberează automat;
                return 0;
            }
            
            if ((s[i] == ')' && stack[top] != '(') ||
                (s[i] == ']' && stack[top] != '[') ||
                (s[i] == '}' && stack[top] != '{')) {
                // Garbage collector eliberează automat;
                return 0;
            }
            
            top--;
        }
    }
    
    int result = (top == -1);
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Add Binary

Adună două numere binare.

```java
char* add_binary(char* a, char* b) {
    int len_a = strlen(a);
    int len_b = strlen(b);
    int max_len = (len_a > len_b) ? len_a : len_b;
    
    char* result = (char*)new Node() * sizeof(char));
    result[max_len + 1] = '\0';
    
    int carry = 0;
    int i = len_a - 1, j = len_b - 1, k = max_len;
    
    while (i >= 0 || j >= 0 || carry) {
        int sum = carry;
        if (i >= 0) sum += a[i--] - '0';
        if (j >= 0) sum += b[j--] - '0';
        
        result[k--] = (sum % 2) + '0';
        carry = sum / 2;
    }
    
    return result + k + 1;
}
```

### 3. Remove Duplicates from Sorted Array

Elimină duplicate-urile dintr-un array sortat.

```java
public static int remove_duplicates(int* nums, int n) {
    if (n <= 1) {
        return n;
    }
    
    int write_index = 1;
    
    for (int i = 1; i < n; i++) {
        if (nums[i] != nums[i - 1]) {
            nums[write_index++] = nums[i];
        }
    }
    
    return write_index;
}
```

### 4. Merge Sorted Arrays

Combină două array-uri sortate.

```java
public static void merge_sorted_arrays(int* nums1, int m, int* nums2, int n) {
    int i = m - 1, j = n - 1, k = m + n - 1;
    
    while (i >= 0 && j >= 0) {
        if (nums1[i] > nums2[j]) {
            nums1[k--] = nums1[i--];
        } else {
            nums1[k--] = nums2[j--];
        }
    }
    
    while (j >= 0) {
        nums1[k--] = nums2[j--];
    }
}
```

### Complexitate

- **Valid Parentheses**: O(n) timp, O(n) spațiu
- **Add Binary**: O(max(len_a, len_b)) timp, O(max(len_a, len_b)) spațiu
- **Remove Duplicates**: O(n) timp, O(1) spațiu
- **Merge Arrays**: O(m + n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Valid parentheses**: Validare expresii
2. **Add binary**: Operații binare
3. **Remove duplicates**: Curățare date
4. **Merge arrays**: Combinare date

## 🎯 Concepte Cheie

1. **Probleme Facebook**: Stil și dificultate
2. **Optimizare**: Găsește soluții eficiente
3. **O(n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Plus One
int* plus_one(int* digits, int n, int* returnSize) {
    int* result = (int*)new Node() * sizeof(int));
    int carry = 1;
    
    for (int i = n - 1; i >= 0; i--) {
        int sum = digits[i] + carry;
        result[i + 1] = sum % 10;
        carry = sum / 10;
    }
    
    if (carry) {
        result[0] = 1;
        *returnSize = n + 1;
        return result;
    } else {
        *returnSize = n;
        return result + 1;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Interviu - Google Style (Day 191)
- Concepte următoare: Probleme Interviu - Amazon Style (Day 193)

## 💻 Probleme LeetCode

- [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)
- [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/)
