class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;int k=2,l=0;
        int[] ans=new int[k];
        for (int i=0;i<n;i++){
            for (int j=i+1;j<n;j++){
                if (nums[i]+nums[j]==target){
                    return new int[] { i, j };
                }
                k++;
            }
        }
        return new int[] { };
    }
}