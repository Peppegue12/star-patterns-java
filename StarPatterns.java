/** Star patterns built with for loops. */
public class StarPatterns {

    static void triangle(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println("*".repeat(i));
        }
    }

    static void pyramid(int n) {
        for (int i = 0; i < n; i++)
            System.out.println(" ".repeat(n - i - 1) + "*".repeat(2 * i + 1));
    }

    static void upsideDown(int n) {
        for (int i = n - 1; i >= 0; i--)
            System.out.println(" ".repeat(n - i - 1) + "*".repeat(2 * i + 1));
    }

    static void christmasTree(int n) {
        pyramid(n);
        for (int t = 0; t < 2; t++)
            System.out.println(" ".repeat(n - 2) + "|||");
    }

    static void diamond(int n) {
        pyramid(n);
        for (int i = n - 2; i >= 0; i--)
            System.out.println(" ".repeat(n - i - 1) + "*".repeat(2 * i + 1));
    }

    /** Same as pyramid(), but with nested loops (works on any Java version). */
    static void pyramidNestedLoops(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++)
                System.out.print(" ");
            for (int j = 0; j < 2 * i + 1; j++)
                System.out.print("*");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("--- Triangle ---");               triangle(n);           System.out.println();
        System.out.println("--- Pyramid ---");                pyramid(n);            System.out.println();
        System.out.println("--- Pyramid (nested loops) ---"); pyramidNestedLoops(n); System.out.println();
        System.out.println("--- Upside-down ---");            upsideDown(n);         System.out.println();
        System.out.println("--- Christmas tree ---");         christmasTree(n);      System.out.println();
        System.out.println("--- Diamond ---");                diamond(n);
    }
}
