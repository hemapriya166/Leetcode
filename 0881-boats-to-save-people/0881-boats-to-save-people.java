class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int start=0;
        int end=people.length-1;
        int sum=0;
        int count=0;
        
        while(start<=end){
            if(start==end){
                count++;
                break;
            }
            sum=people[start]+people[end];
            if(limit==sum){
                count++;
                start++;
                end--;
            }
            
            else if(limit>sum){
                count++;
                start++;
                end--;
            }
            else{
                count++;
                end--;

            }
            
        }
        

        return count;
    }
}