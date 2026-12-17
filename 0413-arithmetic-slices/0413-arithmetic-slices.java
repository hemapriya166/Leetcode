class Solution {
    public int numberOfArithmeticSlices(int[] nums) {
        int count = 0;
        int diff = 0;
        int diff1 = 0;

        if (nums.length < 3) {
            return 0;
        }

        for (int i = 0; i < nums.length - 2; i++) {

            diff = nums[i + 1] - nums[i];

            for (int j = i + 2; j < nums.length; j++) {

                diff1 = nums[j] - nums[j - 1];

                if (diff == diff1) {
                    count++;
                } else {
                    break;
                }
            }
        }

        return count;
    }
}