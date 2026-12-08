class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums){
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] buckets = new List[nums.length + 1];
        for(int i = 0; i < buckets.length; i++){
            buckets[i] = new ArrayList<>();
        }

        for(int num : count.keySet()){
            int frequency = count.get(num);
            buckets[frequency].add(num);
        }

        int res[] = new int[k];
        int index = 0;
        for (int j = buckets.length - 1; j>0 && index<k; j--){
            for (int num : buckets[j]){
                res[index] = num;
                index++;

                if(index >= k){
                    return res;
                }
            }
        }

        return res;
    }
}
