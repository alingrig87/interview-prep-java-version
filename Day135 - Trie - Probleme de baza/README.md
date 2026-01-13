# Day 135 - Trie: Probleme de Bază

## 📚 Teorie

### Probleme de Bază cu Trie

Rezolvă probleme fundamentale folosind Trie.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici conceptele învățate
- Rezolvi probleme reale
- Optimizezi soluțiile
- Rezultatul: înțelegere profundă

### 1. Longest Common Prefix

Găsește cel mai lung prefix comun pentru toate cuvintele.

```java
char* longest_common_prefix_trie(Trie trie) {
    TrieNode current = trie.root;
    char* result = (char*)new Node());
    int index = 0;
    
    while (1) {
        int num_children = 0;
        int child_index = -1;
        
        // Numără copiii
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (current.children[i] != null) {
                num_children++;
                child_index = i;
            }
        }
        
        // Dacă are mai mult de un copil sau este sfârșit de cuvânt, oprește
        if (num_children != 1 || current.is_end_of_word) {
            break;
        }
        
        result[index++] = index_to_char(child_index);
        current = current.children[child_index];
    }
    
    result[index] = '\0';
    return result;
}
```

### 2. Count Words

Numără totalul de cuvinte din Trie.

```java
public static int numara_cuvinte_trie(TrieNode node) {
    if (node == null) {
        return 0;
    }
    
    int count = 0;
    if (node.is_end_of_word) {
        count++;
    }
    
    for (int i = 0; i < ALPHABET_SIZE; i++) {
        if (node.children[i] != null) {
            count += numara_cuvinte_trie(node.children[i]);
        }
    }
    
    return count;
}
```

### 3. Delete Word

Șterge un cuvânt din Trie.

```java
public static int delete_word_trie(TrieNode node, char* word, int index) {
    if (node == null) {
        return 0;  // Cuvânt nu există
    }
    
    if (index == strlen(word)) {
        if (!node.is_end_of_word) {
            return 0;  // Cuvânt nu există
        }
        
        node.is_end_of_word = 0;
        
        // Verifică dacă nodul poate fi șters
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (node.children[i] != null) {
                return 1;  // Nodul are copii, nu poate fi șters
            }
        }
        
        return 2;  // Nodul poate fi șters
    }
    
    int char_index = char_to_index(word[index]);
    int result = delete_word_trie(node.children[char_index], word, index + 1);
    
    if (result == 2) {
        // Garbage collector eliberează automat;
        node.children[char_index] = null;
        
        // Verifică dacă nodul curent poate fi șters
        if (!node.is_end_of_word) {
            for (int i = 0; i < ALPHABET_SIZE; i++) {
                if (node.children[i] != null) {
                    return 1;
                }
            }
            return 2;
        }
    }
    
    return result;
}
```

### Complexitate

- **Longest Common Prefix**: O(m * n) unde m = lungime medie, n = număr cuvinte
- **Count Words**: O(total characters)
- **Delete Word**: O(m)

### Exemple din Viața Reală

1. **Longest prefix**: Găsește prefix comun
2. **Count words**: Numără cuvintele
3. **Delete word**: Șterge cuvinte

## 🎯 Concepte Cheie

1. **Longest prefix**: Găsește prefix comun
2. **Count**: Numără cuvintele
3. **Delete**: Șterge cuvinte
4. **O(m)**: Eficient

## 📝 Exemple Practice

```java
// Verifică dacă Trie este gol
public static int este_trie_gol(Trie trie) {
    for (int i = 0; i < ALPHABET_SIZE; i++) {
        if (trie.root->children[i] != null) {
            return 0;
        }
    }
    return 1;
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Prefix Search (Day 134)
- Concepte următoare: Trie - Word Search (Day 136)

## 💻 Probleme LeetCode

- [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/)
