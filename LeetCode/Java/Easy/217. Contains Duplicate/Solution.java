class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> ns = new HashSet<>();
        int n=nums.length;
        for (int i=0;i<n;i++){
            if(ns.contains(nums[i])){
                return true;
            }
            else{
                ns.add(nums[i]);
            }
        }
        return false;
    }
}