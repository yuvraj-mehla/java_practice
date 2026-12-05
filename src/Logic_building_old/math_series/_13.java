package Logic_building_old.math_series;

import java.util.Scanner;

public class _13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter value of 'x' : ");
        int x= sc.nextInt();

        System.out.println("Enter n: ");
        int n = sc.nextInt();
        
        double sum = 0;
        double term = 1;

        for (int i = 0; i <= n; i++) {
            sum += term;
            term *= x;
        }

        System.out.println("Sum of series: "+sum);

        
    }
}
