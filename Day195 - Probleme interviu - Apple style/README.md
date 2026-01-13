# Day 195 - Probleme Interviu: Apple Style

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


### Probleme în Stilul Apple

Rezolvă probleme care reflectă stilul și dificultatea interviurilor de la Apple.

### Analogie din Viața Reală

Imaginează-ți că **ești la un interviu Apple**:
- Primești probleme despre design și optimizare
- Trebuie să gândești algoritmic
- Optimizezi soluțiile
- Rezultatul: succes la interviu

### 1. Design HashMap

Implementează un hash map simplu.

```java
private static final int BUCKET_SIZE = 1000;

typedef class Node {
    int key;
    int value;
    Node next;
} Node;

typedef struct {
    Node** buckets;
} MyHashMap;

MyHashMap* my_hash_map_create() {
    MyHashMap* map = (MyHashMap*)new Node());
    map.buckets = (Node**)calloc(BUCKET_SIZE, sizeof(Node*));
    return map;
}

public static int hash(int key) {
    return key % BUCKET_SIZE;
}

public static void my_hash_map_put(MyHashMap* obj, int key, int value) {
    int index = hash(key);
    Node* current = obj.buckets[index];
    
    while (current != null) {
        if (current.key == key) {
            current.value = value;
            return;
        }
        current = current.next;
    }
    
    Node* new_node = (Node*)new Node());
    new_node.key = key;
    new_node.value = value;
    new_node.next = obj.buckets[index];
    obj.buckets[index] = new_node;
}

public static int my_hash_map_get(MyHashMap* obj, int key) {
    int index = hash(key);
    Node* current = obj.buckets[index];
    
    while (current != null) {
        if (current.key == key) {
            return current.value;
        }
        current = current.next;
    }
    
    return -1;
}

public static void my_hash_map_remove(MyHashMap* obj, int key) {
    int index = hash(key);
    Node* current = obj.buckets[index];
    
    if (current == null) {
        return;
    }
    
    if (current.key == key) {
        obj.buckets[index] = current.next;
        // Garbage collector eliberează automat;
        return;
    }
    
    while (current.next != null) {
        if (current.next->key == key) {
            Node* to_remove = current.next;
            current.next = to_remove.next;
            // Garbage collector eliberează automat;
            return;
        }
        current = current.next;
    }
}
```

### 2. Design MinStack

Implementează un stack cu operația getMin() în O(1).

```java
typedef struct {
    int* stack;
    int* min_stack;
    int top;
    int capacity;
} MinStack;

MinStack* min_stack_create() {
    MinStack* stack = (MinStack*)new Node());
    stack.capacity = 10000;
    stack.stack = (int*)new Node());
    stack.min_stack = (int*)new Node());
    stack.top = -1;
    return stack;
}

public static void min_stack_push(MinStack* obj, int val) {
    obj.top++;
    obj.stack[obj.top] = val;
    
    if (obj.top == 0) {
        obj.min_stack[obj.top] = val;
    } else {
        obj.min_stack[obj.top] = 
            (val < obj.min_stack[obj.top - 1]) ? 
            val : obj.min_stack[obj.top - 1];
    }
}

public static void min_stack_pop(MinStack* obj) {
    obj.top--;
}

public static int min_stack_top(MinStack* obj) {
    return obj.stack[obj.top];
}

public static int min_stack_get_min(MinStack* obj) {
    return obj.min_stack[obj.top];
}
```

### 3. Design Tic-Tac-Toe

Implementează jocul Tic-Tac-Toe.

```java
typedef struct {
    int n;
    int* rows;
    int* cols;
    int diagonal;
    int anti_diagonal;
} TicTacToe;

TicTacToe* tic_tac_toe_create(int n) {
    TicTacToe* game = (TicTacToe*)new Node());
    game.n = n;
    game.rows = (int*)calloc(n, sizeof(int));
    game.cols = (int*)calloc(n, sizeof(int));
    game.diagonal = 0;
    game.anti_diagonal = 0;
    return game;
}

public static int tic_tac_toe_move(TicTacToe* obj, int row, int col, int player) {
    int add = (player == 1) ? 1 : -1;
    
    obj.rows[row] += add;
    obj.cols[col] += add;
    
    if (row == col) {
        obj.diagonal += add;
    }
    if (row + col == obj.n - 1) {
        obj.anti_diagonal += add;
    }
    
    if (abs(obj.rows[row]) == obj.n ||
        abs(obj.cols[col]) == obj.n ||
        abs(obj.diagonal) == obj.n ||
        abs(obj.anti_diagonal) == obj.n) {
        return player;
    }
    
    return 0;
}
```

### Complexitate

- **HashMap**: O(1) average pentru put/get/remove
- **MinStack**: O(1) pentru toate operațiile
- **TicTacToe**: O(1) pentru move

### Exemple din Viața Reală

1. **HashMap**: Structură de date fundamentală
2. **MinStack**: Stack optimizat
3. **TicTacToe**: Joc simplu

## 🎯 Concepte Cheie

1. **Probleme Apple**: Stil și dificultate
2. **Design problems**: Probleme de design
3. **O(1)**: Optimizat
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Design Parking System
typedef struct {
    int big;
    int medium;
    int small;
} ParkingSystem;

ParkingSystem* parking_system_create(int big, int medium, int small) {
    ParkingSystem* system = (ParkingSystem*)new Node());
    system.big = big;
    system.medium = medium;
    system.small = small;
    return system;
}

public static int parking_system_add_car(ParkingSystem* obj, int carType) {
    if (carType == 1) {
        if (obj.big > 0) {
            obj.big--;
            return 1;
        }
    } else if (carType == 2) {
        if (obj.medium > 0) {
            obj.medium--;
            return 1;
        }
    } else if (carType == 3) {
        if (obj.small > 0) {
            obj.small--;
            return 1;
        }
    }
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Interviu - Microsoft Style (Day 194)
- Concepte următoare: Challenge - Problema Complexă 1 (Day 196)

## 💻 Probleme LeetCode

- [Design HashMap](https://leetcode.com/problems/design-hashmap/)
- [Min Stack](https://leetcode.com/problems/min-stack/)
