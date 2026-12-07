class Solution {
   
    public int findMin(int[] nums) {

        boolean flag = false;
        int left = 0;
        int right = nums.length - 1; 

        while(!flag) {

        int mid = (left + right) / 2; 

        if(nums[mid] > nums[right]){
            left = mid+1;
        } 
        
        else if(nums[mid] < nums[right]){
            right = mid;
        }

        if(left == right){
            flag = true;
        }
    
    }   

    return nums[left];

    }

}






