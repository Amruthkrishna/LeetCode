class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, right = 1;
        int maxLength = 0;

        HashSet<Character> set = new HashSet<>();

        if(s.length()<=1){
            return s.length();
        }
        set.add(s.charAt(left));
        while(right<s.length()){
            if(set.contains(s.charAt(right))){
                while(set.contains(s.charAt(right))){
                    set.remove(s.charAt(left));
                    left++;
                }
            }

            set.add(s.charAt(right));
            maxLength = Math.max(maxLength,right-left+1);
            right++;
        }

        return maxLength;
    }
}