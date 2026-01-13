# Day 140 - Recapitulare Heap și Trie

## 📚 Teorie

### Recapitulare Completă Heap și Trie

Recapitulează toate conceptele învățate despre Heap și Trie.

### Heap - Concepte Cheie

#### 1. Structură
- **Complete Binary Tree**: Toate nivelele pline
- **Heap Property**: Max/Min heap
- **Array Representation**: Reprezentare eficientă

#### 2. Operații
- **Insert**: O(log n)
- **Extract**: O(log n)
- **Get Max/Min**: O(1)
- **Build Heap**: O(n)

#### 3. Aplicații
- Priority queue
- Top K elements
- Heap sort
- Median finder

### Trie - Concepte Cheie

#### 1. Structură
- **Prefix Tree**: Structură bazată pe prefixe
- **26 copii**: Pentru alfabet englezesc
- **is_end_of_word**: Marchează sfârșitul

#### 2. Operații
- **Insert**: O(m) unde m = lungime string
- **Search**: O(m)
- **Prefix Search**: O(m + k)
- **Autocomplete**: O(m + k)

#### 3. Aplicații
- Dictionary
- Autocomplete
- Spell checker
- IP routing

### Comparație

| Caracteristică | Heap | Trie |
|---------------|------|------|
| **Structură** | Complete binary tree | Prefix tree |
| **Căutare** | O(log n) | O(m) |
| **Insert** | O(log n) | O(m) |
| **Spațiu** | O(n) | O(ALPHABET_SIZE * total chars) |
| **Aplicații** | Priority queue, Top K | Dictionary, Autocomplete |

### Probleme Rezolvate

1. ✅ Max/Min Heap implementare
2. ✅ Top K elements
3. ✅ Merge K sorted arrays
4. ✅ Trie insert și search
5. ✅ Prefix search
6. ✅ Autocomplete
7. ✅ Word search

### Exemple din Viața Reală

1. **Heap**: Priority queue, scheduling
2. **Trie**: Dictionary, autocomplete, spell checker
3. **Ambele**: Structuri eficiente pentru aplicații specifice

## 🎯 Concepte Cheie

1. **Heap**: Priority queue eficient
2. **Trie**: String operations eficiente
3. **O(log n) vs O(m)**: Trade-off între structuri
4. **Aplicații**: Diverse și puternice

## 📝 Exemple Practice

```java
// Recapitulare: Combină Heap și Trie
class AutocompleteSystem {
    Trie trie;
    MaxHeap suggestions_heap;
};

public static void autocomplete_system_add(AutocompleteSystem system, char* word, int frequency) {
    insert_trie(system.trie, word);
    // Adaugă în heap pentru sugestii sortate
}

char** autocomplete_system_search(AutocompleteSystem system, char* prefix, int* returnSize) {
    // Folosește Trie pentru prefix search
    // Folosește Heap pentru sortare după frequency
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Probleme Complexe (Day 139)
- Concepte următoare: Recursion - Introducere Concept (Day 141)

## 💻 Probleme LeetCode

- [Heap Tag](https://leetcode.com/tag/heap-priority-queue/)
- [Trie Tag](https://leetcode.com/tag/trie/)
