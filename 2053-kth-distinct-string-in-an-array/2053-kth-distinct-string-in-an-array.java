class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count=0;
        List<String>list=Arrays.asList(arr);
        String ans="";
        for(int i=0;i<arr.length;i++){
            if(list.lastIndexOf(arr[i])==list.indexOf(arr[i])){
                count++;
            }
            if(count==k){
                return arr[i];
            }
        }
        return ans;
        
    }
}