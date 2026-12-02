class Solution {
    public double findMaxAverage(int[] nums, int k) {


        int right=0;
        int left=0;

        double sum=0;
        double max=Integer.MIN_VALUE;

        for(right=0; right<nums.length; right++){

            sum=sum+nums[right];

            if(right-left+1==k){
                if(sum>max){
                    max=sum;
                }
                sum=sum-nums[left];
                left++;
            }
        }
        return max/k;
 
  }
}