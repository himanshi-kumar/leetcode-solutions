
class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        // Find maximum pile
        int left = 1;
        int right = 0;

        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        // Binary search on eating speed
        while (left < right) {

            int mid = left + (right - left) / 2;

            long hours = 0;

            // Calculate total hours
            for (int pile : piles) {
                hours += (pile + (long)mid - 1) / mid;
            }

            if (hours <= h) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
