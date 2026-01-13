import java.util.ArrayList;
import java.util.Arrays;

# Day 198 - Challenge: Problema Complexă 3

## 📚 Teorie

### Problema Complexă: Word Ladder II

Găsește toate secvențele de transformare de la beginWord la endWord.

### Analogie din Viața Reală

Imaginează-ți că **găsești toate căile de transformare**:
- Ai un cuvânt de start și unul de final
- Vrei toate secvențele posibile
- Folosești BFS pentru shortest paths
- Rezultatul: toate secvențele

### Problema

**Word Ladder II**: Găsește toate secvențele de transformare de la beginWord la endWord.

### Soluție cu BFS + Backtracking

```java
typedef struct {
    char* word;
    int level;
    Node parent;
} Node;

char*** find_ladders(char* beginWord, char* endWord, char** wordList, int wordListSize,
                    int* returnSize, int** returnColumnSizes) {
    // BFS pentru a găsi toate shortest paths
    // Backtracking pentru a reconstrui path-urile
    
    int* visited = (int*)calloc(wordListSize, sizeof(int));
    int* distance = (int*)new Node());
    Node** queue = (Node**)new Node());
    int front = 0, rear = -1;
    
    // Găsește beginWord în listă
    int begin_index = -1;
    for (int i = 0; i < wordListSize; i++) {
        if (strcmp(wordList[i], beginWord) == 0) {
            begin_index = i;
            break;
        }
    }
    
    if (begin_index == -1) {
        // Adaugă beginWord la listă
        wordListSize++;
        wordList = (char**)realloc(wordList, wordListSize * sizeof(char*));
        wordList[wordListSize - 1] = beginWord;
        begin_index = wordListSize - 1;
    }
    
    // BFS
    Node* start = (Node*)new Node());
    start.word = beginWord;
    start.level = 0;
    start.parent = null;
    
    rear++;
    queue[rear] = start;
    visited[begin_index] = 1;
    distance[begin_index] = 0;
    
    int min_level = INT_MAX;
    
    while (front <= rear) {
        Node* current = queue[front];
        front++;
        
        if (current.level > min_level) {
            continue;
        }
        
        if (strcmp(current.word, endWord) == 0) {
            min_level = current.level;
        }
        
        // Găsește vecini (cuvinte care diferă cu un caracter)
        for (int i = 0; i < wordListSize; i++) {
            if (visited[i] && distance[i] < current.level + 1) {
                continue;
            }
            
            int diff = 0;
            for (int j = 0; current.word[j] != '\0'; j++) {
                if (current.word[j] != wordList[i][j]) {
                    diff++;
                }
            }
            
            if (diff == 1) {
                if (!visited[i] || distance[i] == current.level + 1) {
                    Node* neighbor = (Node*)new Node());
                    neighbor.word = wordList[i];
                    neighbor.level = current.level + 1;
                    neighbor.parent = current;
                    
                    if (!visited[i]) {
                        rear++;
                        queue[rear] = neighbor;
                        visited[i] = 1;
                        distance[i] = current.level + 1;
                    }
                }
            }
        }
    }
    
    // Reconstruiește toate path-urile cu backtracking
    // ...
    
    return result;
}
```

### Complexitate

- **Timp**: O(V + E) pentru BFS + O(2^V) pentru backtracking worst case
- **Spațiu**: O(V) pentru BFS + O(2^V) pentru rezultate

### Exemple din Viața Reală

1. **Word ladder**: Transformare cuvinte
2. **Shortest paths**: Găsește toate căile
3. **BFS + Backtracking**: Combină tehnici

## 🎯 Concepte Cheie

1. **BFS**: Pentru shortest paths
2. **Backtracking**: Pentru toate path-urile
3. **Combinare**: Folosește multiple tehnici
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Word Ladder I (doar lungimea)
public static int ladder_length(char* beginWord, char* endWord, char** wordList, int wordListSize) {
    // BFS simplu pentru shortest path
    // Returnează doar lungimea
}
```

## 🔗 Legături

- Concepte anterioare: Challenge - Problema Complexă 2 (Day 197)
- Concepte următoare: Challenge - Problema Complexă 4 (Day 199)

## 💻 Probleme LeetCode

- [Word Ladder II](https://leetcode.com/problems/word-ladder-ii/)
