public class Exercises {

/*
 * Day 66 - Hash Table: Two Sum
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Two Sum - Găsire Indicii
 * ============================================
 * 
 * Scrie o funcție care găsește doi indici astfel încât suma elementelor
 * la acești indici să fie egală cu ținta, folosind hash table.
 * 
 * HINT: Parcurge array-ul și pentru fiecare element, verifică dacă
 *       target - element există în hash table
 * HINT: Dacă da, ai găsit perechea
 * 
 * Exemplu:
 * Input: arr = [2, 7, 11, 15], target = 9
 * Output: (0, 1) sau indicii 0 și 1
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția twoSum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Two Sum - Toate Perechile
 * ============================================
 * 
 * Scrie o funcție care găsește toate perechile de indici cu suma țintă.
 * 
 * HINT: Similar cu exercițiul anterior, dar colectează toate perechile
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], target = 6
 * Output: [(0, 4), (1, 3)]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția twoSumAll
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Two Sum - Array Sortat
 * ============================================
 * 
 * Scrie o funcție care găsește perechea într-un array sortat
 * (folosind two pointers, nu hash table, pentru comparație).
 * 
 * HINT: Folosește two pointers: left și right
 * HINT: Dacă suma < target, incrementează left
 * HINT: Dacă suma > target, decrementează right
 * 
 * Exemplu:
 * Input: arr = [2, 7, 11, 15], target = 9
 * Output: (0, 1)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția twoSumSorted
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Two Sum - Closest to Target
 * ============================================
 * 
 * Scrie o funcție care găsește perechea a căror sumă este cea mai apropiată
 * de țintă (fără să o depășească).
 * 
 * HINT: Folosește hash table și ține minte cea mai bună sumă
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], target = 6
 * Output: Perechea (2, 4) cu suma 6
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția twoSumClosest
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Two Sum - Multiple Targets
 * ============================================
 * 
 * Scrie o funcție care găsește perechi pentru multiple ținte simultan.
 * 
 * HINT: Construiește hash table o dată
 * HINT: Pentru fiecare țintă, găsește perechea
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], targets = [6, 7, 8]
 * Output: Perechi pentru fiecare țintă
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția twoSumMultiple
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 66 - Hash Table: Two Sum ===\n\n");
    
    System.out.println("Exercițiu 1: Two Sum - Găsire Indicii\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Two Sum - Toate Perechile\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Two Sum - Array Sortat\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Two Sum - Closest to Target\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Two Sum - Multiple Targets\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
