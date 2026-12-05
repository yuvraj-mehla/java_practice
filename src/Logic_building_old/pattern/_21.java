package Logic_building_old.pattern;

public class _21 {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i ++){
            for (int s = i ; s < n; s++){
                System.out.print(" ");
            }
            for (int s = 1; s <= i ; s++){
                System.out.print(s);
            }
            for (int s = i-1 ; s >=1 ; s--){
                System.out.print(s);
            }
            System.out.println();
        }
    }
}
