# Day 139 - Trie: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Trie

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Maximum XOR

Găsește maximum XOR între un număr și toate numerele dintr-un array.

```java
class TrieNode {
    TrieNode children[2];  // 0 și 1 pentru biți
};

public static void insert_number(TrieNode root, int num) {
    TrieNode current = root;
    for (int i = 31; i >= 0; i--) {
        int bit = (num >> i) & 1;
        if (current.children[bit] == null) {
            current.children[bit] = creare_nod();
        }
        current = current.children[bit];
    }
}

public static int find_max_xor(TrieNode root, int num) {
    TrieNode current = root;
    int result = 0;
    
    for (int i = 31; i >= 0; i--) {
        int bit = (num >> i) & 1;
        int opposite_bit = 1 - bit;
        
        if (current.children[opposite_bit] != null) {
            result |= (1 << i);
            current = current.children[opposite_bit];
        } else {
            current = current.children[bit];
        }
    }
    
    return result;
}
```

### 2. Concatenated Words

Găsește cuvinte care pot fi formate din alte cuvinte.

```java
public static int este_concatenat(Trie trie, char* word, int start, int count) {
    if (start == strlen(word)) {
        return count > 1;  // Trebuie să fie format din cel puțin 2 cuvinte
    }
    
    TrieNode current = trie.root;
    for (int i = start; i < strlen(word); i++) {
        int index = char_to_index(word[i]);
        if (current.children[index] == null) {
            return 0;
        }
        current = current.children[index];
        
        if (current.is_end_of_word) {
            if (este_concatenat(trie, word, i + 1, count + 1)) {
                return 1;
            }
        }
    }
    
    return 0;
}
```

### 3. Replace Words

Înlocuiește cuvintele cu root-urile lor din dicționar.

```java
char* find_root(Trie trie, char* word) {
    TrieNode current = trie.root;
    char* root = (char*)new Node() + 1) * sizeof(char));
    int index = 0;
    
    for (int i = 0; word[i] != '\0'; i++) {
        int char_index = char_to_index(word[i]);
        if (current.children[char_index] == null) {
            // Garbage collector eliberează automat;
            return null;  // Nu s-a găsit root
        }
        
        current = current.children[char_index];
        root[index++] = word[i];
        
        if (current.is_end_of_word) {
            root[index] = '\0';
            return root;  // Root găsit
        }
    }
    
    // Garbage collector eliberează automat;
    return null;
}
```

### Complexitate

- **Maximum XOR**: O(n * 32) pentru insert, O(32) pentru query
- **Concatenated Words**: O(n * L²) unde L = lungime medie
- **Replace Words**: O(n * L) unde n = număr cuvinte, L = lungime medie

### Exemple din Viața Reală

1. **Maximum XOR**: Găsește maximum XOR
2. **Concatenated words**: Găsește cuvinte compuse
3. **Replace words**: Înlocuiește cu root-uri

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Optimizare**: Găsește soluții eficiente
3. **Cazuri speciale**: Gestionează edge cases
4. **Eficient**: O(n * L) sau O(n * 32)

## 📝 Exemple Practice

```java
// Trie pentru numere (binary trie)
class BinaryTrie {
    TrieNode root;
};

public static void insert_binary(BinaryTrie trie, int num) {
    // Inserează numărul ca binar în Trie
}

public static int find_max_xor_binary(BinaryTrie trie, int num) {
    // Găsește maximum XOR
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Advanced Operations (Day 138)
- Concepte următoare: Recapitulare Heap și Trie (Day 140)

## 💻 Probleme LeetCode

- [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/)
- [Concatenated Words](https://leetcode.com/problems/concatenated-words/)
