package linearsearchdsa;

public class lastoccurrence {
    

    public static int firstoccurrence(int[] arr, int target) {
        int lastindex=-1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                lastindex=i;
            }
        }
        return lastindex;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int target = 5;
        int result = firstoccurrence(arr, target);

        if (result !=-1) {
            System.out.println("First occurrence of " + target + " is at index " + result);
        } else {
            System.out.println("Target " + target + " not found in the array.");
        }
    }
}




