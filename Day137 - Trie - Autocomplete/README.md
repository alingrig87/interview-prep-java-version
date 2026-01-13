# Day 137 - Trie: Autocomplete

## 📚 Teorie

### Autocomplete cu Trie

Implementează un sistem de autocomplete folosind Trie.

### Analogie din Viața Reală

Imaginează-ți că **folosești autocomplete în Google**:
- Scrii "app"
- Primești sugestii: "apple", "application", "apply"
- Folosești Trie pentru eficiență
- Rezultatul: sugestii rapide și relevante

### Autocomplete Basic

```java
public static void autocomplete_helper(TrieNode node, char* prefix,
                        char* buffer, int buffer_index,
                        char** suggestions, int* count, int max_suggestions) {
    if (*count >= max_suggestions) {
        return;
    }
    
    if (node.is_end_of_word) {
        buffer[buffer_index] = '\0';
        suggestions[*count] = (char*)new Node() + buffer_index + 1) * sizeof(char));
        strcpy(suggestions[*count], prefix);
        strcat(suggestions[*count], buffer);
        (*count)++;
    }
    
    for (int i = 0; i < ALPHABET_SIZE && *count < max_suggestions; i++) {
        if (node.children[i] != null) {
            buffer[buffer_index] = index_to_char(i);
            autocomplete_helper(node.children[i], prefix,
                               buffer, buffer_index + 1,
                               suggestions, count, max_suggestions);
        }
    }
}

char** autocomplete(Trie trie, char* prefix, int max_suggestions, int* returnSize) {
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
    
    char** suggestions = (char**)new Node());
    char* buffer = (char*)new Node());
    *returnSize = 0;
    
    autocomplete_helper(current, prefix, buffer, 0, suggestions, returnSize, max_suggestions);
    
    // Garbage collector eliberează automat;
    return suggestions;
}
```

### Autocomplete cu Frecvență

```java
typedef struct {
    char* word;
    int frequency;
} WordFrequency;

public static int compare_frequency(const void* a, const void* b) {
    WordFrequency* wa = (WordFrequency*)a;
    WordFrequency* wb = (WordFrequency*)b;
    return wb.frequency - wa.frequency;  // Descrescător
}

public static void autocomplete_frequency_helper(TrieNode node, char* prefix,
                                  char* buffer, int buffer_index,
                                  WordFrequency* suggestions, int* count,
                                  int max_suggestions) {
    if (*count >= max_suggestions) {
        return;
    }
    
    if (node.is_end_of_word) {
        buffer[buffer_index] = '\0';
        suggestions[*count].word = (char*)new Node() + buffer_index + 1) * sizeof(char));
        strcpy(suggestions[*count].word, prefix);
        strcat(suggestions[*count].word, buffer);
        suggestions[*count].frequency = node.count;  // Presupunem că count = frequency
        (*count)++;
    }
    
    for (int i = 0; i < ALPHABET_SIZE && *count < max_suggestions; i++) {
        if (node.children[i] != null) {
            buffer[buffer_index] = index_to_char(i);
            autocomplete_frequency_helper(node.children[i], prefix,
                                        buffer, buffer_index + 1,
                                        suggestions, count, max_suggestions);
        }
    }
}

WordFrequency* autocomplete_frequency(Trie trie, char* prefix,
                                     int max_suggestions, int* returnSize) {
    // Similar cu autocomplete dar cu frequency
    // Sortează după frequency
    WordFrequency* suggestions = (WordFrequency*)new Node());
    // ... implementare similară
    // Sortează după frequency
    qsort(suggestions, *returnSize, sizeof(WordFrequency), compare_frequency);
    return suggestions;
}
```

### Complexitate

- **Autocomplete**: O(m + k) unde m = lungime prefix, k = număr sugestii
- **Autocomplete cu frequency**: O(m + k log k) pentru sortare

### Exemple din Viața Reală

1. **Google search**: Autocomplete în căutare
2. **IDE**: Autocomplete în editor
3. **Mobile keyboard**: Sugestii pe tastatură

## 🎯 Concepte Cheie

1. **Prefix search**: Găsește cuvinte cu prefix
2. **Frequency sorting**: Sortează după frecvență
3. **O(m + k)**: Eficient
4. **Autocomplete**: Natural pentru Trie

## 📝 Exemple Practice

```java
// Autocomplete cu limită de caractere
char** autocomplete_limitat(Trie trie, char* prefix,
                            int max_suggestions, int max_length, int* returnSize) {
    // Similar cu autocomplete dar limitează lungimea cuvintelor
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Word Search (Day 136)
- Concepte următoare: Trie - Advanced Operations (Day 138)

## 💻 Probleme LeetCode

- [Design Search Autocomplete System](https://leetcode.com/problems/design-search-autocomplete-system/)
