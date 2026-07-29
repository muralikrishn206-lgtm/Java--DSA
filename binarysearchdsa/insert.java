package binarysearchdsa;

public class insert {
    public int searchinsesrt(int[] num,int target){
        int low=0;
        int high=nums.length-1;
        while (low<=high) {
            int mid=low+(high-low)/2;
            if (nums[mid]==target) {
                return;

                
            }else if(target<nums(mid)){
                high=mid-1;


            }else{
                low=mid+1;
            }
            
        }
    }

}
