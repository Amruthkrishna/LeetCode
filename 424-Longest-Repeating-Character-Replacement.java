class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, right = 0;
        int maxfreq = 0, maxlen = 0;

        int[] freq = new int[26];
        for (right = 0; right < s.length(); right++) {

            int index = s.charAt(right) - 'A';
            freq[index]++;
            maxfreq = Math.max(maxfreq, freq[index]);
            int currlen = right - left + 1;

            if (currlen - maxfreq > k) {

                int leftIndex = s.charAt(left) - 'A';
                freq[leftIndex]--;
                left++;
            }

            maxlen = Math.max(maxlen, right - left + 1);
        }

        return maxlen;
    }
}