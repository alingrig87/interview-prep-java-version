# Day 136 - Trie: Word Search

## 📚 Teorie

### Word Search cu Trie

Găsește cuvinte într-un grid folosind Trie pentru eficiență.

### Analogie din Viața Reală

Imaginează-ți că **cauți cuvinte într-un puzzle de cuvinte**:
- Ai un grid de litere
- Cauți cuvinte dintr-o listă
- Folosești Trie pentru eficiență
- Rezultatul: găsire rapidă a cuvintelor

### Word Search II

```java
public static void word_search_helper(char** board, int boardSize, int boardColSize,
                       int row, int col, TrieNode node,
                       char* current_word, int word_index,
                       char** result, int* result_count) {
    if (row < 0 || row >= boardSize || col < 0 || col >= boardColSize ||
        board[row][col] == '#') {
        return;  // Out of bounds sau deja vizitat
    }
    
    char c = board[row][col];
    int index = char_to_index(c);
    
    if (node.children[index] == null) {
        return;  // Prefix nu există în Trie
    }
    
    node = node.children[index];
    current_word[word_index] = c;
    current_word[word_index + 1] = '\0';
    
    if (node.is_end_of_word) {
        // Cuvânt găsit
        result[*result_count] = (char*)new Node() * sizeof(char));
        strcpy(result[*result_count], current_word);
        (*result_count)++;
        node.is_end_of_word = 0;  // Evită duplicate
    }
    
    // Marchează ca vizitat
    board[row][col] = '#';
    
    // Explorează în toate direcțiile
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int i = 0; i < 4; i++) {
        int new_row = row + directions[i][0];
        int new_col = col + directions[i][1];
        word_search_helper(board, boardSize, boardColSize,
                          new_row, new_col, node,
                          current_word, word_index + 1,
                          result, result_count);
    }
    
    // Backtrack
    board[row][col] = c;
}

char** find_words(char** board, int boardSize, int* boardColSize,
                  char** words, int wordsSize, int* returnSize) {
    // Construiește Trie din words
    Trie trie = creare_trie();
    for (int i = 0; i < wordsSize; i++) {
        insert_trie(trie, words[i]);
    }
    
    char** result = (char**)new Node());
    *returnSize = 0;
    char* current_word = (char*)new Node());
    
    // Caută în fiecare celulă
    for (int i = 0; i < boardSize; i++) {
        for (int j = 0; j < boardColSize[i]; j++) {
            word_search_helper(board, boardSize, boardColSize[i],
                             i, j, trie.root,
                             current_word, 0,
                             result, returnSize);
        }
    }
    
    // Garbage collector eliberează automat;
    // Șterge Trie
    return result;
}
```

### Complexitate

- **Timp**: O(m * n * 4^L) unde L = lungime medie cuvânt
- **Spațiu**: O(ALPHABET_SIZE * total characters)

### Exemple din Viața Reală

1. **Word search puzzle**: Găsește cuvinte în puzzle
2. **Boggle**: Joc de cuvinte
3. **Crossword**: Rezolvă crossword

## 🎯 Concepte Cheie

1. **DFS pe grid**: Explorează grid-ul
2. **Trie pentru eficiență**: Verifică rapid prefixe
3. **Backtracking**: Revine pentru alte căi
4. **O(m * n * 4^L)**: Eficient cu Trie

## 📝 Exemple Practice

```java
// Word search simplificat (fără Trie)
public static int word_search_simplu(char** board, int boardSize, int boardColSize,
                       char* word, int row, int col, int index) {
    if (index == strlen(word)) {
        return 1;  // Cuvânt găsit
    }
    
    if (row < 0 || row >= boardSize || col < 0 || col >= boardColSize ||
        board[row][col] != word[index]) {
        return 0;
    }
    
    char temp = board[row][col];
    board[row][col] = '#';
    
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int i = 0; i < 4; i++) {
        if (word_search_simplu(board, boardSize, boardColSize,
                              word, row + directions[i][0],
                              col + directions[i][1], index + 1)) {
            board[row][col] = temp;
            return 1;
        }
    }
    
    board[row][col] = temp;
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Trie - Probleme de Bază (Day 135)
- Concepte următoare: Trie - Autocomplete (Day 137)

## 💻 Probleme LeetCode

- [Word Search](https://leetcode.com/problems/word-search/)
- [Word Search II](https://leetcode.com/problems/word-search-ii/)
