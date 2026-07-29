 class productarraydsa {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int[] result=new int[arr.length];
        for (int indexi= 0; indexi < arr.length; indexi++) {
            int product=1;
            for (int indexj = 0; indexj < arr.length; indexj++) {
                if (indexi != indexj) {
                    product = product * arr[indexj];
                }
            }
            result[indexi] = product;


            
        }
        System.out.println("result:");
        for (int indexi = 0; indexi < arr.length; indexi++) {
            System.out.println(result[indexi]+"");
            
        }
        
    }
    
}
