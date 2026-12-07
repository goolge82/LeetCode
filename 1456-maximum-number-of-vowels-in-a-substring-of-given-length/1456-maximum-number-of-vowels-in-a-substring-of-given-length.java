class Solution {
    public int maxVowels(String s, int k) {
        int left=0;
        int right=0;
        int vowelcount=0;
        int max=Integer.MIN_VALUE;

        for(right=0; right<s.length(); right++){

            if(isVowel(s.charAt(right))){
                vowelcount++;
            }
            if(right-left+1==k){
                if(vowelcount>max){
                    max=vowelcount;
                }
                if(isVowel(s.charAt(left))){
                     vowelcount--;
                }
               left++;             
            }           
        }
         return max;
    }
    public boolean isVowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            return true;
        }

        return false;
    }
}