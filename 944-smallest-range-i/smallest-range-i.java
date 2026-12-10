class Solution {
    public int max(int []nums){
        int mx=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>mx){
                mx=nums[i];
            }
         
        }
           return mx;
    }
    public int min(int []nums){
        int mi=nums[0];
        for(int i=0;i<nums.length;i++){
            if(nums[i]<mi){
                mi=nums[i];
            }
           
        }
         return mi;
    }
    public int smallestRangeI(int[] nums, int k) {
        int mi = min(nums);
        int mx = max(nums);

        int diff = mx - mi;

        mx = mx - k;
        mi = mi + k;

        if (mx - mi < 0) {
            return 0;
        }

        return mx - mi;
    }
}