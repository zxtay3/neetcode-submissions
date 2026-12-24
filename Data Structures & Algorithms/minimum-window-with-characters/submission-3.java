class Solution {
    public String minWindow(String s, String t) {
        if(s.length() < t.length()){
            return "";
        }

        int[] count = new int[128];
        int[] window = new int[128];
        int minLen = Integer.MAX_VALUE;
        int bestWindowStart = 0;
        int left = 0;

        int seen = 0;
        for (char c : t.toCharArray()){
            if(count[c] == 0){
                seen++;
            }
            count[c]++; 

        }

        int have = 0;
        for(int right = 0; right < s.length(); right++){
            char r = s.charAt(right);
            window[r]++;
            if(count[r] == window[r] && count[r] > 0){
                have++;
            }

            while(have == seen){
                int currLen = right - left + 1;
                if(currLen < minLen){
                    minLen = currLen;
                    bestWindowStart = left;
                }

                char removeLeft = s.charAt(left);
                window[removeLeft]--;
                if(count[removeLeft] > 0 && window[removeLeft] < count[removeLeft]){
                    have--;
                }
                left++;
            }
        
            
        }
        if(minLen == Integer.MAX_VALUE){
            return "";
        }else{
            return s.substring(bestWindowStart, bestWindowStart + minLen);
        }
    }
}
