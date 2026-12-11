class Solution {
    public String reverseWords(String s) {

        String word[]=s.trim().split("\\s+");
        String res="";

        for(int i=0; i<word.length; i++){
            String rev="";

        for(int j=word[i].length()-1; j>=0; j--){
            rev=rev+word[i].charAt(j);
        }

        res=res+rev+" ";
        }
        return res.trim();
        
    }
}