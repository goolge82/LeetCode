class Solution {
    public String reverseWords(String s) {

        String word[]=s.trim().split("\\s+");

        String res="";

        for(int i=word.length-1; i>=0; i--){

            res=res+word[i]+" ";
        }
        res=res.trim();

        return res;

    // String word = "";
    // String res = "";

    // for(int i = s.length()-1; i >= 0; i--) {

    //     if(s.charAt(i) != ' ') {
    //         word = s.charAt(i) + word;
    //     }
    //     else {
    //         res = res + word + " ";
    //         word = "";
    //     }
    // }

    // res = res + word;
    // res=res.trim();

    // return res;
}
}