package Logic_building_old.math_series;

import java.util.Scanner;

public class _10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();

        double sum = 0;

        for (int i = 1; i <= n ; i++){
            sum += (double) 1/i;
        }
        System.out.println("Sum of series is: "+sum);

    }
}
