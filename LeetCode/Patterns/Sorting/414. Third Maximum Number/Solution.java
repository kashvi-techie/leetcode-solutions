class Solution {
    public int thirdMax(int[] num) {
        Arrays.sort(num);
        Set<Integer> set = new LinkedHashSet<>();
        for (int n : num) {
            set.add(n);
        }
        ArrayList<Integer> nums = new ArrayList<>(set);
        
        if (nums.size() >= 3) {
            return nums.get(nums.size() - 3);
        }
        if (nums.size() == 2) {
            return nums.get(1);
        }
        if (nums.size() == 1) {
            return nums.get(0);
        }
        return -1;
    }
}
