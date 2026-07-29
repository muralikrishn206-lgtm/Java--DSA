package binarysearch2d;
 class toprightcorner1 {
    public boolean searchMatrix(int[][] matrix,int target){
        int rows= matrix.length;
        int cols= matrix[0].length;
        int row= 0;
        int col= cols-1;
        while (row<rows&&col>=0) {
            if (matrix[row][col]==target) {
                return true;
            

    
        }
        if (matrix[row][col]>target){
            col--;

        }
            else{
            row++;

        }


    }
    return false;


    }
}
public class main{
    public static void main(String[] args) {
        int[][] matrix={
            {1,2,3,4},
            {5,6,7,8},
            {8,9,10,11},
            
            
        };
         toprightcorner1 obj=new toprightcorner1();
       System.out.println(obj.searchMatrix(matrix,5));
 System.out.println(obj.searchMatrix(matrix,15));

    }

}
