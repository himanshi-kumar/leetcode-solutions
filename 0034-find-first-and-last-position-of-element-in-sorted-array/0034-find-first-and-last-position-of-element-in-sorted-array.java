
class Solution {
    public int[] searchRange(int[] nums, int k) {

        int l = 0;
        int r = nums.length - 1;
        int f = -1;

        // Find first occurrence
        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] == k) {
                f = mid;
                r = mid - 1;
            }
            else if (nums[mid] < k) {
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }

        l = 0;
        r = nums.length - 1;
        int la = -1;

        // Find last occurrence
        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] == k) {
                la = mid;
                l = mid + 1;
            }
            else if (nums[mid] < k) {
                l = mid + 1;
            }
            else {
                r = mid - 1;
            }
        }

        return new int[]{f, la};
    }
}
