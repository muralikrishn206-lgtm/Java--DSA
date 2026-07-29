 class arraysdsa {
    public static void main(String[] args) {
        int [] arr={ 10,25,15,40,50};
        System.out.println("Array:");
        for(int i =0;i<arr.length;i++){
            System.out.println(arr[i]+ "");

        }
        int sum=0;
        for(int i=0; i<arr.length;i++){
            sum +=arr[i];
            System.out.println("\nSum="+sum);


        }
        double average=(double) sum/arr.length;
        System.out.println("average="+average);
        int largest=arr[0];
        for( int i=0; i<arr.length; i++){
            if (arr[i]>largest){
                arr[i]=largest;

                
            }

        }
        int smallest=arr[0];
        for( int i=0; i<arr.length; i++){
            if (arr[i]<smallest){
                arr[i]=smallest;

                
            }
            System.out.println("largest="+ largest);
            System.out.println("smallest="+ smallest);


        }
        int key=23;
        boolean found=false;
        for( int i=0; i< arr .length;i++){
            if (arr[i]==key) {
                System.out.println(key+"found at index"+i);
                found=true;
                break;


                
            }

        }
        if(! found){
            System.out.println("not found");
        }
        System.out.println("reverse array:");
        for(int i=arr.length; i>=0; i--){
            System.out.println(arr[i]+"");

        }




    }

    
}
