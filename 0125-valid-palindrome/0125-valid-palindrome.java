class Solution {
    public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // Skip non-alphanumeric from left
            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            // Skip non-alphanumeric from right
            else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            else {
                char l = Character.toLowerCase(s.charAt(left));
                char r = Character.toLowerCase(s.charAt(right));

                if (l != r) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }
}