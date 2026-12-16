class Solution {
    public boolean isPalindrome(int x) {

        String s=String.valueOf(x);

        int left=0;
        int right=s.length()-1;

        boolean r=true;

        while(left<right){

            if(s.charAt(left)!=s.charAt(right)){
                r=false;
                break;
            }

            left++;
            right--;
        }

        if(r){
            return true;
        }
        else{
            return false;
        }
        
    }
}