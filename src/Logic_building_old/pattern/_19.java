package Logic_building_old.pattern;

public class _19 {
    public static void main(String[] args) {
        int n = 5;
        char x = 'A';
        for (int i = 1 ; i <= n ; i++){
            for (int s = i ; s < n; s++){
                System.out.print(" ");
            }
            for (int j = 1; j <= (2*i-1) ; j ++){
                System.out.print(x);
                x++;
            }
            System.out.println();
        }
    }
}
