package Logic_building_old.pattern;

public class _18 {
    public static void main(String[] args) {
        int n = 5 ;
        for (int i = 1 ; i <= n ; i++ ){
            for (int j = 0 ; j < i ; j++){
                char x = (char)('A' + j);
                System.out.print(x + " ");
            }

            System.out.println();
        }
    }
}
