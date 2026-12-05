package Logic_building_old.math_series;

import java.util.Scanner;

public class _4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter common difference (d): ");
        double d = sc.nextDouble();

        System.out.print("Enter number of terms (n): ");
        int n = sc.nextInt();

        System.out.println("First " + n + " terms of the AP:");
        for (int i = 0; i < n; i++) {
            double term = a + i * d;
            System.out.print(term + (i < n - 1 ? ", " : "\n"));
        }

        sc.close();
    }
}
