# Day 189 - Probleme Mixte: Multiple Patterns

## 📚 Teorie

### Probleme Mixte cu Multiple Patterns

Rezolvă probleme care combină multiple pattern-uri și tehnici.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple tehnici
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. LRU Cache

Implementează un LRU (Least Recently Used) Cache.

```java
typedef class Node {
    int key;
    int value;
    Node prev;
    Node next;
} Node;

typedef struct {
    int capacity;
    int size;
    Node* head;
    Node* tail;
    Node** map;  // Hash map pentru acces rapid
} LRUCache;

LRUCache* lru_cache_create(int capacity) {
    LRUCache* cache = (LRUCache*)new Node());
    cache.capacity = capacity;
    cache.size = 0;
    cache.head = null;
    cache.tail = null;
    cache.map = (Node**)calloc(10001, sizeof(Node*));
    return cache;
}

public static void move_to_head(LRUCache* cache, Node* node) {
    if (node == cache.head) {
        return;
    }
    
    // Elimină din poziția curentă
    if (node.prev) node.prev->next = node.next;
    if (node.next) node.next->prev = node.prev;
    if (node == cache.tail) cache.tail = node.prev;
    
    // Adaugă la head
    node.next = cache.head;
    node.prev = null;
    if (cache.head) cache.head->prev = node;
    cache.head = node;
    if (!cache.tail) cache.tail = node;
}

public static int lru_cache_get(LRUCache* cache, int key) {
    if (cache.map[key] == null) {
        return -1;
    }
    
    Node* node = cache.map[key];
    move_to_head(cache, node);
    return node.value;
}

public static void lru_cache_put(LRUCache* cache, int key, int value) {
    if (cache.map[key] != null) {
        Node* node = cache.map[key];
        node.value = value;
        move_to_head(cache, node);
        return;
    }
    
    Node* new_node = (Node*)new Node());
    new_node.key = key;
    new_node.value = value;
    new_node.prev = null;
    new_node.next = cache.head;
    
    if (cache.head) cache.head->prev = new_node;
    cache.head = new_node;
    if (!cache.tail) cache.tail = new_node;
    
    cache.map[key] = new_node;
    cache.size++;
    
    if (cache.size > cache.capacity) {
        // Elimină tail
        Node* to_remove = cache.tail;
        cache.tail = to_remove.prev;
        if (cache.tail) cache.tail->next = null;
        cache.map[to_remove.key] = null;
        // Garbage collector eliberează automat;
        cache.size--;
    }
}
```

### 2. Design Twitter

Implementează un sistem simplificat de Twitter.

```java
typedef struct {
    int userId;
    int tweetId;
    int timestamp;
} Tweet;

typedef struct {
    int* followees;
    int followees_size;
    Tweet* tweets;
    int tweets_size;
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
        obj.users[userId]->followees = null;
        obj.users[userId]->followees_size = 0;
        obj.users[userId]->tweets = null;
        obj.users[userId]->tweets_size = 0;
    }
    
    // Adaugă tweet
    obj.users[userId]->tweets_size++;
    obj.users[userId]->tweets = (Tweet*)realloc(
        obj.users[userId]->tweets,
        obj.users[userId]->tweets_size * sizeof(Tweet));
    obj.users[userId]->tweets[obj.users[userId]->tweets_size - 1].tweetId = tweetId;
    obj.users[userId]->tweets[obj.users[userId]->tweets_size - 1].timestamp = obj.timestamp++;
}

int* twitter_get_news_feed(Twitter* obj, int userId, int* returnSize) {
    // Merge tweets din user și followees
    // Sortează după timestamp
    // Returnează top 10
    // ...
}
```

### 3. Design Add and Search Words Data Structure

Implementează un dicționar cu căutare cu wildcards.

```java
typedef class TrieNode {
    TrieNode children[26];
    int is_end;
} TrieNode;

typedef struct {
    TrieNode* root;
} WordDictionary;

WordDictionary* word_dictionary_create() {
    WordDictionary* dict = (WordDictionary*)new Node());
    dict.root = (TrieNode*)calloc(1, sizeof(TrieNode));
    return dict;
}

public static void word_dictionary_add_word(WordDictionary* obj, char* word) {
    TrieNode* current = obj.root;
    for (int i = 0; word[i] != '\0'; i++) {
        int index = word[i] - 'a';
        if (current.children[index] == null) {
            current.children[index] = (TrieNode*)calloc(1, sizeof(TrieNode));
        }
        current = current.children[index];
    }
    current.is_end = 1;
}

public static int word_dictionary_search_helper(TrieNode* node, char* word, int index) {
    if (node == null) {
        return 0;
    }
    
    if (word[index] == '\0') {
        return node.is_end;
    }
    
    if (word[index] == '.') {
        for (int i = 0; i < 26; i++) {
            if (word_dictionary_search_helper(node.children[i], word, index + 1)) {
                return 1;
            }
        }
        return 0;
    }
    
    int char_index = word[index] - 'a';
    return word_dictionary_search_helper(node.children[char_index], word, index + 1);
}

public static int word_dictionary_search(WordDictionary* obj, char* word) {
    return word_dictionary_search_helper(obj.root, word, 0);
}
```

### Complexitate

- **LRU Cache**: O(1) pentru get și put
- **Design Twitter**: O(n log n) pentru news feed
- **Word Dictionary**: O(m) pentru add, O(26^m) pentru search cu wildcards

### Exemple din Viața Reală

1. **LRU Cache**: Cache eficient
2. **Design Twitter**: Sistem social
3. **Word Dictionary**: Dicționar cu wildcards

## 🎯 Concepte Cheie

1. **Multiple patterns**: Combină tehnici
2. **Design problems**: Probleme de design
3. **Eficient**: Optimizat
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Design Hit Counter
typedef struct {
    int* times;
    int* hits;
    int size;
} HitCounter;

HitCounter* hit_counter_create() {
    HitCounter* counter = (HitCounter*)new Node());
    counter.times = (int*)calloc(300, sizeof(int));
    counter.hits = (int*)calloc(300, sizeof(int));
    counter.size = 300;
    return counter;
}

public static void hit_counter_hit(HitCounter* obj, int timestamp) {
    int index = timestamp % obj.size;
    if (obj.times[index] != timestamp) {
        obj.times[index] = timestamp;
        obj.hits[index] = 1;
    } else {
        obj.hits[index]++;
    }
}

public static int hit_counter_get_hits(HitCounter* obj, int timestamp) {
    int total = 0;
    for (int i = 0; i < obj.size; i++) {
        if (timestamp - obj.times[i] < 300) {
            total += obj.hits[i];
        }
    }
    return total;
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Mixte - Graphs și BFS DFS (Day 188)
- Concepte următoare: Probleme Mixte - Interviuri Reale (Day 190)

## 💻 Probleme LeetCode

- [LRU Cache](https://leetcode.com/problems/lru-cache/)
- [Design Twitter](https://leetcode.com/problems/design-twitter/)
