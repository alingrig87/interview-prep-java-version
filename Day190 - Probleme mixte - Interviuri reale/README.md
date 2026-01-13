import java.util.ArrayList;
import java.util.Arrays;

# Day 190 - Probleme Mixte: Interviuri Reale

## 📚 Teorie

### Probleme din Interviuri Reale

Rezolvă probleme care apar frecvent în interviuri tehnice reale.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu**:
- Primești probleme reale
- Trebuie să gândești rapid
- Optimizezi soluțiile
- Rezultatul: succes la interviu

### 1. Two Sum (Clasic)

Găsește doi indici ai căror elemente sumă la target.

```java
int* two_sum(int* nums, int n, int target, int* returnSize) {
    int* result = (int*)new Node());
    *returnSize = 2;
    
    // Hash map pentru acces rapid
    int* map = (int*)new Node());
    for (int i = 0; i < 20001; i++) {
        map[i] = -1;
    }
    
    for (int i = 0; i < n; i++) {
        int complement = target - nums[i];
        int complement_index = complement + 10000;  // Offset pentru numere negative
        
        if (complement_index >= 0 && complement_index < 20001 && 
            map[complement_index] != -1) {
            result[0] = map[complement_index];
            result[1] = i;
            // Garbage collector eliberează automat;
            return result;
        }
        
        map[nums[i] + 10000] = i;
    }
    
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Reverse Linked List

Inversează o listă linked.

```java
ListNode reverse_list(ListNode head) {
    ListNode prev = null;
    ListNode current = head;
    
    while (current != null) {
        ListNode next = current.next;
        current.next = prev;
        prev = current;
        current = next;
    }
    
    return prev;
}
```

### 3. Valid Anagram

Verifică dacă două string-uri sunt anagrame.

```java
public static int is_anagram(char* s, char* t) {
    int len_s = strlen(s);
    int len_t = strlen(t);
    
    if (len_s != len_t) {
        return 0;
    }
    
    int[] count = {0};
    
    for (int i = 0; i < len_s; i++) {
        count[s[i] - 'a']++;
        count[t[i] - 'a']--;
    }
    
    for (int i = 0; i < 26; i++) {
        if (count[i] != 0) {
            return 0;
        }
    }
    
    return 1;
}
```

### 4. Contains Duplicate

Verifică dacă un array conține duplicate.

```java
public static int contains_duplicate(int* nums, int n) {
    // Sortare și verificare
    qsort(nums, n, sizeof(int), compare_int);
    
    for (int i = 1; i < n; i++) {
        if (nums[i] == nums[i - 1]) {
            return 1;
        }
    }
    
    return 0;
}
```

### 5. Maximum Subarray (Kadane)

Găsește suma maximă a unui subarray.

```java
public static int max_subarray_sum(int* nums, int n) {
    int max_sum = nums[0];
    int current_sum = nums[0];
    
    for (int i = 1; i < n; i++) {
        current_sum = (current_sum > 0) ? current_sum + nums[i] : nums[i];
        max_sum = (max_sum > current_sum) ? max_sum : current_sum;
    }
    
    return max_sum;
}
```

### Complexitate

- **Two Sum**: O(n) timp, O(n) spațiu
- **Reverse List**: O(n) timp, O(1) spațiu
- **Valid Anagram**: O(n) timp, O(1) spațiu
- **Contains Duplicate**: O(n log n) timp, O(1) spațiu
- **Max Subarray**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Two Sum**: Problema clasică
2. **Reverse List**: Manipulare liste
3. **Valid Anagram**: Verificare string-uri
4. **Contains Duplicate**: Verificare duplicate
5. **Max Subarray**: Optimizare sume

## 🎯 Concepte Cheie

1. **Probleme clasice**: Probleme frecvente
2. **Optimizare**: Găsește soluții eficiente
3. **O(n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Merge Two Sorted Lists
ListNode merge_two_lists(ListNode list1, ListNode list2) {
    struct ListNode dummy;
    ListNode current = &dummy;
    
    while (list1 != null && list2 != null) {
        if (list1.val < list2.val) {
            current.next = list1;
            list1 = list1.next;
        } else {
            current.next = list2;
            list2 = list2.next;
        }
        current = current.next;
    }
    
    current.next = (list1 != null) ? list1 : list2;
    return dummy.next;
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Mixte - Multiple Patterns (Day 189)
- Concepte următoare: Probleme Interviu - Google Style (Day 191)

## 💻 Probleme LeetCode

- [Two Sum](https://leetcode.com/problems/two-sum/)
- [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)
