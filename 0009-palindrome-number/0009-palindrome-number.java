class Solution {
    public boolean isPalindrome(int x) {

        int temp=x;
        int sum=0;
        int reminder;

        while(x>0){

            reminder=x%10;
            sum=(sum*10)+reminder;
            x=x/10;
        }
if(sum==temp){
    return true;
}
else{
    return false;
}
        
    }
}