# Day 138 - Trie: Advanced Operations

## 📚 Teorie

### Operații Avansate pe Trie

Învață operații avansate: wildcard search, fuzzy search, etc.

### Analogie din Viața Reală

Imaginează-ți că **folosești căutare avansată**:
- Căutare cu wildcards ("app*")
- Căutare fuzzy (toleră erori)
- Rezultatul: căutare flexibilă și puternică

### Wildcard Search

```java
public static void wildcard_search_helper(TrieNode node, char* pattern, int pattern_index,
                           char* buffer, int buffer_index,
                           char** result, int* result_count) {
    if (pattern[pattern_index] == '\0') {
        if (node.is_end_of_word) {
            buffer[buffer_index] = '\0';
            result[*result_count] = (char*)new Node() * sizeof(char));
            strcpy(result[*result_count], buffer);
            (*result_count)++;
        }
        return;
    }
    
    if (pattern[pattern_index] == '*') {
        // Wildcard: încercă toate caracterele
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (node.children[i] != null) {
                buffer[buffer_index] = index_to_char(i);
                wildcard_search_helper(node.children[i], pattern, pattern_index + 1,
                                     buffer, buffer_index + 1,
                                     result, result_count);
            }
        }
        // Sau skip wildcard
        wildcard_search_helper(node, pattern, pattern_index + 1,
                             buffer, buffer_index,
                             result, result_count);
    } else {
        int index = char_to_index(pattern[pattern_index]);
        if (node.children[index] != null) {
            buffer[buffer_index] = pattern[pattern_index];
            wildcard_search_helper(node.children[index], pattern, pattern_index + 1,
                                 buffer, buffer_index + 1,
                                 result, result_count);
        }
    }
}
```

### Fuzzy Search (cu erori)

```java
public static void fuzzy_search_helper(TrieNode node, char* word, int word_index,
                        int max_errors, int current_errors,
                        char* buffer, int buffer_index,
                        char** result, int* result_count) {
    if (word_index == strlen(word)) {
        if (node.is_end_of_word && current_errors <= max_errors) {
            buffer[buffer_index] = '\0';
            result[*result_count] = (char*)new Node() * sizeof(char));
            strcpy(result[*result_count], buffer);
            (*result_count)++;
        }
        return;
    }
    
    if (current_errors > max_errors) {
        return;  // Prea multe erori
    }
    
    int char_index = char_to_index(word[word_index]);
    
    // Match exact
    if (node.children[char_index] != null) {
        buffer[buffer_index] = word[word_index];
        fuzzy_search_helper(node.children[char_index], word, word_index + 1,
                           max_errors, current_errors,
                           buffer, buffer_index + 1,
                           result, result_count);
    }
    
    // Erori permise
    if (current_errors < max_errors) {
        // Substituție
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (i != char_index && node.children[i] != null) {
                buffer[buffer_index] = index_to_char(i);
                fuzzy_search_helper(node.children[i], word, word_index + 1,
                                   max_errors, current_errors + 1,
                                   buffer, buffer_index + 1,
                                   result, result_count);
            }
        }
        
        // Inserare
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (node.children[i] != null) {
                buffer[buffer_index] = index_to_char(i);
                fuzzy_search_helper(node.children[i], word, word_index,
                                   max_errors, current_errors + 1,
                                   buffer, buffer_index + 1,
                                   result, result_count);
            }
        }
        
        // Ștergere
        fuzzy_search_helper(node, word, word_index + 1,
                           max_errors, current_errors + 1,
                           buffer, buffer_index,
                           result, result_count);
    }
}
```

### Complexitate

- **Wildcard search**: O(ALPHABET_SIZE^L) worst case
- **Fuzzy search**: O(ALPHABET_SIZE^E * L) unde E = număr erori

### Exemple din Viața Reală

1. **Wildcard search**: Căutare flexibilă
2. **Fuzzy search**: Toleră erori de scriere
3. **Spell checker**: Verificare ortografie

## 🎯 Concepte Cheie

1. **Wildcard**: Căutare flexibilă
2. **Fuzzy**: Toleră erori
3. **Exponential**: Poate fi costisitor
4. **Flexibil**: Căutare puternică

## 📝 Exemple Practice

```java
// Prefix search cu limită de rezultate
char** prefix_search_limit(Trie trie, char* prefix,
                          int max_results, int* returnSize) {
    // Similar cu autocomplete dar fără limită de lungime
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Autocomplete (Day 137)
- Concepte următoare: Trie - Probleme Complexe (Day 139)

## 💻 Probleme LeetCode

- [Add and Search Word](https://leetcode.com/problems/add-and-search-word-data-structure-design/)
