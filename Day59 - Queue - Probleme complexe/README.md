# Day 59 - Queue: Probleme Complexe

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


### Probleme Complexe cu Queue

Acum că ai învățat toate conceptele fundamentale despre queue, putem rezolva probleme complexe care combină multiple tehnici.

### Analogie din Viața Reală

Imaginează-ți că ești un **manager de operațiuni**:
- Gestionezi multiple cozi de task-uri
- Optimizezi procesarea pentru eficiență maximă
- Gestionezi priorități și resurse
- Rezultatul: sistem eficient și optimizat

### 1. Design Twitter

Implementează un sistem simplificat de Twitter cu feed și follow.

```java
typedef struct {
    int userId;
    int tweetId;
    int timestamp;
} Tweet;

typedef struct {
    Tweet* tweets;
    int capacity;
    int size;
} UserTweets;

typedef struct {
    UserTweets* users;
    int** following;  // Matrice de follow
    int user_count;
    int timestamp;
} Twitter;

Twitter* twitterCreate() {
    Twitter* twitter = (Twitter*)new Node());
    twitter.user_count = 500;
    twitter.timestamp = 0;
    twitter.users = (UserTweets*)calloc(twitter.user_count, sizeof(UserTweets));
    twitter.following = (int**)calloc(twitter.user_count, sizeof(int*));
    
    for (int i = 0; i < twitter.user_count; i++) {
        twitter.users[i].capacity = 10;
        twitter.users[i].size = 0;
        twitter.users[i].tweets = (Tweet*)new Node());
        twitter.following[i] = (int*)calloc(twitter.user_count, sizeof(int));
        twitter.following[i][i] = 1;  // Follow yourself
    }
    
    return twitter;
}

public static void twitterPostTweet(Twitter* obj, int userId, int tweetId) {
    UserTweets* user = &obj.users[userId];
    
    // Redimensionează dacă e necesar
    if (user.size >= user.capacity) {
        user.capacity *= 2;
        user.tweets = (Tweet*)realloc(user.tweets, user.capacity * sizeof(Tweet));
    }
    
    // Adaugă tweet la început (cele mai recente primele)
    for (int i = user.size; i > 0; i--) {
        user.tweets[i] = user.tweets[i - 1];
    }
    
    user.tweets[0].userId = userId;
    user.tweets[0].tweetId = tweetId;
    user.tweets[0].timestamp = obj.timestamp++;
    user.size++;
    
    // Păstrează doar ultimele 10 tweet-uri
    if (user.size > 10) {
        user.size = 10;
    }
}

int* twitterGetNewsFeed(Twitter* obj, int userId, int* returnSize) {
    // Folosește merge k sorted lists pentru a obține top 10
    int* feed = (int*)new Node());
    int feed_size = 0;
    
    int[] indices = {0};
    int[] heap[3];  // [timestamp, userId, tweetIndex]
    int heap_size = 0;
    
    // Adaugă primele tweet-uri din toți utilizatorii urmăriți
    for (int i = 0; i < obj.user_count; i++) {
        if (obj.following[userId][i] && obj.users[i].size > 0) {
            heap[heap_size][0] = -obj.users[i].tweets[0].timestamp;  // Max heap
            heap[heap_size][1] = i;
            heap[heap_size][2] = 0;
            heap_size++;
        }
    }
    
    // Heapify
    for (int i = heap_size / 2 - 1; i >= 0; i--) {
        // Heapify down
    }
    
    // Extrage top 10
    while (heap_size > 0 && feed_size < 10) {
        int max_timestamp = -heap[0][0];
        int max_user = heap[0][1];
        int max_index = heap[0][2];
        
        feed[feed_size++] = obj.users[max_user].tweets[max_index].tweetId;
        
        // Avansează la următorul tweet al acestui user
        if (max_index + 1 < obj.users[max_user].size) {
            heap[0][0] = -obj.users[max_user].tweets[max_index + 1].timestamp;
            heap[0][2] = max_index + 1;
        } else {
            // Elimină din heap
            heap[0] = heap[heap_size - 1];
            heap_size--;
        }
        
        // Heapify down
    }
    
    *returnSize = feed_size;
    return feed;
}

public static void twitterFollow(Twitter* obj, int followerId, int followeeId) {
    obj.following[followerId][followeeId] = 1;
}

public static void twitterUnfollow(Twitter* obj, int followerId, int followeeId) {
    if (followerId != followeeId) {
        obj.following[followerId][followeeId] = 0;
    }
}
```

### 2. Design Hit Counter

Implementează un contor de hit-uri pentru ultimele 5 minute.

```java
typedef struct {
    int* timestamps;
    int* hits;
    int size;
    int capacity;
} HitCounter;

HitCounter* hitCounterCreate() {
    HitCounter* counter = (HitCounter*)new Node());
    counter.capacity = 300;  // 5 minute = 300 secunde
    counter.size = 0;
    counter.timestamps = (int*)new Node());
    counter.hits = (int*)calloc(counter.capacity, sizeof(int));
    return counter;
}

public static void hitCounterHit(HitCounter* obj, int timestamp) {
    // Elimină hit-uri mai vechi de 5 minute
    while (obj.size > 0 && obj.timestamps[obj.size - 1] <= timestamp - 300) {
        obj.size--;
    }
    
    // Adaugă hit-ul curent
    if (obj.size < obj.capacity) {
        obj.timestamps[obj.size] = timestamp;
        obj.hits[obj.size]++;
        obj.size++;
    }
}

public static int hitCounterGetHits(HitCounter* obj, int timestamp) {
    // Elimină hit-uri vechi
    while (obj.size > 0 && obj.timestamps[obj.size - 1] <= timestamp - 300) {
        obj.size--;
    }
    
    int total = 0;
    for (int i = 0; i < obj.size; i++) {
        if (obj.timestamps[i] > timestamp - 300) {
            total += obj.hits[i];
        }
    }
    
    return total;
}
```

### 3. Moving Average from Data Stream

Calculează media mobilă pentru ultimele k elemente.

```java
typedef struct {
    int* window;
    int size;
    int capacity;
    int sum;
    int front;
    int rear;
} MovingAverage;

MovingAverage* movingAverageCreate(int size) {
    MovingAverage* ma = (MovingAverage*)new Node());
    ma.capacity = size;
    ma.size = 0;
    ma.sum = 0;
    ma.front = 0;
    ma.rear = -1;
    ma.window = (int*)new Node());
    return ma;
}

double movingAverageNext(MovingAverage* obj, int val) {
    if (obj.size < obj.capacity) {
        // Coada nu este plină
        obj.rear = (obj.rear + 1) % obj.capacity;
        obj.window[obj.rear] = val;
        obj.sum += val;
        obj.size++;
    } else {
        // Elimină elementul vechi
        obj.sum -= obj.window[obj.front];
        obj.front = (obj.front + 1) % obj.capacity;
        
        // Adaugă elementul nou
        obj.rear = (obj.rear + 1) % obj.capacity;
        obj.window[obj.rear] = val;
        obj.sum += val;
    }
    
    return (double)obj.sum / obj.size;
}
```

### Complexitate

- **Twitter**: O(1) post, O(k log k) feed - unde k este numărul de utilizatori urmăriți
- **Hit Counter**: O(1) hit, O(n) getHits - unde n este numărul de hit-uri
- **Moving Average**: O(1) pentru ambele operații

### Exemple din Viața Reală

1. **Twitter**: Sistem de social media cu feed și follow
2. **Hit counter**: Monitorizează traficul web
3. **Moving average**: Analizează trend-uri în timp real
4. **Task scheduling**: Gestionează task-uri cu priorități

## 🎯 Concepte Cheie

1. **Queue pentru stream-uri**: Procesează date în flux
2. **Circular buffer**: Eficient pentru window-uri fixe
3. **Merge k sorted**: Combină multiple surse sortate
4. **Time-based**: Gestionează elemente bazate pe timp

## 📝 Exemple Practice

```java
// Design un sistem de task queue cu priorități
typedef struct {
    int taskId;
    int priority;
    int timestamp;
} Task;

// Folosește priority queue pentru a gestiona task-urile
```

## 🔗 Legături

- Concepte anterioare: Queue - Probleme cu BFS (Day 58)
- Concepte următoare: Recapitulare Stack și Queue (Day 60)

## 💻 Probleme LeetCode

- [Design Twitter](https://leetcode.com/problems/design-twitter/)
- [Design Hit Counter](https://leetcode.com/problems/design-hit-counter/)
- [Moving Average from Data Stream](https://leetcode.com/problems/moving-average-from-data-stream/)
