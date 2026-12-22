class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        for (int i=0;i<nums.length;i++){
            freq.put(i,freq.getOrDefault(0)+1);
            if (freq.get(nums[i]) > 1) {
                return true;
            }
        }
        return false;
    }
}