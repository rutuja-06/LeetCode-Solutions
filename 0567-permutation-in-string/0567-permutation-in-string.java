class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int[] s1Freq = new int[26];
        int[] windowFreq = new int[26];

        int left = 0;
        int right = s1.length() - 1;

        for (int i = 0; i < s1.length(); i++) {
            int index = s1.charAt(i) - 'a';
            s1Freq[index]++;
        }
        for (int i = 0; i < s1.length(); i++) {
            int index = s2.charAt(i) - 'a';
            windowFreq[index]++;
        }
        if (Arrays.equals(s1Freq, windowFreq)) {
            return true;
        }
        while (right + 1 < s2.length()) {
            windowFreq[s2.charAt(left) - 'a']--;
            windowFreq[s2.charAt(right + 1) - 'a']++;
            left++;
            right++;

            if (Arrays.equals(s1Freq, windowFreq)) {
                return true;
            }
        }

        return false;
    }
}