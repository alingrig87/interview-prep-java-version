# Day 132 - Trie: Implementare Nod

## 📚 Teorie

### Implementare Nod Trie

Implementează structura de bază a unui nod Trie.

### Analogie din Viața Reală

Imaginează-ți că **construiești un nod**:
- Fiecare nod are 26 copii (pentru alfabet englezesc)
- Fiecare copil reprezintă un caracter
- Rezultatul: structură completă pentru stocare string-uri

### Structură Completă

```java
private static final int ALPHABET_SIZE = 26;

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    int is_end_of_word;
    int count;  // Număr de cuvinte care trec prin acest nod
};

TrieNode creare_nod() {
    TrieNode nod = (TrieNode)new Node());
    nod.is_end_of_word = 0;
    nod.count = 0;
    
    for (int i = 0; i < ALPHABET_SIZE; i++) {
        nod.children[i] = null;
    }
    
    return nod;
}
```

### Structură Trie

```java
class Trie {
    TrieNode root;
};

Trie creare_trie() {
    Trie trie = (Trie)new Node());
    trie.root = creare_nod();
    return trie;
}
```

### Funcții Helper

```java
// Convertește caracter în index
public static int char_to_index(char c) {
    return c - 'a';
}

// Convertește index în caracter
char index_to_char(int index) {
    return 'a' + index;
}
```

### Complexitate

- **Creare nod**: O(1)
- **Spațiu per nod**: O(ALPHABET_SIZE)

### Exemple din Viața Reală

1. **Nod Trie**: Unitatea de bază
2. **26 copii**: Pentru alfabet englezesc
3. **Structură**: Baza pentru operații

## 🎯 Concepte Cheie

1. **26 copii**: Pentru alfabet englezesc
2. **is_end_of_word**: Marchează sfârșitul cuvântului
3. **count**: Numără cuvintele
4. **O(1)**: Creare nod

## 📝 Exemple Practice

```java
// Șterge un nod și copiii săi
public static void sterge_nod(TrieNode nod) {
    if (nod == null) {
        return;
    }
    
    for (int i = 0; i < ALPHABET_SIZE; i++) {
        if (nod.children[i] != null) {
            sterge_nod(nod.children[i]);
        }
    }
    
    // Garbage collector eliberează automat;
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Introducere Structură (Day 131)
- Concepte următoare: Trie - Insert și Search (Day 133)

## 💻 Probleme LeetCode

- [Implement Trie](https://leetcode.com/problems/implement-trie-prefix-tree/)
