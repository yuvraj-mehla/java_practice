package Logic_building_old.pattern;

public class _14 {
    public static void main(String[] args) {
        int n = 7;
        int x = 1;
        for (int i = 1 ; i <= n ; i ++){
            for(int j = 1 ; j <= i; j++){
                System.out.print(x % 10 + " ");
                x++;
            }
            System.out.println();
        }
    }
}
