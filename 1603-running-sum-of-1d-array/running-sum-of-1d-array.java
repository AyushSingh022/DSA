class Solution {
    public int[] runningSum(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        ans[0]=nums[0];
        int sum=nums[0];
        for(int i=1;i<n;i++){
            ans[i]=sum+nums[i];
            sum=ans[i];
        }
        return ans;
        
    }
}