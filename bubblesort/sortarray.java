
package bubblesort;
 class sortarray {
    static void bubblesort(int []arr){
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
        public static void main(String[] args) {
            int[] arr={12,34,56,78,90};
            bubblesort(arr);
            for (int num  : arr) {
                System.out.println(num +"");
                
            }
        }
    }


