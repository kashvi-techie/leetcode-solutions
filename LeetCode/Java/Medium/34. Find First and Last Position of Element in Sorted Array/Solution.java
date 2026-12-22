class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int first = -1, last = -1;
        int left = 0, right = n - 1;

        while (left <= right) {
            if (nums[left] == target && first == -1) {
                first = left;
            } else if (first == -1) {
                left++;
            }

            if (nums[right] == target && last == -1) {
                last = right;
            } else if (last == -1) {
                right--;
            }

            if (first != -1 && last != -1) {
                break;
            }
        }
        return new int[]{first, last};
    }
}
