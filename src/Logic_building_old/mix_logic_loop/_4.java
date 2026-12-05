package Logic_building_old.mix_logic_loop;

public class _4 {
    public static void main(String[] args) {

        for (int i = 1; i <= 100; i++) {
            if (digitSum(i) % 3 == 0) {
                System.out.print(i + " ");
            }
        }
    }
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}
