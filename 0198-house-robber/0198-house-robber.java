class Solution {
    public int rob(int[] nums) {
        
        int n = nums.length;

        int[] table = new int[n];

        if(n <= 1){
            return nums[0];
        }

        table[0] = nums[0];

        table[1] = Math.max(nums[0] , nums[1]);
        
		for(int i = 2 ; i < n ; i++) {

            table[i] = Math.max(table[i-1] , table[i-2] + nums[i]);
		}

        return table[n-1];

    }
}