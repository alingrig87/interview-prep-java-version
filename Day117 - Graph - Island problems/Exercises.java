public class Exercises {

/*
 * Day 117 - Graph: Island Problems
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Number of Islands
 * ============================================
 * 
 * Scrie o funcție care numără insulele într-o matrice 2D
 * (1 = pământ, 0 = apă).
 * 
 * HINT: Parcurge matricea și când găsești 1, faci DFS/BFS pentru a marca toată insula
 * HINT: Incrementează contorul pentru fiecare insulă nouă
 * 
 * Exemplu:
 * Input: grid = [["1","1","0"],["0","1","0"],["0","0","1"]]
 * Output: 2 (două insule)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția numIslands
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Max Area of Island
 * ============================================
 * 
 * Scrie o funcție care găsește aria maximă a unei insule.
 * 
 * HINT: Pentru fiecare insulă, calculează aria (numărul de celule)
 * HINT: Returnează maximul
 * 
 * Exemplu:
 * Input: Grid cu insule
 * Output: Aria maximă
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția maxAreaOfIsland
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Island Perimeter
 * ============================================
 * 
 * Scrie o funcție care calculează perimetrul unei insule.
 * 
 * HINT: Perimetrul = numărul de muchii care separă pământ de apă
 * HINT: Pentru fiecare celulă de pământ, verifică vecinii
 * 
 * Exemplu:
 * Input: Grid cu o insulă
 * Output: Perimetrul insulei
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția islandPerimeter
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Count Sub Islands
 * ============================================
 * 
 * Scrie o funcție care numără câte insule din grid2 sunt subinsule
 * ale insulelor din grid1.
 * 
 * HINT: Verifică dacă toate celulele unei insule din grid2
 *       sunt pământ în grid1
 * 
 * Exemplu:
 * Input: Două grid-uri
 * Output: Numărul de subinsule
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția countSubIslands
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Number of Closed Islands
 * ============================================
 * 
 * Scrie o funcție care numără insulele închise (nu ating marginile).
 * 
 * HINT: Elimină insulele care ating marginile
 * HINT: Numără insulele rămase
 * 
 * Exemplu:
 * Input: Grid
 * Output: Numărul de insule închise
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția closedIsland
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 117 - Graph: Island Problems ===\n\n");
    
    System.out.println("Exercițiu 1: Number of Islands\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Max Area of Island\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Island Perimeter\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Count Sub Islands\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Number of Closed Islands\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
