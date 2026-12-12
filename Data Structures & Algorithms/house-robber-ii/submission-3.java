class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        final int[] dp1 = new int[nums.length];
        final int[] dp2 = new int[nums.length];
        for(int i=0, j=1; i<nums.length-1; i++, j++){
            compare(i, nums, dp1);
            compare(j, nums, dp2);
        }
        final int with1stHouse = nums.length-2>=0 ? dp1[nums.length-2] : 0;
        final int no1stHouse = nums.length-1>=0 ? dp2[nums.length-1] : 0;
        return Math.max(with1stHouse, no1stHouse);
    }


    private void compare(int idx, int[] nums, int[] dp){

        final int prev1 = idx-1>=0 ? dp[idx-1] : 0;
        final int prev2 = idx-2>=0 ? dp[idx-2] : 0;

        dp[idx] = Math.max(prev1, prev2+nums[idx]);
    }
}
