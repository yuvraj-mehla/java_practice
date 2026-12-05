package Logic_building_old.pattern;

public class _25 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            // leading spaces: n - i
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            // decreasing part: n down to n - i + 1
            for (int j = n; j >= n - i + 1; j--) {
                System.out.print(j);
            }
            // increasing part: n - i + 2 up to n
            for (int j = n - i + 2; j <= n; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}