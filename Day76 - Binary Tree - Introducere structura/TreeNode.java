/**
 * Implementare de la zero a unui nod pentru Binary Tree
 * 
 * Un Binary Tree este o structură de date în care fiecare nod are cel mult doi copii:
 * - left: copilul stâng
 * - right: copilul drept
 */
public class TreeNode {
    public int data;           // Datele stocate în nod
    public TreeNode left;       // Referință către copilul stâng
    public TreeNode right;     // Referință către copilul drept
    
    /**
     * Constructor pentru crearea unui nod nou
     * 
     * @param data Valoarea care va fi stocată în nod
     */
    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
    
    /**
     * Constructor complet
     */
    public TreeNode(int data, TreeNode left, TreeNode right) {
        this.data = data;
        this.left = left;
        this.right = right;
    }
    
    /**
     * Verifică dacă nodul este frunză (nu are copii)
     */
    public boolean isLeaf() {
        return left == null && right == null;
    }
    
    /**
     * Returnează reprezentarea string a nodului
     */
    @Override
    public String toString() {
        return String.valueOf(data);
    }
}

