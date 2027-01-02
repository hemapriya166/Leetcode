class Solution {
    public int secondHighest(String s) {
       // int arr[]=new int[s.length()];
        char ch[]=s.toCharArray();
        TreeSet<Character>set=new TreeSet<>();
        int k=0;
        int ans=-1;
        for(int i=0;i<ch.length;i++){
            if(Character.isDigit(ch[i])){
               // arr[k]=ch[i];
                //k++;
                set.add(ch[i]);
            }
            
        }
       Character[] arr=set.toArray(new Character[0]);
        if(arr.length<2){
            return -1;
        }
        
        return Character.getNumericValue(arr[arr.length-2]);
    }
}