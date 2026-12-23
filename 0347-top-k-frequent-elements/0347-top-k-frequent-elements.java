class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();

        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        for (int num : count.keySet()) {
            bucket[count.get(num)].add(num);
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = bucket.length - 1; i >= 1; i--) {
            for (int num : bucket[i]) {
                result[index] = num;
                index++;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}