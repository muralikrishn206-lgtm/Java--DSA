package patternss;

public class pattern3 {static void ones(int n ){
        for (int row = 1; row <= n; row++) {
            for (int  col = 1; col<= n-row; col++) {
                System.out.print("* ");

                
            }
            System.out.println();
            
        }
    }
    public static void main(String[] args) {
    ones(4);
    }

}


