class Solution {
    public int[] shuffle(int[] nums, int n) {
        //2n elements 
        int k=nums.length;
        //[2,3,5,1,4,7] -> [2,3,5,]
        int[] ans=new int[2*n];
        for (int i=0;i<n;i++){
            ans[2*i]=nums[i];
            ans[2*i+1]=nums[n+i];
        }
        return ans;
    }
}