
class Solution {
    public int takeCharacters(String s, int k) {

        int n = s.length();

        int[] count = new int[3];

        // Count total characters
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        // Check if taking k of each is possible
        for (int i = 0; i < 3; i++) {
            if (count[i] < k) {
                return -1;
            }
        }

        int left = 0;
        int maxWindow = 0;

        // Sliding Window
        for (int right = 0; right < n; right++) {

            count[s.charAt(right) - 'a']--;

            // Shrink window if we leave too many
            while (count[s.charAt(right) - 'a'] < k) {

                count[s.charAt(left) - 'a']++;
                left++;
            }

            maxWindow = Math.max(maxWindow, right - left + 1);
        }

        return n - maxWindow;
    }
}
