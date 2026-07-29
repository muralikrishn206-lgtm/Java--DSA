package linearsearchdsa;

public class secondlargest {
    public static int findsecondlargest(int[] arr){
        int largest=Integer. MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr [i]>largest) {
                secondlargest=largest;
                largest=arr[i];   
            }else{
                (arr [i]>secondlargest&& arr[i] !=largest)

            }

            
            }
            
        }
    }



