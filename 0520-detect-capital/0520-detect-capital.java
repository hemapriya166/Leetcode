class Solution {
    public boolean detectCapitalUse(String word) {
        int start=0;
        String s="";
        String s1="";
        String s2="";
    
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(Character.isUpperCase(ch)){
                s+=ch;
            
            }
            
            else if(Character.isLowerCase(ch)){
                s1+=ch;
             }  
        }
        if(Character.isUpperCase(word.charAt(0))){
            s2+=word.charAt(0);
         for(int j=1;j<word.length();j++){
            char ch1=word.charAt(j);
            if(Character.isLowerCase(ch1)){
                s2+=ch1;
                
            }
         }
        }
        
        
        if(s.equals(word)){
            return true;
        }
        else if(s1.equals(word)){
            return true;
        }
        else if(s2.equals(word)){
            return true;
        }
        
        
        return false;
    }
}