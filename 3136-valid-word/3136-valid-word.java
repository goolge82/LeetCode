class Solution {
    public boolean isValid(String word) {

       if(word.length()<3){
        return false;
       }

       boolean hasVowel=false;
       boolean hasCons=false;

       for(int i=0; i<word.length(); i++){

        char c=word.charAt(i);

        if(c>='0' && c<='9'){
            continue;
        }


        if((c>='a' && c<='z')||(c>='A' && c<='Z')){

            if(c == 'a' || c == 'e' || c == 'i' ||
		                   c == 'o' || c == 'u' ||
		                   c == 'A' || c == 'E' || c == 'I' ||
		                   c == 'O' || c == 'U') {

                            hasVowel=true;
            
        }
        else{
            hasCons=true;
        }
       }
       else{
        return false;
       }
       }
        
        return hasVowel && hasCons;
    }
}