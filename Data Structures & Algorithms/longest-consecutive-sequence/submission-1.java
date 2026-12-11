class Solution {
    public int longestConsecutive(int[] nums) {
        int longestLength = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int num: nums){
            set.add(num);
        }
        for (int num : nums){
            if(set.contains(num - 1)){
                continue;
            }
            int currLength = 1;
            int nextNumber = num;
            while(set.contains(nextNumber + 1)){
                currLength +=1;
                nextNumber += 1;
            }
            longestLength = Math.max(longestLength, currLength);
        }
        return longestLength;
    }
}
