class Solution {
    public int sumOfUnique(int[] nums) {
        int arr[]=new int[nums.length];
        int count=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            count=0;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
              
            }
            if(count==1){
                sum+=nums[i];
            }

        }
      
        return sum;
        
    }
            
}