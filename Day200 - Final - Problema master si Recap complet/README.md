import java.util.ArrayList;
import java.util.Arrays;

# Day 200 - Final: Problema Master și Recap Complet

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Problema Master: Sistem Complet de Interviu

Rezolvă o problemă master care combină toate conceptele învățate.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu final**:
- Primești o problemă complexă
- Trebuie să aplici toate conceptele învățate
- Optimizezi soluția
- Rezultatul: succes complet

### Problema Master: Design a System

Implementează un sistem complet care combină:
- Arrays și Strings
- Linked Lists și Trees
- Graphs și BFS/DFS
- Dynamic Programming
- Greedy Algorithms
- Backtracking
- Heap și Trie

### Exemplu: Design Twitter (Complet)

```java
typedef class Tweet {
    int tweetId;
    int timestamp;
    Tweet next;
} Tweet;

typedef class User {
    int userId;
    Tweet* tweets;
    int* followees;
    int followees_size;
} User;

typedef struct {
    User** users;
    int timestamp;
} Twitter;

Twitter* twitter_create() {
    Twitter* twitter = (Twitter*)new Node());
    twitter.users = (User**)calloc(501, sizeof(User*));
    twitter.timestamp = 0;
    return twitter;
}

public static void twitter_post_tweet(Twitter* obj, int userId, int tweetId) {
    if (obj.users[userId] == null) {
        obj.users[userId] = (User*)new Node());
        obj.users[userId]->userId = userId;
        obj.users[userId]->tweets = null;
        obj.users[userId]->followees = null;
        obj.users[userId]->followees_size = 0;
    }
    
    Tweet* new_tweet = (Tweet*)new Node());
    new_tweet.tweetId = tweetId;
    new_tweet.timestamp = obj.timestamp++;
    new_tweet.next = obj.users[userId]->tweets;
    obj.users[userId]->tweets = new_tweet;
}

int* twitter_get_news_feed(Twitter* obj, int userId, int* returnSize) {
    // Min heap pentru top 10 tweets
    Tweet** heap = (Tweet**)new Node());
    int heap_size = 0;
    
    // Adaugă tweets din user
    Tweet* current = obj.users[userId]->tweets;
    while (current != null && heap_size < 10) {
        heap[heap_size++] = current;
        current = current.next;
    }
    
    // Adaugă tweets din followees
    if (obj.users[userId] != null) {
        for (int i = 0; i < obj.users[userId]->followees_size; i++) {
            int followee_id = obj.users[userId]->followees[i];
            if (obj.users[followee_id] != null) {
                current = obj.users[followee_id]->tweets;
                while (current != null) {
                    // Adaugă în heap dacă este în top 10
                    // ...
                    current = current.next;
                }
            }
        }
    }
    
    // Sortează heap după timestamp
    // Returnează top 10
    // ...
}
```

### Recap Complet - Toate Conceptele

#### 1. Arrays
- Parcurgere, căutare, sortare
- Two pointers, sliding window
- Prefix sum, Kadane's algorithm

#### 2. Linked Lists
- Operatii de bază
- Reversare, merge, cycle detection

#### 3. Stack și Queue
- LIFO și FIFO
- Probleme cu paranteze, expresii
- BFS cu queue

#### 4. Hash Tables și Sets
- O(1) lookup
- Frequency counting, grouping

#### 5. Trees
- Binary trees, BST
- Traversals: Preorder, Inorder, Postorder, Level order
- Probleme: LCA, path sum, diameter

#### 6. Graphs
- Reprezentări: Adjacency list, matrix
- BFS și DFS
- Shortest path, topological sort

#### 7. Heap
- Max heap, min heap
- Top K elements, merge K sorted

#### 8. Trie
- Prefix tree
- Autocomplete, word search

#### 9. Recursion
- Base case, recursive case
- Divide and conquer, backtracking

#### 10. Dynamic Programming
- 1D DP, 2D DP
- Memoization, tabulation
- Knapsack, LCS, Edit distance

#### 11. Greedy
- Activity selection
- Jump game, gas station

#### 12. Backtracking
- Permutations, combinations, subsets
- N-Queens, Sudoku

### Exemple din Viața Reală

1. **Sistem complet**: Combină toate conceptele
2. **Interviu final**: Problema master
3. **Recap**: Toate conceptele

## 🎯 Concepte Cheie

1. **Toate conceptele**: Recap complet
2. **Problema master**: Combină tot
3. **Optimizare**: Găsește soluții eficiente
4. **Practice**: Aplică toate pattern-urile

## 📝 Exemple Practice

```java
// Recap: Toate conceptele combinate
public static void recap_complet() {
    // 1. Arrays
    int[] arr = {1, 2, 3, 4, 5};
    // Operatii pe arrays
    
    // 2. Linked Lists
    // ListNode head = ...;
    // Operatii pe liste
    
    // 3. Stack și Queue
    // Operatii pe stack și queue
    
    // 4. Hash Tables
    // Operatii pe hash tables
    
    // 5. Trees
    // TreeNode root = ...;
    // Operatii pe trees
    
    // 6. Graphs
    // Graph graph = ...;
    // BFS/DFS
    
    // 7. Heap
    // Heap heap = ...;
    // Operatii pe heap
    
    // 8. Trie
    // Trie trie = ...;
    // Operatii pe trie
    
    // 9. Recursion
    // Funcții recursive
    
    // 10. DP
    // Probleme DP
    
    // 11. Greedy
    // Algoritmi greedy
    
    // 12. Backtracking
    // Probleme backtracking
}
```

## 🔗 Legături

- Concepte anterioare: Challenge - Problema Complexă 4 (Day 199)
- Concepte următoare: Finalizare Challenge 200 Days!

## 💻 Probleme LeetCode

- [All Problems](https://leetcode.com/problemset/all/)
- [Top Interview Questions](https://leetcode.com/problem-list/top-interview-questions/)

## 🎉 Felicitări!

Ai completat **200 Days Interview Preparation Challenge**! 

Ai învățat:
- ✅ Toate structurile de date fundamentale
- ✅ Toți algoritmii esențiali
- ✅ Toate pattern-urile de interviu
- ✅ Probleme practice din interviuri reale

**Continuă să exersezi și mult succes la interviuri!** 🚀
