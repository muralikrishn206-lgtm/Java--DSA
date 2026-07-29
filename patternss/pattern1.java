package patternss;

public class pattern1 {
    static void ones(int n ){
        for (int row = 1; row <= n; row++) {
            for (int  col = 1; col<= row; col++) {
                System.out.print("* ");

                
            }
            System.out.println();
            
        }
    }
    public static void main(String[] args) {
    ones(4);
    }

}
