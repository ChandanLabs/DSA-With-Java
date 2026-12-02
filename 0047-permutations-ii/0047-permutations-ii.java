class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        Map<Integer, Integer> countMap = new HashMap<>();
        
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }
        
        backtrack(countMap, nums.length, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(Map<Integer, Integer> countMap, int targetLength, List<Integer> current, List<List<Integer>> result) {
        if (current.size() == targetLength) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            int num = entry.getKey();
            int count = entry.getValue();

            if (count == 0) {
                continue;
            }

    
            current.add(num);
            countMap.put(num, count - 1);

            backtrack(countMap, targetLength, current, result);

            
            current.remove(current.size() - 1);
            countMap.put(num, count);
        }
    }
}