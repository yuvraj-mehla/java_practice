package Logic_building_old.pattern;

import java.util.Scanner;

public class _7 {
    public static void main(String[] args) {
        System.out.println("Print star in even numbers");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n:");
        int n = sc.nextInt();

        for (int i = 1; i <= n ; i++){
            for (int j = 1; j <= 2 * i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
