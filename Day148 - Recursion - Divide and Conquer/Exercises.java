public class Exercises {

/*
 * Day 148 - Recursion: Divide and Conquer
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Merge Sort
 * ============================================
 * 
 * Implementează Merge Sort folosind divide and conquer.
 * 
 * HINT: Divide array-ul în jumătăți, sortează recursiv, apoi combină
 * HINT: Base case: array cu 1 element (deja sortat)
 * 
 * Exemplu:
 * Input: [3, 1, 4, 2, 5]
 * Output: [1, 2, 3, 4, 5]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția mergeSort
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Quick Sort
 * ============================================
 * 
 * Implementează Quick Sort folosind divide and conquer.
 * 
 * HINT: Alege pivot, partitionează, sortează recursiv
 * HINT: Base case: array cu 0 sau 1 element
 * 
 * Exemplu:
 * Input: [3, 1, 4, 2, 5]
 * Output: [1, 2, 3, 4, 5]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția quickSort
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Maximum Subarray (Divide & Conquer)
 * ============================================
 * 
 * Găsește subarray-ul cu suma maximă folosind divide and conquer.
 * 
 * HINT: Divide array-ul în jumătăți, găsește maxim în fiecare, combină
 * HINT: Maxim poate fi în stânga, dreapta, sau trecând prin mijloc
 * 
 * Exemplu:
 * Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6 (subarray [4, -1, 2, 1])
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția maxSubarray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Putere (a^n)
 * ============================================
 * 
 * Calculează a^n folosind divide and conquer.
 * 
 * HINT: a^n = (a^(n/2))^2 dacă n este par
 * HINT: a^n = a * (a^(n/2))^2 dacă n este impar
 * HINT: Base case: n == 0 return 1
 * 
 * Exemplu:
 * Input: a = 2, n = 10
 * Output: 1024
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția power
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Binary Search Recursiv
 * ============================================
 * 
 * Implementează binary search folosind divide and conquer.
 * 
 * HINT: Compară cu mijlocul, continuă în jumătatea potrivită
 * HINT: Base case: left > right (nu găsit) sau arr[mid] == target
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], target = 3
 * Output: 2 (index)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția binarySearch
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 148 - Recursion: Divide and Conquer ===\n\n");
    
    System.out.println("Exercițiu 1: Merge Sort\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Quick Sort\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Maximum Subarray\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Putere (a^n)\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Binary Search Recursiv\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
