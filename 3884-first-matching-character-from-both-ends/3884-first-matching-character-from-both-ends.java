class Solution {
    public int firstMatchingIndex(String s) {
       int start=0;
       int end=s.length()-1;
       char ch[]=s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(ch[start]==ch[end]){
                return i;
            }
            else if(ch[start]!=ch[end]){
                start++;
                end--;
            }
        }
        return -1;
    }
}