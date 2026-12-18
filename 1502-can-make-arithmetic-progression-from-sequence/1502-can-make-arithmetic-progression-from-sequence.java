class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        int diff=0;
        int diff1=0;
        Arrays.sort(arr);
        for(int i=2;i<arr.length;i++){
            diff=arr[i]-arr[i-1];
            diff1=arr[i-1]-arr[i-2];
            if(diff!=diff1){
                return false;
            }
           
            
        }
        return true;
    }
}