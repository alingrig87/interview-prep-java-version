# Day 134 - Trie: Prefix Search

## 📚 Teorie

### Prefix Search în Trie

Găsește toate cuvintele care încep cu un prefix dat.

### Analogie din Viața Reală

Imaginează-ți că **cauți toate cuvintele care încep cu "app"**:
- Găsești "apple", "application", "apply", etc.
- Folosești Trie pentru eficiență
- Rezultatul: toate cuvintele cu prefix dat

### Găsire Toate Cuvintele cu Prefix

```java
public static void toate_cuvintele_cu_prefix_helper(TrieNode node, char* prefix,
                                      char* buffer, int buffer_index,
                                      char** result, int* result_count) {
    if (node.is_end_of_word) {
        buffer[buffer_index] = '\0';
        result[*result_count] = (char*)new Node() + buffer_index + 1) * sizeof(char));
        strcpy(result[*result_count], prefix);
        strcat(result[*result_count], buffer);
        (*result_count)++;
    }
    
    for (int i = 0; i < ALPHABET_SIZE; i++) {
        if (node.children[i] != null) {
            buffer[buffer_index] = index_to_char(i);
            toate_cuvintele_cu_prefix_helper(node.children[i], prefix,
                                            buffer, buffer_index + 1,
                                            result, result_count);
        }
    }
}

char** toate_cuvintele_cu_prefix(Trie trie, char* prefix, int* returnSize) {
    TrieNode current = trie.root;
    
    // Găsește nodul pentru prefix
    for (int i = 0; prefix[i] != '\0'; i++) {
        int index = char_to_index(prefix[i]);
        if (current.children[index] == null) {
            *returnSize = 0;
            return null;  // Prefix nu există
        }
        current = current.children[index];
    }
    
    // Găsește toate cuvintele din subarbore
    char** result = (char**)new Node());
    char* buffer = (char*)new Node());
    *returnSize = 0;
    
    toate_cuvintele_cu_prefix_helper(current, prefix, buffer, 0, result, returnSize);
    
    // Garbage collector eliberează automat;
    return result;
}
```

### Numără Cuvinte cu Prefix

```java
public static int numara_cuvinte_cu_prefix(Trie trie, char* prefix) {
    TrieNode current = trie.root;
    
    for (int i = 0; prefix[i] != '\0'; i++) {
        int index = char_to_index(prefix[i]);
        if (current.children[index] == null) {
            return 0;  // Prefix nu există
        }
        current = current.children[index];
    }
    
    return current.count;  // Număr de cuvinte care trec prin acest nod
}
```

### Complexitate

- **Găsire toate cuvintele**: O(m + k) unde m = lungime prefix, k = număr cuvinte
- **Numără cuvinte**: O(m)

### Exemple din Viața Reală

1. **Autocomplete**: Sugestii bazate pe prefix
2. **Căutare**: Găsește toate cuvintele cu prefix
3. **Dicționar**: Căutare în dicționar

## 🎯 Concepte Cheie

1. **Prefix search**: Găsește toate cuvintele
2. **DFS**: Parcurge subarborele
3. **O(m + k)**: Eficient
4. **Autocomplete**: Natural pentru Trie

## 📝 Exemple Practice

```java
// Găsește primul cuvânt cu prefix
char* primul_cuvant_cu_prefix(Trie trie, char* prefix) {
    TrieNode current = trie.root;
    
    for (int i = 0; prefix[i] != '\0'; i++) {
        int index = char_to_index(prefix[i]);
        if (current.children[index] == null) {
            return null;
        }
        current = current.children[index];
    }
    
    // Găsește primul cuvânt (cel mai din stânga)
    char* result = (char*)new Node());
    strcpy(result, prefix);
    int len = strlen(prefix);
    
    while (!current.is_end_of_word) {
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (current.children[i] != null) {
                result[len++] = index_to_char(i);
                current = current.children[i];
                break;
            }
        }
    }
    
    result[len] = '\0';
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Insert și Search (Day 133)
- Concepte următoare: Trie - Probleme de Bază (Day 135)

## 💻 Probleme LeetCode

- [Prefix and Suffix Search](https://leetcode.com/problems/prefix-and-suffix-search/)
