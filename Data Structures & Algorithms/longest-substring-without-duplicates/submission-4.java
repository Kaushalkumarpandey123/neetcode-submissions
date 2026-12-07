class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> index = new HashMap<>();
        int left = 0, maxLength = 0, l = 0, r = 0;
        for (r = 0; r < s.length(); r++) {
            int idx = index.getOrDefault(s.charAt(r), -1);
            if (idx == -1 || idx < l) {
                maxLength = Math.max(maxLength, r - l + 1);
            } else {
                l = idx + 1;
            }
            index.put(s.charAt(r), r);
        }
        return maxLength;
    }
}
