package Logic_building_old.math_series;

import java.util.Scanner;

public class _5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first term (a): ");
        double a = sc.nextDouble();

        System.out.print("Enter common ratio (r): ");
        double r = sc.nextDouble();

        System.out.print("Enter number of terms (n): ");
        int n = sc.nextInt();

        System.out.println("First " + n + " terms of the GP:");
        for (int i = 0; i < n; i++) {
            double term = a * Math.pow(r, i);   // nth term formula: a * r^(n-1)
            System.out.print(term + (i < n - 1 ? ", " : "\n"));
        }

        sc.close();
    }
}
