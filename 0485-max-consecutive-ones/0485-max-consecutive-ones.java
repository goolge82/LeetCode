class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int count=0;
        int max=0;
        for(int right=0; right<nums.length; right++){
            if(nums[right]==1){
                count++;
            }
            if(nums[right]==0){
                count=0;
            }

             if(count>max){
            max=count;
        }
        }
        return max;
        
    }
}