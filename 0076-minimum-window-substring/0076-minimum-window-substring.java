class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] freq = new int[128];
        for (char c : t.toCharArray())
            freq[c]++;

        int left = 0, start = 0, min = Integer.MAX_VALUE;
        int count = t.length();

        for (int right = 0; right < s.length(); right++) {
            if (freq[s.charAt(right)] > 0) count--;
            freq[s.charAt(right)]--;

            while (count == 0) {
                if (right - left + 1 < min) {
                    min = right - left + 1;
                    start = left;
                }

                freq[s.charAt(left)]++;
                if (freq[s.charAt(left)] > 0) count++;
                left++;
            }
        }

        return min == Integer.MAX_VALUE ? "" : s.substring(start, start + min);
    }
}