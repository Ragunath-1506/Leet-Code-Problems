class NumArray {
    public int[] prefix;
    // public int[] num;
    public NumArray(int[] nums) {
        // num=new int[nums.length];
        // for(int i=0;i<nums.length;i++){
        //     num[i]=nums[i];
        // }
        prefix=new int[nums.length+1];
        for(int i=0;i<nums.length;i++){
            prefix[i+1]=prefix[i]+nums[i];
        }

    }
    
    public int sumRange(int left, int right) {
        // int result=0;
        // for(int i=left;i<=right;i++){
        //     result+=num[i];
        // }
        // return result;
        return prefix[right+1]-prefix[left];
    }
}


/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */