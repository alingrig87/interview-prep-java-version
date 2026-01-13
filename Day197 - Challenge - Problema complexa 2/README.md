# Day 197 - Challenge: Problema Complexă 2

## 📚 Teorie

### Problema Complexă: Trapping Rain Water II

Calculează câtă apă poate fi capturată într-un grid 2D.

### Analogie din Viața Reală

Imaginează-ți că **măsori apă într-un bazin 2D**:
- Ai un grid cu înălțimi
- Vrei să știi câtă apă poate fi capturată
- Folosești min heap pentru eficiență
- Rezultatul: volum de apă

### Problema

**Trapping Rain Water II**: Calculează câtă apă poate fi capturată într-un grid 2D.

### Soluție cu Min Heap

```java
typedef struct {
    int row;
    int col;
    int height;
} Cell;

public static int compare_cells(const void* a, const void* b) {
    Cell* cell_a = (Cell*)a;
    Cell* cell_b = (Cell*)b;
    return cell_a.height - cell_b.height;
}

public static int trap_rain_water_2d(int** heightMap, int m, int* n) {
    if (m <= 2 || n[0] <= 2) {
        return 0;
    }
    
    int** visited = (int**)new Node());
    for (int i = 0; i < m; i++) {
        visited[i] = (int*)calloc(n[0], sizeof(int));
    }
    
    // Min heap pentru marginile grid-ului
    Cell* heap = (Cell*)new Node());
    int heap_size = 0;
    
    // Adaugă marginile în heap
    for (int i = 0; i < m; i++) {
        heap[heap_size].row = i;
        heap[heap_size].col = 0;
        heap[heap_size].height = heightMap[i][0];
        visited[i][0] = 1;
        heap_size++;
        
        heap[heap_size].row = i;
        heap[heap_size].col = n[0] - 1;
        heap[heap_size].height = heightMap[i][n[0] - 1];
        visited[i][n[0] - 1] = 1;
        heap_size++;
    }
    
    for (int j = 1; j < n[0] - 1; j++) {
        heap[heap_size].row = 0;
        heap[heap_size].col = j;
        heap[heap_size].height = heightMap[0][j];
        visited[0][j] = 1;
        heap_size++;
        
        heap[heap_size].row = m - 1;
        heap[heap_size].col = j;
        heap[heap_size].height = heightMap[m - 1][j];
        visited[m - 1][j] = 1;
        heap_size++;
    }
    
    // Build min heap
    for (int i = (heap_size - 2) / 2; i >= 0; i--) {
        heapify_down_min_cells(heap, heap_size, i);
    }
    
    int water = 0;
    int[] directions[2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    
    while (heap_size > 0) {
        // Extrage minimul
        Cell min = heap[0];
        heap[0] = heap[heap_size - 1];
        heap_size--;
        if (heap_size > 0) {
            heapify_down_min_cells(heap, heap_size, 0);
        }
        
        // Explorează vecinii
        for (int i = 0; i < 4; i++) {
            int new_row = min.row + directions[i][0];
            int new_col = min.col + directions[i][1];
            
            if (new_row >= 0 && new_row < m && 
                new_col >= 0 && new_col < n[0] &&
                !visited[new_row][new_col]) {
                
                visited[new_row][new_col] = 1;
                
                if (heightMap[new_row][new_col] < min.height) {
                    water += min.height - heightMap[new_row][new_col];
                }
                
                // Adaugă în heap
                heap[heap_size].row = new_row;
                heap[heap_size].col = new_col;
                heap[heap_size].height = 
                    (heightMap[new_row][new_col] > min.height) ?
                    heightMap[new_row][new_col] : min.height;
                heap_size++;
                
                // Heapify up
                int index = heap_size - 1;
                while (index > 0) {
                    int parent = (index - 1) / 2;
                    if (heap[parent].height <= heap[index].height) {
                        break;
                    }
                    Cell temp = heap[parent];
                    heap[parent] = heap[index];
                    heap[index] = temp;
                    index = parent;
                }
            }
        }
    }
    
    // Cleanup
    return water;
}
```

### Complexitate

- **Timp**: O(m * n * log(m * n))
- **Spațiu**: O(m * n)

### Exemple din Viața Reală

1. **Trapping rain water**: Calcul apă
2. **Flood fill**: Umplere zone
3. **Water flow**: Flux de apă

## 🎯 Concepte Cheie

1. **Min heap**: Pentru eficiență
2. **BFS-like**: Explorează din exterior
3. **O(m * n * log(m * n))**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Trapping Rain Water I (1D - mai simplu)
public static int trap_rain_water_1d(int* height, int n) {
    int* left_max = (int*)new Node());
    int* right_max = (int*)new Node());
    
    left_max[0] = height[0];
    for (int i = 1; i < n; i++) {
        left_max[i] = (left_max[i - 1] > height[i]) ? left_max[i - 1] : height[i];
    }
    
    right_max[n - 1] = height[n - 1];
    for (int i = n - 2; i >= 0; i--) {
        right_max[i] = (right_max[i + 1] > height[i]) ? right_max[i + 1] : height[i];
    }
    
    int water = 0;
    for (int i = 0; i < n; i++) {
        int min_height = (left_max[i] < right_max[i]) ? left_max[i] : right_max[i];
        water += min_height - height[i];
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return water;
}
```

## 🔗 Legături

- Concepte anterioare: Challenge - Problema Complexă 1 (Day 196)
- Concepte următoare: Challenge - Problema Complexă 3 (Day 198)

## 💻 Probleme LeetCode

- [Trapping Rain Water II](https://leetcode.com/problems/trapping-rain-water-ii/)
