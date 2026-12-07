class Solution {
    public int longestOnes(int[] nums, int k) {

        int left=0;
        int right=0;
        int zerocount=0;
        int max=Integer.MIN_VALUE;

        for(right=0; right<nums.length; right++){

            if(nums[right]==0){
                zerocount++;
            }
            while(zerocount>k){
                if(nums[left]==0){
                    zerocount--;
                }
                left++;
            }

             int len=right-left+1;
                if(len>max){
                    max=len;
                }

        }

        return max;
        
    }
}