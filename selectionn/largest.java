package selectionn;

import java.util.Arrays;

public class largest {
    public static int findkthLargest(int[] nums,int k){
        Arrays.sort(nums);
        return nums[nums.length-k];

    }
    public static void main(String[] args) {
        int[] nums={3,2,1,5,6,4};
        int k=5;
        System.out.println(findkthLargest(nums, k));

    }

}
