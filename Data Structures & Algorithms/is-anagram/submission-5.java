class Solution {
    public boolean isAnagram(String s, String t) {
        int[] freq = new int[26];
        int match = 0;
        for (char ch : s.toCharArray()) {
            ++freq[ch - 'a'];
            if (freq[ch - 'a'] == 1)
                ++match;
        }
        for (char ch : t.toCharArray()) {
            --freq[ch - 'a'];
            if (freq[ch - 'a'] == 0)
                --match;
            else if (freq[ch - 'a'] == -1)
                return false;
        }
        return match == 0;
    }
}
