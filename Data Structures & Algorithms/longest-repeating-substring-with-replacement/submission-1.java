class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++){
            char curr = s.charAt(right);
            map.put(curr, map.getOrDefault(curr, 0) + 1);
            maxFreq = Math.max(maxFreq, map.get(curr));
            int windowLen = right - left + 1;

            if (windowLen - maxFreq > k){
                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);

        }

        return maxLen;
    }
}
