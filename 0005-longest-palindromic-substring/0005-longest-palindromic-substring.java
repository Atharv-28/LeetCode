
class Solution {

    public int expand(String s, int left, int right)
    {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) 
        {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public String longestPalindrome(String s) {

        int maxLen = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expand(s, i, i);
            int len2 = expand(s, i, i + 1);
            int currMax = Math.max(len1, len2);

            if (currMax > maxLen) {
                maxLen = currMax;
                start = i - (currMax - 1) / 2;
            }
        }

        return s.substring(start, start + maxLen);
    }
}
