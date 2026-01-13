# Day 133 - Trie: Insert și Search

## 📚 Teorie

### Insert și Search în Trie

Învață cum să inserezi și să cauți string-uri într-un Trie.

### Analogie din Viața Reală

Imaginează-ți că **adăugi și cauți cuvinte în dicționar**:
- Adaugi cuvinte caracter cu caracter
- Cauți cuvinte parcurgând path-ul
- Rezultatul: inserare și căutare eficientă

### Insert

```java
public static void insert_trie(Trie trie, char* word) {
    TrieNode current = trie.root;
    
    for (int i = 0; word[i] != '\0'; i++) {
        int index = char_to_index(word[i]);
        
        if (current.children[index] == null) {
            current.children[index] = creare_nod();
        }
        
        current.count++;
        current = current.children[index];
    }
    
    current.is_end_of_word = 1;
    current.count++;
}
```

### Search

```java
public static int search_trie(Trie trie, char* word) {
    TrieNode current = trie.root;
    
    for (int i = 0; word[i] != '\0'; i++) {
        int index = char_to_index(word[i]);
        
        if (current.children[index] == null) {
            return 0;  // Nu s-a găsit
        }
        
        current = current.children[index];
    }
    
    return current.is_end_of_word;  // Verifică dacă este sfârșit de cuvânt
}
```

### Search Prefix

```java
public static int search_prefix(Trie trie, char* prefix) {
    TrieNode current = trie.root;
    
    for (int i = 0; prefix[i] != '\0'; i++) {
        int index = char_to_index(prefix[i]);
        
        if (current.children[index] == null) {
            return 0;  // Prefix nu există
        }
        
        current = current.children[index];
    }
    
    return 1;  // Prefix există
}
```

### Complexitate

- **Insert**: O(m) unde m = lungime string
- **Search**: O(m)
- **Search Prefix**: O(m)

### Exemple din Viața Reală

1. **Insert cuvânt**: Adaugi în dicționar
2. **Search cuvânt**: Cauți în dicționar
3. **Search prefix**: Verifici dacă prefix există

## 🎯 Concepte Cheie

1. **Insert**: Adaugă caracter cu caracter
2. **Search**: Parcurge path-ul
3. **O(m)**: Eficient pentru string-uri
4. **Prefix search**: Natural pentru Trie

## 📝 Exemple Practice

```java
// Insert cu verificare
public static int insert_trie_safe(Trie trie, char* word) {
    if (search_trie(trie, word)) {
        return 0;  // Cuvânt deja există
    }
    
    insert_trie(trie, word);
    return 1;  // Inserat cu succes
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Implementare Nod (Day 132)
- Concepte următoare: Trie - Prefix Search (Day 134)

## 💻 Probleme LeetCode

- [Implement Trie](https://leetcode.com/problems/implement-trie-prefix-tree/)
