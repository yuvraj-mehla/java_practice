package Logic_building_old.mix_logic_loop;

import java.util.Scanner;

public class _5 {
    public static void main(String[] args) {

        //time consuming


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (countOnes(i) % 2 == 0) {
                System.out.print(i + " ");
            }
        }
    }

    static int countOnes(int n) {
        int count = 0;
        while (n > 0) {
            count += n & 1;   // add the last bit
            n >>= 1;          // drop the last bit
        }
        return count;
    }
}
