class Solution {
    public String resultingString(String s) {
        Stack<Character>st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            if(st.isEmpty()){
                st.push(ch1);
                
            }
    
            else{
                char ch2=st.peek();
                if(Math.abs(ch2-ch1)==1||ch1=='a'&&ch2=='z'||ch1=='z'&&ch2=='a'){
                  st.pop();
                  
                }
                else{
                    st.push(ch1);
                }
            }
        }
        for(char ch:st){
            sb.append(ch);
        }
        return sb.toString();
    
    }
}