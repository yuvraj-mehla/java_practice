package Logic_building_old.math_series;

import java.util.Scanner;

public class _11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n: ");
        int n = sc.nextInt();
        double sum = 0;

        for (int i = 1; i <= n; i++ ){
            System.out.print(Math.pow(2,i)+ "  ");
            sum+=Math.pow(2,i);
        }
        System.out.println("\nSum of series = "+ sum);
    }
}
