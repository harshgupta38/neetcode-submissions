class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int max = 0, c = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                c = 0;
                while (set.contains(num)) {
                    ++c;
                    ++num;
                }
                max = Math.max(max, c);
            }
        }
        return max;
    }
}
